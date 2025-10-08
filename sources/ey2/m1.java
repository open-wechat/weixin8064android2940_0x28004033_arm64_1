package ey2;

import android.view.View;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayReceiveCardUI;
import com.tencent.mm.plugin.wallet_core.ui.c7;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.s45;

/* loaded from: classes4.dex */
public class m1 implements c7 {

    /* renamed from: a */
    public final /* synthetic */ s45 f224559a;

    /* renamed from: b */
    public final /* synthetic */ HoneyPayReceiveCardUI f224560b;

    public m1(HoneyPayReceiveCardUI honeyPayReceiveCardUI, s45 s45Var) {
        this.f224560b = honeyPayReceiveCardUI;
        this.f224559a = s45Var;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.c7
    public void a(View view) {
        s45 s45Var = this.f224559a;
        if (!x8.K0(s45Var.f409599h)) {
            com.tencent.mm.wallet_core.ui.r1.Y(this.f224560b.getContext(), s45Var.f409599h, false);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15191, 0, 1, 0, 0, 0, 0);
    }
}
