package com.tencent.mm.plugin.appbrand.utils;

/* loaded from: classes8.dex */
public class y2 implements fk.j1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f85364a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f85365b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b3 f85366c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f85367d;

    public y2(long j16, String str, b3 b3Var, long j17) {
        this.f85364a = j16;
        this.f85365b = str;
        this.f85366c = b3Var;
        this.f85367d = j17;
    }

    @Override // fk.j1
    public void a(String str, fk.k1 k1Var) {
        if (k1Var.sourceLength <= 0) {
            k1Var.sourceLength = (int) this.f85364a;
        }
        String str2 = this.f85365b;
        long j16 = this.f85367d;
        b3 b3Var = this.f85366c;
        d3.a(str2, b3Var, str, j16);
        if (b3Var instanceof c3) {
            ((c3) b3Var).a(k1Var);
        }
    }
}
