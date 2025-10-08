package ls0;

import com.tencent.maas.instamovie.base.MJError;

/* loaded from: classes6.dex */
public final class m7 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f299827a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f299828b;

    public m7(MJError mJError) {
        boolean z16 = true;
        this.f299827a = mJError == null;
        if ((mJError != null ? mJError.f29625ec : null) != MJError.MaasEC.TimedOut) {
            if ((mJError != null ? mJError.f29625ec : null) != MJError.MaasEC.NetworkFailed) {
                z16 = false;
            }
        }
        this.f299828b = z16;
    }

    public String toString() {
        return "MaasRecommendResult(mjError={" + ((Object) null) + ' ' + ((String) null) + "}, isSuccess=" + this.f299827a + ", isNetError=" + this.f299828b + ')';
    }
}
