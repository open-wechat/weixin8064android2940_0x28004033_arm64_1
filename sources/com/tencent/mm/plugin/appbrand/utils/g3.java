package com.tencent.mm.plugin.appbrand.utils;

/* loaded from: classes8.dex */
public class g3 implements fk.j1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f85203a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b3 f85204b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f85205c;

    public g3(String str, b3 b3Var, long j16) {
        this.f85203a = str;
        this.f85204b = b3Var;
        this.f85205c = j16;
    }

    @Override // fk.j1
    public void a(String str, fk.k1 k1Var) {
        long j16 = this.f85205c;
        String str2 = this.f85203a;
        b3 b3Var = this.f85204b;
        d3.a(str2, b3Var, str, j16);
        if (b3Var instanceof c3) {
            ((c3) b3Var).a(k1Var);
        }
    }
}
