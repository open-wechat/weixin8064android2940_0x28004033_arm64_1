package com.tencent.mm.ui.chatting.component;

import android.view.View;

/* loaded from: classes14.dex */
public final class s implements View.OnAttachStateChangeListener {

    /* renamed from: d */
    public final z f188056d;

    /* renamed from: e */
    public final String f188057e;

    public s(z statefulStatInfo) {
        kotlin.jvm.internal.o.g(statefulStatInfo, "statefulStatInfo");
        this.f188056d = statefulStatInfo;
        this.f188057e = "AppMsgWxaViewAttachStateChangeListener#" + statefulStatInfo.f188393a.f187963a;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        this.f188056d.f188393a.b(null);
    }

    public String toString() {
        return this.f188057e;
    }
}
