package com.tencent.mm.ui.chatting.viewitems;

import android.widget.PopupWindow;

/* loaded from: classes7.dex */
public class vq implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f192911d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nr f192912e;

    public vq(nx4.c cVar, nr nrVar) {
        this.f192911d = cVar;
        this.f192912e = nrVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f192911d.L(true);
        this.f192912e.f191923k.f342672n = 1;
    }
}
