package com.tencent.mm.plugin.account.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class t1 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GateWayMobileUI f69826a;

    public t1(GateWayMobileUI gateWayMobileUI) {
        this.f69826a = gateWayMobileUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        View view;
        TextView textView;
        GateWayMobileUI gateWayMobileUI = this.f69826a;
        if (gateWayMobileUI.f69037i && gateWayMobileUI.f69038m) {
            gateWayMobileUI.L6();
            return;
        }
        com.tencent.mm.ui.widget.dialog.o3 o3Var = gateWayMobileUI.f69039n;
        if (o3Var == null || (view = o3Var.f198538g) == null || (textView = (TextView) view.findViewById(R.id.rqc)) == null) {
            return;
        }
        textView.setTextColor(gateWayMobileUI.getColor(R.color.Red_100));
    }
}
