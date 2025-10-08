package com.tencent.mm.plugin.finder.profile.uic;

import android.content.Context;
import android.widget.PopupWindow;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class p8 implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f117224d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b32.s1 f117225e;

    public p8(lb lbVar, b32.s1 s1Var) {
        this.f117224d = lbVar;
        this.f117225e = s1Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        lb lbVar = this.f117224d;
        TextView textViewU3 = lbVar.U3();
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = lbVar.f117057h.getContext();
        String strJ0 = this.f117225e.J0();
        ((w90.e) xVar).getClass();
        textViewU3.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strJ0));
    }
}
