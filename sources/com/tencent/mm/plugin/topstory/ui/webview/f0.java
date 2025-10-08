package com.tencent.mm.plugin.topstory.ui.webview;

/* loaded from: classes6.dex */
public class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l94.b f165214d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f165215e;

    public f0(l lVar, l94.b bVar) {
        this.f165215e = lVar;
        this.f165214d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        b.a(this.f165215e, "onUniformReddotDataChanged", this.f165214d.toJson().toString());
    }
}
