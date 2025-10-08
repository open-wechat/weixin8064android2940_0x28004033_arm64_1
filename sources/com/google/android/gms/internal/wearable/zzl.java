package com.google.android.gms.internal.wearable;

import com.tencent.tavkit.component.TAVPlayer;
import com.tencent.tinker.loader.shareutil.ShareElfFile;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;

/* loaded from: classes14.dex */
public final class zzl {
    private final ByteBuffer zzhb;

    private zzl(ByteBuffer byteBuffer) {
        this.zzhb = byteBuffer;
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

    public static int zzb(int i16, long j16) {
        return zzk(i16) + (((-128) & j16) == 0 ? 1 : ((-16384) & j16) == 0 ? 2 : ((-2097152) & j16) == 0 ? 3 : ((-268435456) & j16) == 0 ? 4 : ((-34359738368L) & j16) == 0 ? 5 : ((-4398046511104L) & j16) == 0 ? 6 : ((-562949953421312L) & j16) == 0 ? 7 : ((-72057594037927936L) & j16) == 0 ? 8 : (j16 & Long.MIN_VALUE) == 0 ? 9 : 10);
    }

    public static int zze(int i16, int i17) {
        return zzk(i16) + zzi(i17);
    }

    public static int zzg(String str) {
        int iZza = zza(str);
        return zzm(iZza) + iZza;
    }

    public static int zzi(int i16) {
        if (i16 >= 0) {
            return zzm(i16);
        }
        return 10;
    }

    private final void zzj(int i16) throws zzm {
        byte b16 = (byte) i16;
        if (!this.zzhb.hasRemaining()) {
            throw new zzm(this.zzhb.position(), this.zzhb.limit());
        }
        this.zzhb.put(b16);
    }

    public static int zzk(int i16) {
        return zzm(i16 << 3);
    }

    public static int zzm(int i16) {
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

    public static int zzn(int i16) {
        return (i16 >> 31) ^ (i16 << 1);
    }

    public final void zzc(byte[] bArr) throws zzm {
        int length = bArr.length;
        if (this.zzhb.remaining() < length) {
            throw new zzm(this.zzhb.position(), this.zzhb.limit());
        }
        this.zzhb.put(bArr, 0, length);
    }

    public final void zzd(int i16, int i17) throws zzm {
        zzf(i16, 0);
        if (i17 >= 0) {
            zzl(i17);
        } else {
            zza(i17);
        }
    }

    public final void zzf(int i16, int i17) throws zzm {
        zzl((i16 << 3) | i17);
    }

    public final void zzl(int i16) throws zzm {
        while ((i16 & (-128)) != 0) {
            zzj((i16 & 127) | 128);
            i16 >>>= 7;
        }
        zzj(i16);
    }

    public final void zzr() {
        if (this.zzhb.remaining() != 0) {
            throw new IllegalStateException(String.format("Did not write as much data as expected, %s bytes remaining.", Integer.valueOf(this.zzhb.remaining())));
        }
    }

    private zzl(byte[] bArr, int i16, int i17) {
        this(ByteBuffer.wrap(bArr, i16, i17));
    }

    public static int zzb(int i16, zzt zztVar) {
        int iZzk = zzk(i16);
        int iZzx = zztVar.zzx();
        return iZzk + zzm(iZzx) + iZzx;
    }

    public final void zza(byte b16) throws zzm {
        if (!this.zzhb.hasRemaining()) {
            throw new zzm(this.zzhb.position(), this.zzhb.limit());
        }
        this.zzhb.put(b16);
    }

    public static int zzb(int i16, String str) {
        return zzk(i16) + zzg(str);
    }

    public final void zza(int i16, float f16) throws zzm {
        zzf(i16, 5);
        int iFloatToIntBits = Float.floatToIntBits(f16);
        if (this.zzhb.remaining() < 4) {
            throw new zzm(this.zzhb.position(), this.zzhb.limit());
        }
        this.zzhb.putInt(iFloatToIntBits);
    }

    public static zzl zzb(byte[] bArr) {
        return zzb(bArr, 0, bArr.length);
    }

    public final void zza(int i16, long j16) throws zzm {
        zzf(i16, 0);
        zza(j16);
    }

    public static zzl zzb(byte[] bArr, int i16, int i17) {
        return new zzl(bArr, 0, i17);
    }

    public final void zza(int i16, zzt zztVar) throws zzm {
        zzf(i16, 2);
        if (zztVar.zzhl < 0) {
            zztVar.zzx();
        }
        zzl(zztVar.zzhl);
        zztVar.zza(this);
    }

    public final void zza(int i16, String str) throws zzm {
        zzf(i16, 2);
        try {
            int iZzm = zzm(str.length());
            if (iZzm != zzm(str.length() * 3)) {
                zzl(zza(str));
                zza(str, this.zzhb);
                return;
            }
            int iPosition = this.zzhb.position();
            if (this.zzhb.remaining() < iZzm) {
                throw new zzm(iPosition + iZzm, this.zzhb.limit());
            }
            this.zzhb.position(iPosition + iZzm);
            zza(str, this.zzhb);
            int iPosition2 = this.zzhb.position();
            this.zzhb.position(iPosition);
            zzl((iPosition2 - iPosition) - iZzm);
            this.zzhb.position(iPosition2);
        } catch (BufferOverflowException e16) {
            zzm zzmVar = new zzm(this.zzhb.position(), this.zzhb.limit());
            zzmVar.initCause(e16);
            throw zzmVar;
        }
    }

    public final void zzb(long j16) throws zzm {
        if (this.zzhb.remaining() < 8) {
            throw new zzm(this.zzhb.position(), this.zzhb.limit());
        }
        this.zzhb.putLong(j16);
    }

    private final void zza(long j16) throws zzm {
        while (((-128) & j16) != 0) {
            zzj((((int) j16) & 127) | 128);
            j16 >>>= 7;
        }
        zzj((int) j16);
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
