package com.tencent.mm.plugin.topstory.ui.webview;

/* loaded from: classes6.dex */
public class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f165262d;

    /* renamed from: e */
    public final /* synthetic */ l f165263e;

    public n(l lVar, String str) {
        this.f165263e = lVar;
        this.f165262d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        b.a(this.f165263e, "onWebRecommendInfoUpdate", this.f165262d);
    }
}
