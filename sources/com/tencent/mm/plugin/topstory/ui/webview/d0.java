package com.tencent.mm.plugin.topstory.ui.webview;

/* loaded from: classes6.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l94.a f165209d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f165210e;

    public d0(l lVar, l94.a aVar) {
        this.f165210e = lVar;
        this.f165209d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        b.a(this.f165210e, "onUniformReddotDataChanged", this.f165209d.toJson().toString());
    }
}
