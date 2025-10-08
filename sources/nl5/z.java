package nl5;

import oicq.wlogin_sdk.tools.util;

/* loaded from: classes11.dex */
public class z extends m0 {

    /* renamed from: f, reason: collision with root package name */
    public int f312708f = 0;

    public z() {
        this.f312700e = 312;
    }

    @Override // nl5.m0
    public Boolean h() {
        if (this.f312698c < 4) {
            return Boolean.FALSE;
        }
        int iG = util.g(this.f312699d, 4);
        this.f312708f = iG;
        return this.f312698c < (iG * 10) + 4 ? Boolean.FALSE : Boolean.TRUE;
    }

    public int i() {
        for (int i16 = 0; i16 < this.f312708f; i16++) {
            int i17 = 8 + (i16 * 10);
            if (util.f(this.f312699d, i17) == 266) {
                return util.g(this.f312699d, i17 + 2);
            }
        }
        return 0;
    }
}
