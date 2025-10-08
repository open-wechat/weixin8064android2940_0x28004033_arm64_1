package com.tencent.mm.plugin.remittance.ui;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class f4 implements yd3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g4 f148405a;

    public f4(g4 g4Var) {
        this.f148405a = g4Var;
    }

    @Override // yd3.a
    public void onClick(View view) {
        g4 g4Var = this.f148405a;
        g4Var.f148421e.f148068y.setVisibility(0);
        g4Var.f148421e.f148071z.setVisibility(8);
        RemittanceDetailUI remittanceDetailUI = g4Var.f148421e;
        com.tencent.mm.ui.tools.s6.a(remittanceDetailUI, (ViewGroup) remittanceDetailUI.findViewById(R.id.root_view), g4Var.f148421e.findViewById(R.id.f42599kp4), g4Var.f148421e.findViewById(R.id.lva), g4Var.f148421e.findViewById(R.id.lvx), 72);
    }
}
