package com.tencent.mm.plugin.topstory.ui.webview;

/* loaded from: classes6.dex */
public class m0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f165260d;

    /* renamed from: e */
    public final /* synthetic */ l f165261e;

    public m0(l lVar, String str) {
        this.f165261e = lVar;
        this.f165260d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        b.a(this.f165261e, "onWebRecommendPostComments", this.f165260d);
    }
}
