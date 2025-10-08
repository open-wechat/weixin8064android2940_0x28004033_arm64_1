package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes8.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f77566d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f77567e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j0 f77568f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f77569g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f77570h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f77571i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.c0 f77572m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ m f77573n;

    public o(m mVar, int i16, String str, j0 j0Var, String str2, String str3, int i17, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var) {
        this.f77573n = mVar;
        this.f77566d = i16;
        this.f77567e = str;
        this.f77568f = j0Var;
        this.f77569g = str2;
        this.f77570h = str3;
        this.f77571i = i17;
        this.f77572m = c0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f77573n.f76752p.a(this.f77566d, this.f77567e);
        m mVar = this.f77573n;
        mVar.O(this.f77568f, this.f77569g, this.f77570h, this.f77571i, this.f77572m, mVar.L().getLooper());
    }
}
