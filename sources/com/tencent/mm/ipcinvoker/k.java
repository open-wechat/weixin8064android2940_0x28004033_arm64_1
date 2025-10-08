package com.tencent.mm.ipcinvoker;

/* loaded from: classes6.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Class f64360d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f64361e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f64362f;

    public k(q qVar, Class cls, String str) {
        this.f64362f = qVar;
        this.f64360d = cls;
        this.f64361e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        d0.l(this.f64360d);
        this.f64362f.a(this.f64361e, false);
        d0.l(null);
    }
}
