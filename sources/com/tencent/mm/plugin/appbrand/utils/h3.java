package com.tencent.mm.plugin.appbrand.utils;

/* loaded from: classes8.dex */
public class h3 implements fk.j1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f85211a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b3 f85212b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f85213c;

    public h3(String str, b3 b3Var, long j16) {
        this.f85211a = str;
        this.f85212b = b3Var;
        this.f85213c = j16;
    }

    @Override // fk.j1
    public void a(String str, fk.k1 k1Var) {
        long j16 = this.f85213c;
        String str2 = this.f85211a;
        b3 b3Var = this.f85212b;
        d3.a(str2, b3Var, str, j16);
        if (b3Var instanceof c3) {
            ((c3) b3Var).a(k1Var);
        }
    }
}
