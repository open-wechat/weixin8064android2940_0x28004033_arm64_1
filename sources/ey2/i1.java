package ey2;

import android.view.View;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayReceiveCardUI;
import wq4.s45;

/* loaded from: classes4.dex */
public class i1 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a */
    public final /* synthetic */ s45 f224545a;

    /* renamed from: b */
    public final /* synthetic */ HoneyPayReceiveCardUI f224546b;

    public i1(HoneyPayReceiveCardUI honeyPayReceiveCardUI, s45 s45Var) {
        this.f224546b = honeyPayReceiveCardUI;
        this.f224545a = s45Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) {
        com.tencent.mm.wallet_core.ui.r1.Y(this.f224546b, this.f224545a.f409603o.f400096f, true);
    }
}
