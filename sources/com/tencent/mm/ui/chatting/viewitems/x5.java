package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;

/* loaded from: classes7.dex */
public final class x5 implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z5 f193017d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f193018e;

    public x5(z5 z5Var, di5.a aVar) {
        this.f193017d = z5Var;
        this.f193018e = aVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        this.f193017d.clickArea.removeOnAttachStateChangeListener(this);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgEcsGiftChatroom", "post async runnable", null);
        boolean zC = com.tencent.mm.sdk.platformtools.r3.c();
        di5.a aVar = this.f193018e;
        if (zC) {
            com.tencent.mm.sdk.platformtools.f4.f182064b.f182065a.d(new d6(aVar));
        } else {
            ah0.v.V(aVar);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }
}
