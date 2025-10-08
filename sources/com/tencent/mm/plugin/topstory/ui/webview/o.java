package com.tencent.mm.plugin.topstory.ui.webview;

/* loaded from: classes6.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f165264d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f165265e;

    public o(l lVar, String str) {
        this.f165265e = lVar;
        this.f165264d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        b.a(this.f165265e, "onWebRecommendNotifyReddotExtMsg", this.f165264d);
    }
}
