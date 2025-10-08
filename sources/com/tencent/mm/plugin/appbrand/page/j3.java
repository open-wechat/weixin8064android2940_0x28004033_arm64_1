package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class j3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f81679d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f81680e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g3 f81681f;

    public j3(g3 g3Var, u2 u2Var, String str) {
        this.f81681f = g3Var;
        this.f81679d = u2Var;
        this.f81680e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iIndexOf;
        u2 u2Var = this.f81679d;
        g3 g3Var = this.f81681f;
        synchronized (g3Var.f81555o) {
            iIndexOf = g3Var.f81556p.indexOf(u2Var);
        }
        g3.f(g3Var, iIndexOf, this.f81680e, null, null);
    }
}
