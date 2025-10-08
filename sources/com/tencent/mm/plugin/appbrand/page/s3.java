package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class s3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f81983d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f81984e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g3 f81985f;

    public s3(g3 g3Var, boolean z16, u2 u2Var) {
        this.f81985f = g3Var;
        this.f81983d = z16;
        this.f81984e = u2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f81983d) {
            this.f81985f.a0(this.f81984e);
        }
    }
}
