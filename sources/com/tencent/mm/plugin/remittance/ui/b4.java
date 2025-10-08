package com.tencent.mm.plugin.remittance.ui;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class b4 implements yd3.a {

    /* renamed from: a */
    public final /* synthetic */ d4 f148323a;

    public b4(d4 d4Var) {
        this.f148323a = d4Var;
    }

    @Override // yd3.a
    public void onClick(View view) {
        d4 d4Var = this.f148323a;
        d4Var.f148357e.V.setVisibility(8);
        d4Var.f148357e.W.setVisibility(0);
        RemittanceDetailUI remittanceDetailUI = d4Var.f148357e;
        com.tencent.mm.ui.tools.s6.a(remittanceDetailUI, (ViewGroup) remittanceDetailUI.findViewById(R.id.root_view), d4Var.f148357e.findViewById(R.id.kp4), d4Var.f148357e.findViewById(R.id.lva), d4Var.f148357e.findViewById(R.id.lvx), 72);
    }
}
