package com.tencent.mm.plugin.aa.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class o2 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ LaunchAAByPersonAmountSelectUI f68545d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(LaunchAAByPersonAmountSelectUI launchAAByPersonAmountSelectUI) {
        super(false);
        this.f68545d = launchAAByPersonAmountSelectUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        LaunchAAByPersonAmountSelectUI launchAAByPersonAmountSelectUI = this.f68545d;
        Map map = launchAAByPersonAmountSelectUI.f68307r;
        if (map != null && ((HashMap) map).size() > 0) {
            try {
                com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(launchAAByPersonAmountSelectUI);
                f0Var.d(R.string.r);
                f0Var.f(R.string.s);
                f0Var.f198396b.E = new m2(this);
                f0Var.e(R.string.t);
                f0Var.f198396b.F = new n2(this);
                f0Var.h();
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LaunchAAByPersonAmountSelectUI", "clear amount error", null);
            }
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 3, 8);
    }
}
