package nl5;

import oicq.wlogin_sdk.tools.util;

/* loaded from: classes11.dex */
public abstract class m0 {

    /* renamed from: a, reason: collision with root package name */
    public int f312696a = 128;

    /* renamed from: b, reason: collision with root package name */
    public int f312697b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f312698c = 0;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f312699d = new byte[128];

    /* renamed from: e, reason: collision with root package name */
    public int f312700e = 0;

    public void a(byte[] bArr, int i16) {
        if (i16 > this.f312696a - 4) {
            int i17 = i16 + 4 + 64;
            this.f312696a = i17;
            byte[] bArr2 = new byte[i17];
            System.arraycopy(this.f312699d, 0, bArr2, 0, this.f312697b);
            this.f312699d = bArr2;
        }
        this.f312698c = i16;
        System.arraycopy(bArr, 0, this.f312699d, this.f312697b, i16);
        this.f312697b += i16;
    }

    public void b(int i16) {
        util.n(this.f312699d, this.f312697b, i16);
        int i17 = this.f312697b + 2;
        this.f312697b = i17;
        util.n(this.f312699d, i17, 0);
        this.f312697b += 2;
    }

    public byte[] c() {
        int i16 = this.f312697b;
        byte[] bArr = new byte[i16];
        System.arraycopy(this.f312699d, 0, bArr, 0, i16);
        return bArr;
    }

    public byte[] d() {
        int i16 = this.f312698c;
        byte[] bArr = new byte[i16];
        System.arraycopy(this.f312699d, 4, bArr, 0, i16);
        return bArr;
    }

    public int e(byte[] bArr, int i16, int i17) {
        int i18;
        int iF = f(bArr, i16, i17, this.f312700e);
        if (iF < 0 || 4 >= (i18 = i17 - (iF - i16))) {
            return -1;
        }
        int iF2 = util.f(bArr, iF + 2);
        this.f312698c = iF2;
        if (4 + iF2 > i18) {
            return -1;
        }
        int i19 = iF2 + 4;
        if (i19 > this.f312696a) {
            int i26 = i19 + 128;
            this.f312696a = i26;
            this.f312699d = new byte[i26];
        }
        this.f312697b = i19;
        System.arraycopy(bArr, iF, this.f312699d, 0, i19);
        this.f312700e = util.f(bArr, iF);
        this.f312698c = i19 - 4;
        if (h().booleanValue()) {
            return iF + 4 + this.f312698c;
        }
        return -1005;
    }

    public int f(byte[] bArr, int i16, int i17, int i18) {
        int length = bArr.length;
        while (i16 < length) {
            int i19 = i16 + 2;
            if (i19 > length) {
                break;
            }
            if (util.f(bArr, i16) == i18) {
                return i16;
            }
            if (i19 + 2 > length) {
                break;
            }
            i16 = util.f(bArr, i19) + 2 + i19;
        }
        return -1;
    }

    public void g() {
        util.n(this.f312699d, 2, this.f312697b - 4);
    }

    public Boolean h() {
        return Boolean.TRUE;
    }
}
