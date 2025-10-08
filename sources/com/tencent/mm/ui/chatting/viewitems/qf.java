package com.tencent.mm.ui.chatting.viewitems;

import android.widget.PopupWindow;

/* loaded from: classes7.dex */
public class qf implements PopupWindow.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ hf f192165d;

    /* renamed from: e */
    public final /* synthetic */ tf f192166e;

    public qf(tf tfVar, hf hfVar) {
        this.f192166e = tfVar;
        this.f192165d = hfVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f192166e.f192710s.L(true);
        this.f192165d.f191403g.f342672n = 1;
    }
}
