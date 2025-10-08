package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class d2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h2 f81470d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean[] f81471e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f81472f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x1 f81473g;

    public d2(x1 x1Var, h2 h2Var, boolean[] zArr, String str) {
        this.f81473g = x1Var;
        this.f81470d = h2Var;
        this.f81471e = zArr;
        this.f81472f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        h2 h2Var = this.f81470d;
        if (h2Var != null) {
            boolean z16 = this.f81471e[0];
            x1 x1Var = this.f81473g;
            if (z16) {
                h2Var.a(x1Var, this.f81472f);
            } else {
                x1Var.post(new c2(this));
            }
        }
    }
}
