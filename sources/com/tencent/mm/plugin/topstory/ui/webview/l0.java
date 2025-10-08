package com.tencent.mm.plugin.topstory.ui.webview;

/* loaded from: classes6.dex */
public class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f165257d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f165258e;

    public l0(l lVar, String str) {
        this.f165258e = lVar;
        this.f165257d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        b.a(this.f165258e, "onWebRecommendSetComments", this.f165257d);
    }
}
