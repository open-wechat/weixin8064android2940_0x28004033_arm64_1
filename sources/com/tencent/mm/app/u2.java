package com.tencent.mm.app;

/* loaded from: classes10.dex */
public class u2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x2 f51208d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f51209e;

    public u2(x2 x2Var, String str) {
        this.f51208d = x2Var;
        this.f51209e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f51208d.a(this.f51209e);
    }
}
