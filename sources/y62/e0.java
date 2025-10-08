package y62;

import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes3.dex */
public final class e0 implements y45.u1 {

    /* renamed from: a */
    public final /* synthetic */ k0 f430502a;

    /* renamed from: b */
    public final /* synthetic */ MMSwitchBtn f430503b;

    public e0(k0 k0Var, MMSwitchBtn mMSwitchBtn) {
        this.f430502a = k0Var;
        this.f430503b = mMSwitchBtn;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorSkinSegSettingDialogController", "#initView-click", null);
        kotlinx.coroutines.q2 q2Var = this.f430502a.f431068q;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        k0 k0Var = this.f430502a;
        k0Var.f431068q = ld2.u.p(k0Var, null, null, new d0(k0Var, z16, this.f430503b, null), 3, null);
    }
}
