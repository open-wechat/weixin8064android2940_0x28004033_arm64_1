package qe2;

import wq4.kb4;
import wq4.mm1;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class b0 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f336091a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q01.b f336092b;

    public b0(v0 v0Var, q01.b bVar) {
        this.f336091a = v0Var;
        this.f336092b = bVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        tr1 tr1Var;
        kb4 kb4Var;
        if (z16) {
            v0 v0Var = this.f336091a;
            mm1 mm1Var = v0Var.R;
            boolean z17 = mm1Var != null && mm1Var.getInteger(10) == 3;
            q01.b bVar = this.f336092b;
            if (z17) {
                mm1 mm1Var2 = v0Var.R;
                if (mm1Var2 == null || (kb4Var = (kb4) mm1Var2.getCustom(13)) == null || d05.e.launch$default(v0Var, kotlinx.coroutines.p1.f293216c, null, new j0(v0Var, bVar, kb4Var, null), 2, null) == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("FinderLiveLotteryAudienceUIC", "post addr but lotteryInfo is empty!", null);
                    return;
                }
                return;
            }
            mm1 mm1Var3 = v0Var.R;
            if (mm1Var3 == null || (tr1Var = (tr1) mm1Var3.getCustom(1)) == null || d05.e.launch$default(v0Var, kotlinx.coroutines.p1.f293216c, null, new l0(v0Var, bVar, tr1Var, null), 2, null) == null) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderLiveLotteryAudienceUIC", "post addr but lotteryInfo is empty!", null);
            }
        }
    }
}
