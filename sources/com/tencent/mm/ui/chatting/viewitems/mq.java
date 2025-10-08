package com.tencent.mm.ui.chatting.viewitems;

import android.widget.PopupWindow;

/* loaded from: classes7.dex */
public class mq implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f191812d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nr f191813e;

    public mq(nx4.c cVar, nr nrVar) {
        this.f191812d = cVar;
        this.f191813e = nrVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f191812d.L(true);
        this.f191813e.f191925m.f342672n = 1;
    }
}
