package com.tencent.mm.plugin.remittance.ui;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class c4 implements yd3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d4 f148343a;

    public c4(d4 d4Var) {
        this.f148343a = d4Var;
    }

    @Override // yd3.a
    public void onClick(View view) {
        d4 d4Var = this.f148343a;
        d4Var.f148357e.V.setVisibility(0);
        d4Var.f148357e.W.setVisibility(8);
        RemittanceDetailUI remittanceDetailUI = d4Var.f148357e;
        com.tencent.mm.ui.tools.s6.a(remittanceDetailUI, (ViewGroup) remittanceDetailUI.findViewById(R.id.root_view), d4Var.f148357e.findViewById(R.id.f42599kp4), d4Var.f148357e.findViewById(R.id.lva), d4Var.f148357e.findViewById(R.id.lvx), 72);
    }
}
