package nl5;

import oicq.wlogin_sdk.tools.util;

/* loaded from: classes11.dex */
public class e extends m0 {

    /* renamed from: f, reason: collision with root package name */
    public int f312689f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f312690g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f312691h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f312692i = 0;

    public e() {
        this.f312700e = 261;
    }

    @Override // nl5.m0
    public Boolean h() {
        if (this.f312698c < 2) {
            return Boolean.FALSE;
        }
        int iF = util.f(this.f312699d, 4);
        this.f312690g = iF;
        if (this.f312698c < iF + 2 + 2) {
            return Boolean.FALSE;
        }
        int iF2 = util.f(this.f312699d, iF + 6);
        this.f312689f = iF2;
        int i16 = this.f312698c;
        int i17 = this.f312690g;
        if (i16 < i17 + 2 + 2 + iF2) {
            return Boolean.FALSE;
        }
        this.f312692i = 6;
        this.f312691h = i17 + 2 + 2 + 4;
        return Boolean.TRUE;
    }
}
