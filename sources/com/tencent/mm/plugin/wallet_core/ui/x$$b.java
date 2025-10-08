package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Context;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final /* synthetic */ class x$$b implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f170750d;

    @Override // di5.l
    public final Object invoke(Object obj) {
        Boolean bool = (Boolean) obj;
        x xVar = this.f170750d;
        TextView textView = xVar.f170747i;
        Context context = xVar.f170742d;
        if (textView != null) {
            if (bool.booleanValue()) {
                xVar.f170747i.setText(context.getString(R.string.o2j));
            } else {
                xVar.f170747i.setText(context.getString(R.string.o2k));
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayNotify", "[onBottomTipsClick] payBottomTips:" + xVar.f170747i.hashCode() + ",this:" + xVar.hashCode(), null);
        }
        if (bool.booleanValue()) {
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = context.getString(R.string.ikb);
            b4Var.b(R.raw.toast_ok);
            b4Var.c();
        } else {
            int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var2 = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var2.f198353c = context.getString(R.string.f48773ij5);
            b4Var2.b(R.raw.toast_ok);
            b4Var2.c();
        }
        return oh5.f0.f319900a;
    }
}
