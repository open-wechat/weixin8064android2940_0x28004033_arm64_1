package com.tencent.mm.plugin.webview.ui.tools.widget;

/* loaded from: classes6.dex */
public class r2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f177350d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t3 f177351e;

    public r2(t3 t3Var, String str) {
        this.f177351e = t3Var;
        this.f177350d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f177351e.N(this.f177350d);
    }
}
