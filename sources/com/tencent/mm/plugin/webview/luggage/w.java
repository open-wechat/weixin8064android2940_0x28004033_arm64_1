package com.tencent.mm.plugin.webview.luggage;

/* loaded from: classes6.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zc.o0 f172608d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f172609e;

    public w(zc.o0 o0Var, String str) {
        this.f172608d = o0Var;
        this.f172609e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f172608d.c(new v(this));
    }
}
