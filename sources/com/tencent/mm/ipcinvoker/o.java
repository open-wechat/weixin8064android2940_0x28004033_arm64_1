package com.tencent.mm.ipcinvoker;

/* loaded from: classes6.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Class f64378d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f64379e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f64380f;

    public o(q qVar, Class cls, String str) {
        this.f64380f = qVar;
        this.f64378d = cls;
        this.f64379e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        d0.l(this.f64378d);
        this.f64380f.a(this.f64379e, false);
        d0.l(null);
    }
}
