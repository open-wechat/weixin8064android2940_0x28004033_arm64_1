package bg2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ v0 f15625d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(v0 v0Var) {
        super(0);
        this.f15625d = v0Var;
    }

    @Override // di5.a
    public Object invoke() {
        v0 v0Var = this.f15625d;
        if (v0Var.f15645h == 0 && mh2.d.f304978a.e()) {
            m2.j("Finder.NearbyLivePresenter", "requestRefreshForPermission first enter asyncRequestLbs", null);
            ah0.v.K("LbsPresenter_requestLbs", true, p0.f15591d);
            v0Var.k0();
        } else if (!v0Var.f15660z) {
            v0Var.f15660z = true;
            ah0.v.K("LbsPresenter_requestLbs", true, new r0(v0Var));
        }
        return oh5.f0.f319900a;
    }
}
