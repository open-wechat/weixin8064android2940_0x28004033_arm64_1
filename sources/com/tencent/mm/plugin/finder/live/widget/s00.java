package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class s00 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f113095a;

    public s00(Runnable runnable) {
        this.f113095a = runnable;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        this.f113095a.run();
    }
}
