package b92;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import s65.v1;

/* loaded from: classes3.dex */
public final class q0 implements v1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f13349d;

    public q0(c1 c1Var) {
        this.f13349d = c1Var;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        c1 c1Var = this.f13349d;
        c1Var.f13237i.setVisibility(0);
        m2.j(c1Var.f13233e, "onAnimationStart", null);
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        c1 c1Var = this.f13349d;
        c1Var.f13237i.setVisibility(4);
        c1Var.f13238j.setText("");
        c1Var.f13238j.setVisibility(8);
        m2.j(c1Var.f13233e, "onAnimationEnd", null);
    }

    @Override // s65.v1
    public void d(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
    }
}
