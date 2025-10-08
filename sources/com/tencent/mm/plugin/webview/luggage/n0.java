package com.tencent.mm.plugin.webview.luggage;

/* loaded from: classes6.dex */
public class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f172545d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f172546e;

    public n0(e0 e0Var, int i16) {
        this.f172546e = e0Var;
        this.f172545d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f172546e.f443451i.c(new m0(this));
    }
}
