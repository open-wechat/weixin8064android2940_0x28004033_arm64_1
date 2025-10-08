package com.tencent.mm.plugin.record.ui.viewWrappers;

import android.widget.PopupWindow;
import android.widget.TextView;
import bv4.n0;

/* loaded from: classes7.dex */
public class x implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f146366d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f146367e;

    public x(y yVar, TextView textView) {
        this.f146367e = yVar;
        this.f146366d = textView;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        y yVar = this.f146367e;
        boolean z16 = yVar.f146369e;
        rh3.b bVar = yVar.f146371g;
        String str = z16 ? bVar.f345980a.f416081f : yVar.f146370f.f319689f;
        TextView textView = this.f146366d;
        textView.setText(str);
        yVar.f146373i.getClass();
        int i16 = bVar.f345984e;
        int i17 = i16 == 1 ? 6 : i16 == 0 ? 4 : 0;
        ((w90.e) ((x90.x) n0.c(x90.x.class))).getClass();
        com.tencent.mm.pluginsdk.ui.span.a0.o(textView, 1, i17, null, null, true, true);
    }
}
