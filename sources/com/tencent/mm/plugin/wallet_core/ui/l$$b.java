package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final /* synthetic */ class l$$b implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f170360d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f170361e;

    public /* synthetic */ l$$b(l lVar, View view) {
        this.f170360d = lVar;
        this.f170361e = view;
    }

    @Override // di5.l
    public final Object invoke(Object obj) {
        Boolean bool = (Boolean) obj;
        l lVar = this.f170360d;
        lVar.getClass();
        View view = this.f170361e;
        boolean z16 = view instanceof TextView;
        Context context = lVar.f170351d;
        if (z16) {
            if (bool.booleanValue()) {
                ((TextView) view).setText(context.getString(R.string.o2j));
            } else {
                ((TextView) view).setText(context.getString(R.string.o2k));
            }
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
