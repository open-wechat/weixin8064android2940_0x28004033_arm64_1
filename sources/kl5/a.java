package kl5;

import com.tencent.tinker.loader.shareutil.ShareElfFile;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f291340a;

    /* renamed from: b, reason: collision with root package name */
    public final int f291341b;

    /* renamed from: c, reason: collision with root package name */
    public int f291342c;

    public a(byte[] bArr, int i16, int i17) {
        this.f291340a = bArr;
        this.f291342c = i16;
        this.f291341b = i16 + i17;
    }

    public static int a(int i16) {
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

    public static int b(long j16) {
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

    public static int c(int i16) {
        return a((i16 << 3) | 0);
    }

    public final void d(int i16) {
        int i17 = this.f291342c;
        this.f291342c = i17 + 1;
        this.f291340a[i17] = (byte) i16;
    }

    public final void e(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        int length = bArr.length;
        int i16 = this.f291342c;
        int i17 = this.f291341b;
        int i18 = i17 - i16;
        byte[] bArr2 = this.f291340a;
        if (i18 >= length) {
            System.arraycopy(bArr, 0, bArr2, i16, length);
            this.f291342c += length;
            return;
        }
        System.arraycopy(bArr, 0, bArr2, i16, i18);
        int i19 = 0 + i18;
        int i26 = length - i18;
        this.f291342c = i17;
        if (i26 <= i17) {
            System.arraycopy(bArr, i19, bArr2, 0, i26);
            this.f291342c = i26;
        }
    }

    public void f(int i16) {
        while ((i16 & (-128)) != 0) {
            d((i16 & 127) | 128);
            i16 >>>= 7;
        }
        d(i16);
    }

    public void g(long j16) {
        while (((-128) & j16) != 0) {
            d((((int) j16) & 127) | 128);
            j16 >>>= 7;
        }
        d((int) j16);
    }

    public void h(int i16, int i17) {
        f((i16 << 3) | i17);
    }
}
