package y62;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class lj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f431189d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wj f431190e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f431191f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj(com.tencent.mm.modelbase.f fVar, wj wjVar, kotlin.jvm.internal.h0 h0Var) {
        super(0);
        this.f431189d = fVar;
        this.f431190e = wjVar;
        this.f431191f = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        kotlin.jvm.internal.h0 h0Var = this.f431191f;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = (com.tencent.mm.ui.widget.dialog.r3) h0Var.f292782d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        h0Var.f292782d = null;
        com.tencent.mm.modelbase.f fVar = this.f431189d;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            wj wjVar = this.f431190e;
            wjVar.N3();
            tw4.u7.h(wjVar.B3(), wjVar.B3().getResources().getString(R.string.f47475dl4));
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_ACCOUNT_LIVE_VISITOR_HONOR_RANK_SWITCH_ENABLE_BOOLEAN_SYNC, Boolean.TRUE);
            d72.b.M3(wjVar, aj0.b.X1, null, 2, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveHonorVisitorGuideController", "CgiFinderLiveModBasicInfo failed. errType=" + fVar.f66520a + " errCode=" + fVar.f66521b, null);
        }
        return oh5.f0.f319900a;
    }
}
