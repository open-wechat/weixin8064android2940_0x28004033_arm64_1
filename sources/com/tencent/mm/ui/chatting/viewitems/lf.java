package com.tencent.mm.ui.chatting.viewitems;

import android.widget.PopupWindow;

/* loaded from: classes7.dex */
public class lf implements PopupWindow.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ hf f191721d;

    /* renamed from: e */
    public final /* synthetic */ Cif f191722e;

    public lf(Cif cif, hf hfVar) {
        this.f191722e = cif;
        this.f191721d = hfVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f191722e.f191489s.L(true);
        this.f191721d.f191403g.f342672n = 1;
    }
}
