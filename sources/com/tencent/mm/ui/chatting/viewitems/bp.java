package com.tencent.mm.ui.chatting.viewitems;

import android.widget.PopupWindow;

/* loaded from: classes7.dex */
public class bp implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f190675d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cq f190676e;

    public bp(nx4.c cVar, cq cqVar) {
        this.f190675d = cVar;
        this.f190676e = cqVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f190675d.L(true);
        this.f190676e.f190760n.f342672n = 1;
    }
}
