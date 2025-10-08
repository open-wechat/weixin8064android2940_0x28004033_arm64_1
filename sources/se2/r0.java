package se2;

import com.tencent.mm.sdk.platformtools.m2;
import qe2.z2;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class r0 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f355100a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q01.b f355101b;

    public r0(v0 v0Var, q01.b bVar) {
        this.f355100a = v0Var;
        this.f355101b = bVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        tr1 tr1Var;
        if (z16) {
            v0 v0Var = this.f355100a;
            xd2.x xVar = ((z2) v0Var.f355132a.P0(z2.class)).f336339m;
            if (xVar == null || (tr1Var = xVar.f422778d) == null || ld2.u.e(v0Var.f355132a, kotlinx.coroutines.p1.f293216c, null, new q0(v0Var, this.f355101b, tr1Var, null), 2, null) == null) {
                m2.e("VisitorLotteryCardDoneWidget", "post addr but lotteryInfo is empty!", null);
            }
        }
    }
}
