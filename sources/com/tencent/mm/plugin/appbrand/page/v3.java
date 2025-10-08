package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes6.dex */
public class v3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f82060d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g3 f82061e;

    public v3(g3 g3Var, String str) {
        this.f82061e = g3Var;
        this.f82060d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f82061e.P(this.f82060d);
    }
}
