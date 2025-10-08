package com.tencent.mm.plugin.remittance.ui;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class e4 implements yd3.a {

    /* renamed from: a */
    public final /* synthetic */ g4 f148380a;

    public e4(g4 g4Var) {
        this.f148380a = g4Var;
    }

    @Override // yd3.a
    public void onClick(View view) {
        g4 g4Var = this.f148380a;
        g4Var.f148421e.f148068y.setVisibility(8);
        g4Var.f148421e.f148071z.setVisibility(0);
        RemittanceDetailUI remittanceDetailUI = g4Var.f148421e;
        com.tencent.mm.ui.tools.s6.a(remittanceDetailUI, (ViewGroup) remittanceDetailUI.findViewById(R.id.root_view), g4Var.f148421e.findViewById(R.id.kp4), g4Var.f148421e.findViewById(R.id.lva), g4Var.f148421e.findViewById(R.id.lvx), 72);
    }
}
