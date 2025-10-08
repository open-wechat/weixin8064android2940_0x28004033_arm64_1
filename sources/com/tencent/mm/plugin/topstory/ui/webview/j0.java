package com.tencent.mm.plugin.topstory.ui.webview;

/* loaded from: classes6.dex */
public class j0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f165235d;

    /* renamed from: e */
    public final /* synthetic */ l f165236e;

    public j0(l lVar, String str) {
        this.f165236e = lVar;
        this.f165235d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        b.a(this.f165236e, "onBackFromTransient", this.f165235d);
    }
}
