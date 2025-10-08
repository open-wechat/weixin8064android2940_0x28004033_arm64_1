package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;

/* loaded from: classes7.dex */
public class z3 implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f4 f193162d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f193163e;

    public z3(f4 f4Var, Runnable runnable) {
        this.f193162d = f4Var;
        this.f193163e = runnable;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f193162d.clickArea.removeOnAttachStateChangeListener(this);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgC2C", "post async runnable %s", this.f193163e);
        Runnable runnable = this.f193163e;
        if (com.tencent.mm.sdk.platformtools.r3.c()) {
            com.tencent.mm.sdk.platformtools.f4.f182064b.f182065a.d(runnable);
        } else {
            ((rd5.t0) rd5.t0.f344539d).B(runnable);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
    }
}
