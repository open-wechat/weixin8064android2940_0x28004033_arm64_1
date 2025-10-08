package bg2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.live.NearbyLiveFeedLoader;
import com.tencent.mm.sdk.platformtools.a3;
import s65.q3;

/* loaded from: classes9.dex */
public final class n0 implements yt4.l0 {

    /* renamed from: a */
    public final /* synthetic */ v0 f15568a;

    public n0(v0 v0Var) {
        this.f15568a = v0Var;
    }

    @Override // yt4.l0
    public final void onOp(Boolean bool) {
        kotlin.jvm.internal.o.d(bool);
        boolean zBooleanValue = bool.booleanValue();
        v0 v0Var = this.f15568a;
        if (zBooleanValue) {
            NearbyLiveFeedLoader nearbyLiveFeedLoader = v0Var.f15657w;
            kotlin.jvm.internal.o.d(nearbyLiveFeedLoader);
            nearbyLiveFeedLoader.d(v0Var.t(), v0Var.r(), v0Var.f15648n);
        } else {
            q3 q3Var = new q3(0);
            q3Var.f352590c = a3.f181960a.getResources().getString(R.string.era);
            q3Var.f352589b = -2;
            v0Var.f(q3Var);
        }
    }
}
