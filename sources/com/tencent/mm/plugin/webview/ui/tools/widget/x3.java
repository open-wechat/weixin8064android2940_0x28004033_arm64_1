package com.tencent.mm.plugin.webview.ui.tools.widget;

/* loaded from: classes6.dex */
public final class x3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n4 f177430d;

    public x3(n4 n4Var) {
        this.f177430d = n4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f177430d.f().requestLayout();
    }
}
