package com.google.android.gms.internal.measurement;

import com.tencent.tavkit.component.TAVPlayer;
import com.tencent.tinker.loader.shareutil.ShareElfFile;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;

/* loaded from: classes14.dex */
public final class zzabw {
    private final ByteBuffer zzbwv;

    private zzabw(ByteBuffer byteBuffer) {
        this.zzbwv = byteBuffer;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
    }

    private static int zza(CharSequence charSequence) {
        int length = charSequence.length();
        int i16 = 0;
        int i17 = 0;
        while (i17 < length && charSequence.charAt(i17) < '\u0080') {
            i17++;
        }
        int i18 = length;
        while (true) {
            if (i17 >= length) {
                break;
            }
            char cCharAt = charSequence.charAt(i17);
            if (cCharAt < '\u0800') {
                i18 += ('\u007f' - cCharAt) >>> 31;
                i17++;
            } else {
                int length2 = charSequence.length();
                while (i17 < length2) {
                    char cCharAt2 = charSequence.charAt(i17);
                    if (cCharAt2 < '\u0800') {
                        i16 += ('\u007f' - cCharAt2) >>> 31;
                    } else {
                        i16 += 2;
                        if ('\ud800' <= cCharAt2 && cCharAt2 <= '\udfff') {
                            if (Character.codePointAt(charSequence, i17) < 65536) {
                                StringBuilder sb6 = new StringBuilder(39);
                                sb6.append("Unpaired surrogate at index ");
                                sb6.append(i17);
                                throw new IllegalArgumentException(sb6.toString());
                            }
                            i17++;
                        }
                    }
                    i17++;
                }
                i18 += i16;
            }
        }
        if (i18 >= length) {
            return i18;
        }
        StringBuilder sb7 = new StringBuilder(54);
        sb7.append("UTF-8 length does not fit in int: ");
        sb7.append(i18 + 4294967296L);
        throw new IllegalArgumentException(sb7.toString());
    }

    private final void zzan(long j16) throws zzabx {
        while (((-128) & j16) != 0) {
            zzap((((int) j16) & 127) | 128);
            j16 >>>= 7;
        }
        zzap((int) j16);
    }

    public static int zzao(int i16) {
        if (i16 >= 0) {
            return zzas(i16);
        }
        return 10;
    }

    private final void zzap(int i16) throws zzabx {
        byte b16 = (byte) i16;
        if (!this.zzbwv.hasRemaining()) {
            throw new zzabx(this.zzbwv.position(), this.zzbwv.limit());
        }
        this.zzbwv.put(b16);
    }

    public static int zzaq(int i16) {
        return zzas(i16 << 3);
    }

    public static int zzas(int i16) {
        if ((i16 & (-128)) == 0) {
            return 1;
        }
        if ((i16 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i16) == 0) {
            return 3;
        }
        return (i16 & ShareElfFile.SectionHeader.SHF_MASKPROC) == 0 ? 4 : 5;
    }

    public static int zzb(int i16, zzace zzaceVar) {
        int iZzaq = zzaq(i16);
        int iZzvm = zzaceVar.zzvm();
        return iZzaq + zzas(iZzvm) + iZzvm;
    }

    public static int zzc(int i16, long j16) {
        return zzaq(i16) + zzao(j16);
    }

    public static int zzf(int i16, int i17) {
        return zzaq(i16) + zzao(i17);
    }

    public static int zzfm(String str) {
        int iZza = zza(str);
        return zzas(iZza) + iZza;
    }

    public static zzabw zzj(byte[] bArr) {
        return zzb(bArr, 0, bArr.length);
    }

    public final void zzar(int i16) throws zzabx {
        while ((i16 & (-128)) != 0) {
            zzap((i16 & 127) | 128);
            i16 >>>= 7;
        }
        zzap(i16);
    }

    public final void zze(int i16, int i17) throws zzabx {
        zzg(i16, 0);
        if (i17 >= 0) {
            zzar(i17);
        } else {
            zzan(i17);
        }
    }

    public final void zzg(int i16, int i17) throws zzabx {
        zzar((i16 << 3) | i17);
    }

    public final void zzk(byte[] bArr) throws zzabx {
        int length = bArr.length;
        if (this.zzbwv.remaining() < length) {
            throw new zzabx(this.zzbwv.position(), this.zzbwv.limit());
        }
        this.zzbwv.put(bArr, 0, length);
    }

    public final void zzve() {
        if (this.zzbwv.remaining() != 0) {
            throw new IllegalStateException(String.format("Did not write as much data as expected, %s bytes remaining.", Integer.valueOf(this.zzbwv.remaining())));
        }
    }

    private zzabw(byte[] bArr, int i16, int i17) {
        this(ByteBuffer.wrap(bArr, i16, i17));
    }

    public static int zzao(long j16) {
        if (((-128) & j16) == 0) {
            return 1;
        }
        if (((-16384) & j16) == 0) {
            return 2;
        }
        if (((-2097152) & j16) == 0) {
            return 3;
        }
        if (((-268435456) & j16) == 0) {
            return 4;
        }
        if (((-34359738368L) & j16) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j16) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j16) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j16) == 0) {
            return 8;
        }
        return (j16 & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static zzabw zzb(byte[] bArr, int i16, int i17) {
        return new zzabw(bArr, 0, i17);
    }

    public static int zzc(int i16, String str) {
        return zzaq(i16) + zzfm(str);
    }

    public final void zza(int i16, double d16) throws zzabx {
        zzg(i16, 1);
        long jDoubleToLongBits = Double.doubleToLongBits(d16);
        if (this.zzbwv.remaining() < 8) {
            throw new zzabx(this.zzbwv.position(), this.zzbwv.limit());
        }
        this.zzbwv.putLong(jDoubleToLongBits);
    }

    public final void zza(int i16, float f16) throws zzabx {
        zzg(i16, 5);
        int iFloatToIntBits = Float.floatToIntBits(f16);
        if (this.zzbwv.remaining() < 4) {
            throw new zzabx(this.zzbwv.position(), this.zzbwv.limit());
        }
        this.zzbwv.putInt(iFloatToIntBits);
    }

    public final void zzb(int i16, long j16) throws zzabx {
        zzg(i16, 0);
        zzan(j16);
    }

    public final void zza(int i16, long j16) throws zzabx {
        zzg(i16, 0);
        zzan(j16);
    }

    public final void zzb(int i16, String str) throws zzabx {
        zzg(i16, 2);
        try {
            int iZzas = zzas(str.length());
            if (iZzas != zzas(str.length() * 3)) {
                zzar(zza(str));
                zza(str, this.zzbwv);
                return;
            }
            int iPosition = this.zzbwv.position();
            if (this.zzbwv.remaining() < iZzas) {
                throw new zzabx(iPosition + iZzas, this.zzbwv.limit());
            }
            this.zzbwv.position(iPosition + iZzas);
            zza(str, this.zzbwv);
            int iPosition2 = this.zzbwv.position();
            this.zzbwv.position(iPosition);
            zzar((iPosition2 - iPosition) - iZzas);
            this.zzbwv.position(iPosition2);
        } catch (BufferOverflowException e16) {
            zzabx zzabxVar = new zzabx(this.zzbwv.position(), this.zzbwv.limit());
            zzabxVar.initCause(e16);
            throw zzabxVar;
        }
    }

    public final void zza(int i16, zzace zzaceVar) throws zzabx {
        zzg(i16, 2);
        zzb(zzaceVar);
    }

    public final void zzb(zzace zzaceVar) throws zzabx {
        zzar(zzaceVar.zzvl());
        zzaceVar.zza(this);
    }

    public final void zza(int i16, boolean z16) throws zzabx {
        zzg(i16, 0);
        byte b16 = z16 ? (byte) 1 : (byte) 0;
        if (!this.zzbwv.hasRemaining()) {
            throw new zzabx(this.zzbwv.position(), this.zzbwv.limit());
        }
        this.zzbwv.put(b16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v26 */
    private static void zza(CharSequence charSequence, ByteBuffer byteBuffer) {
        int i16;
        int i17;
        char cCharAt;
        int i18;
        if (byteBuffer.isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        int i19 = 0;
        if (!byteBuffer.hasArray()) {
            int length = charSequence.length();
            while (i19 < length) {
                char cCharAt2 = charSequence.charAt(i19);
                char c16 = cCharAt2;
                if (cCharAt2 >= '\u0080') {
                    if (cCharAt2 < '\u0800') {
                        i18 = (cCharAt2 >>> 6) | TAVPlayer.VIDEO_PLAYER_HEIGHT;
                    } else {
                        if (cCharAt2 >= '\ud800' && '\udfff' >= cCharAt2) {
                            int i26 = i19 + 1;
                            if (i26 != charSequence.length()) {
                                char cCharAt3 = charSequence.charAt(i26);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    byteBuffer.put((byte) ((codePoint >>> 18) | 240));
                                    byteBuffer.put((byte) (((codePoint >>> 12) & 63) | 128));
                                    byteBuffer.put((byte) (((codePoint >>> 6) & 63) | 128));
                                    byteBuffer.put((byte) ((codePoint & 63) | 128));
                                    i19 = i26;
                                } else {
                                    i19 = i26;
                                }
                            }
                            StringBuilder sb6 = new StringBuilder(39);
                            sb6.append("Unpaired surrogate at index ");
                            sb6.append(i19 - 1);
                            throw new IllegalArgumentException(sb6.toString());
                        }
                        byteBuffer.put((byte) ((cCharAt2 >>> '\f') | 480));
                        i18 = ((cCharAt2 >>> 6) & 63) | 128;
                    }
                    byteBuffer.put((byte) i18);
                    c16 = (cCharAt2 & '?') | 128;
                    byteBuffer.put((byte) c16);
                } else {
                    byteBuffer.put((byte) c16);
                }
                i19++;
            }
            return;
        }
        try {
            byte[] bArrArray = byteBuffer.array();
            int iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
            int iRemaining = byteBuffer.remaining();
            int length2 = charSequence.length();
            int i27 = iRemaining + iArrayOffset;
            while (i19 < length2) {
                int i28 = i19 + iArrayOffset;
                if (i28 >= i27 || (cCharAt = charSequence.charAt(i19)) >= '\u0080') {
                    break;
                }
                bArrArray[i28] = (byte) cCharAt;
                i19++;
            }
            if (i19 == length2) {
                i16 = iArrayOffset + length2;
            } else {
                i16 = iArrayOffset + i19;
                while (i19 < length2) {
                    char cCharAt4 = charSequence.charAt(i19);
                    if (cCharAt4 >= '\u0080' || i16 >= i27) {
                        if (cCharAt4 < '\u0800' && i16 <= i27 - 2) {
                            int i29 = i16 + 1;
                            bArrArray[i16] = (byte) ((cCharAt4 >>> 6) | TAVPlayer.VIDEO_PLAYER_HEIGHT);
                            i16 = i29 + 1;
                            bArrArray[i29] = (byte) ((cCharAt4 & '?') | 128);
                        } else {
                            if ((cCharAt4 >= '\ud800' && '\udfff' >= cCharAt4) || i16 > i27 - 3) {
                                if (i16 > i27 - 4) {
                                    StringBuilder sb7 = new StringBuilder(37);
                                    sb7.append("Failed writing ");
                                    sb7.append(cCharAt4);
                                    sb7.append(" at index ");
                                    sb7.append(i16);
                                    throw new ArrayIndexOutOfBoundsException(sb7.toString());
                                }
                                int i36 = i19 + 1;
                                if (i36 != charSequence.length()) {
                                    char cCharAt5 = charSequence.charAt(i36);
                                    if (Character.isSurrogatePair(cCharAt4, cCharAt5)) {
                                        int codePoint2 = Character.toCodePoint(cCharAt4, cCharAt5);
                                        int i37 = i16 + 1;
                                        bArrArray[i16] = (byte) ((codePoint2 >>> 18) | 240);
                                        int i38 = i37 + 1;
                                        bArrArray[i37] = (byte) (((codePoint2 >>> 12) & 63) | 128);
                                        int i39 = i38 + 1;
                                        bArrArray[i38] = (byte) (((codePoint2 >>> 6) & 63) | 128);
                                        i16 = i39 + 1;
                                        bArrArray[i39] = (byte) ((codePoint2 & 63) | 128);
                                        i19 = i36;
                                    } else {
                                        i19 = i36;
                                    }
                                }
                                StringBuilder sb8 = new StringBuilder(39);
                                sb8.append("Unpaired surrogate at index ");
                                sb8.append(i19 - 1);
                                throw new IllegalArgumentException(sb8.toString());
                            }
                            int i46 = i16 + 1;
                            bArrArray[i16] = (byte) ((cCharAt4 >>> '\f') | 480);
                            int i47 = i46 + 1;
                            bArrArray[i46] = (byte) (((cCharAt4 >>> 6) & 63) | 128);
                            i17 = i47 + 1;
                            bArrArray[i47] = (byte) ((cCharAt4 & '?') | 128);
                        }
                        i19++;
                    } else {
                        i17 = i16 + 1;
                        bArrArray[i16] = (byte) cCharAt4;
                    }
                    i16 = i17;
                    i19++;
                }
            }
            byteBuffer.position(i16 - byteBuffer.arrayOffset());
        } catch (ArrayIndexOutOfBoundsException e16) {
            BufferOverflowException bufferOverflowException = new BufferOverflowException();
            bufferOverflowException.initCause(e16);
            throw bufferOverflowException;
        }
    }
}
