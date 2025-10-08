package ey2;

import android.view.View;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayMainUI;
import com.tencent.mm.plugin.wallet_core.ui.c7;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.aw4;

/* loaded from: classes4.dex */
public class p0 implements c7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ aw4 f224566a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HoneyPayMainUI f224567b;

    public p0(HoneyPayMainUI honeyPayMainUI, aw4 aw4Var) {
        this.f224567b = honeyPayMainUI;
        this.f224566a = aw4Var;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.c7
    public void a(View view) {
        aw4 aw4Var = this.f224566a;
        if (!x8.K0(aw4Var.f395142e)) {
            com.tencent.mm.wallet_core.ui.r1.a0(this.f224567b.getContext(), aw4Var.f395142e, true);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15191, 1, 0, 0, 0, 0, 0);
    }
}
