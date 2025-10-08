package jl5;

import com.tencent.mapsdk.internal.rv;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f280925a;

    /* renamed from: b, reason: collision with root package name */
    public int f280926b;

    /* renamed from: c, reason: collision with root package name */
    public int f280927c;

    /* renamed from: d, reason: collision with root package name */
    public int f280928d = 0;

    public a(byte[] bArr, int i16, int i17) {
        this.f280925a = bArr;
        this.f280926b = i17 + i16;
        this.f280927c = i16;
    }

    public double a() throws b {
        return Double.longBitsToDouble(((d() & 255) << 8) | (d() & 255) | ((d() & 255) << 16) | ((d() & 255) << 24) | ((d() & 255) << 32) | ((d() & 255) << 40) | ((d() & 255) << 48) | ((d() & 255) << 56));
    }

    public float b() throws b {
        return Float.intBitsToFloat((d() & 255) | ((d() & 255) << 8) | ((d() & 255) << 16) | ((d() & 255) << 24));
    }

    public final int[] c(int i16) throws b {
        int i17;
        int i18;
        int i19;
        byte[] bArr = this.f280925a;
        int i26 = bArr[i16];
        int i27 = i16 + 1;
        if (i26 >= 0) {
            return new int[]{i26, i27};
        }
        int i28 = i26 & 127;
        int i29 = bArr[i27];
        if (i29 >= 0) {
            i17 = i27 + 1;
            i19 = i29 << 7;
        } else {
            int i36 = i29 & 127;
            i28 |= i36 << 7;
            if (i29 >= 0) {
                i17 = i27 + 1;
                i19 = i29 << 14;
            } else {
                i28 |= i36 << 14;
                if (i29 < 0) {
                    int i37 = i28 | (i36 << 21) | (i29 << 28);
                    i17 = i27 + 1;
                    if (i29 >= 0) {
                        i18 = i37;
                        return new int[]{i18, i17};
                    }
                    for (int i38 = 0; i38 < 5; i38++) {
                        if (bArr[i17] >= 0) {
                            return new int[]{i29, i17 + 1};
                        }
                    }
                    throw new b("CodedInputStream encountered a malformed varint.");
                }
                i17 = i27 + 1;
                i19 = i29 << 21;
            }
        }
        i18 = i19 | i28;
        return new int[]{i18, i17};
    }

    public final byte d() throws b {
        if (this.f280927c == this.f280926b) {
            i(true);
        }
        int i16 = this.f280927c;
        this.f280927c = i16 + 1;
        return this.f280925a[i16];
    }

    public final byte[] e(int i16) throws b {
        if (i16 < 0) {
            throw new b("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i17 = this.f280928d;
        int i18 = this.f280927c;
        if (i17 + i18 + i16 > Integer.MAX_VALUE) {
            j((Integer.MAX_VALUE - i17) - i18);
            throw b.a();
        }
        int i19 = this.f280926b;
        int length = i19 - i18;
        byte[] bArr = this.f280925a;
        if (i16 <= length) {
            byte[] bArr2 = new byte[i16];
            System.arraycopy(bArr, i18, bArr2, 0, i16);
            this.f280927c += i16;
            return bArr2;
        }
        if (i16 >= 2048) {
            this.f280928d = i17 + i19;
            this.f280927c = 0;
            this.f280926b = 0;
            int i26 = i16 - length;
            LinkedList linkedList = new LinkedList();
            while (i26 > 0) {
                int iMin = Math.min(i26, 2048);
                byte[] bArr3 = new byte[iMin];
                if (iMin > 0) {
                    throw b.a();
                }
                i26 -= iMin;
                linkedList.add(bArr3);
            }
            byte[] bArr4 = new byte[i16];
            System.arraycopy(bArr, i18, bArr4, 0, length);
            for (int i27 = 0; i27 < linkedList.size(); i27++) {
                byte[] bArr5 = (byte[]) linkedList.get(i27);
                System.arraycopy(bArr5, 0, bArr4, length, bArr5.length);
                length += bArr5.length;
            }
            return bArr4;
        }
        byte[] bArr6 = new byte[i16];
        System.arraycopy(bArr, i18, bArr6, 0, length);
        this.f280927c = this.f280926b;
        i(true);
        while (true) {
            int i28 = i16 - length;
            int i29 = this.f280926b;
            if (i28 <= i29) {
                System.arraycopy(bArr, 0, bArr6, length, i28);
                this.f280927c = i28;
                return bArr6;
            }
            System.arraycopy(bArr, 0, bArr6, length, i29);
            int i36 = this.f280926b;
            length += i36;
            this.f280927c = i36;
            i(true);
        }
    }

    public final int f() throws b {
        int i16;
        byte bD = d();
        if (bD >= 0) {
            return bD;
        }
        int i17 = bD & 127;
        byte bD2 = d();
        if (bD2 >= 0) {
            i16 = bD2 << 7;
        } else {
            i17 |= (bD2 & 127) << 7;
            byte bD3 = d();
            if (bD3 >= 0) {
                i16 = bD3 << 14;
            } else {
                i17 |= (bD3 & 127) << 14;
                byte bD4 = d();
                if (bD4 < 0) {
                    int i18 = i17 | ((bD4 & 127) << 21);
                    byte bD5 = d();
                    int i19 = i18 | (bD5 << 28);
                    if (bD5 >= 0) {
                        return i19;
                    }
                    for (int i26 = 0; i26 < 5; i26++) {
                        if (d() >= 0) {
                            return i19;
                        }
                    }
                    throw new b("CodedInputStream encountered a malformed varint.");
                }
                i16 = bD4 << 21;
            }
        }
        return i17 | i16;
    }

    public long g() throws b {
        long j16 = 0;
        for (int i16 = 0; i16 < 64; i16 += 7) {
            j16 |= (r3 & 127) << i16;
            if ((d() & 128) == 0) {
                return j16;
            }
        }
        throw new b("CodedInputStream encountered a malformed varint.");
    }

    public String h() throws b {
        int iF = f();
        int i16 = this.f280926b;
        int i17 = this.f280927c;
        if (iF >= i16 - i17 || iF <= 0) {
            return new String(e(iF), rv.f32703b);
        }
        String str = new String(this.f280925a, i17, iF, rv.f32703b);
        this.f280927c += iF;
        return str;
    }

    public final boolean i(boolean z16) throws b {
        int i16 = this.f280927c;
        int i17 = this.f280926b;
        if (i16 < i17) {
            throw new IllegalStateException("refillBuffer() called when buffer wasn't empty.");
        }
        int i18 = this.f280928d;
        if (i18 + i17 == Integer.MAX_VALUE) {
            if (z16) {
                throw b.a();
            }
            return false;
        }
        this.f280928d = i18 + i17;
        this.f280927c = 0;
        this.f280926b = -1;
        this.f280926b = 0;
        if (z16) {
            throw b.a();
        }
        return false;
    }

    public final void j(int i16) throws b {
        if (i16 < 0) {
            throw new b("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i17 = this.f280928d;
        int i18 = this.f280927c;
        if (i17 + i18 + i16 > Integer.MAX_VALUE) {
            j((Integer.MAX_VALUE - i17) - i18);
            throw b.a();
        }
        int i19 = this.f280926b - i18;
        if (i16 < i19) {
            this.f280927c = i18 + i16;
            return;
        }
        this.f280928d = i17 + i19;
        this.f280927c = 0;
        this.f280926b = 0;
        if (i19 < i16) {
            throw b.a();
        }
    }
}
