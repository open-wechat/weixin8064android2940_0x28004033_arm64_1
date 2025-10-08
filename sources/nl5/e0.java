package nl5;

import oicq.wlogin_sdk.tools.util;

/* loaded from: classes11.dex */
public class e0 extends m0 {

    /* renamed from: f, reason: collision with root package name */
    public int f312693f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f312694g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f312695h = 0;

    public e0() {
        this.f312700e = 326;
    }

    @Override // nl5.m0
    public Boolean h() {
        if (this.f312698c < 12) {
            return Boolean.FALSE;
        }
        int iF = util.f(this.f312699d, 8);
        if (this.f312698c < iF + 12) {
            return Boolean.FALSE;
        }
        this.f312693f = iF;
        int iF2 = util.f(this.f312699d, 10 + iF);
        int i16 = this.f312698c;
        int i17 = this.f312693f;
        if (i16 < i17 + 12 + iF2) {
            return Boolean.FALSE;
        }
        this.f312694g = iF2;
        int iF3 = util.f(this.f312699d, 14 + i17 + iF2);
        if (this.f312698c < this.f312693f + 12 + this.f312694g + iF3) {
            return Boolean.FALSE;
        }
        this.f312695h = iF3;
        return Boolean.TRUE;
    }
}
