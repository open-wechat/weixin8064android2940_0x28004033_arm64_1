package com.tencent.mm.plugin.topstory.ui.webview;

/* loaded from: classes6.dex */
public class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f165238d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f165239e;

    public k0(l lVar, String str) {
        this.f165239e = lVar;
        this.f165238d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        b.a(this.f165239e, "onWebRecommendCommCgiResult", this.f165238d);
    }
}
