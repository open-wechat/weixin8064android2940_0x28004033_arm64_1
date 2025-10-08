package com.tencent.mm.plugin.appbrand.widget.input;

/* loaded from: classes8.dex */
public class m1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.page.p5 f86281d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f86282e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Integer f86283f;

    public m1(com.tencent.mm.plugin.appbrand.page.p5 p5Var, String str, Integer num) {
        this.f86281d = p5Var;
        this.f86282e = str;
        this.f86283f = num;
    }

    @Override // java.lang.Runnable
    public void run() {
        o4 o4VarA;
        t0.b bVar = q1.f86372f;
        com.tencent.mm.plugin.appbrand.page.p5 p5Var = this.f86281d;
        s4 s4Var = (s4) bVar.getOrDefault(p5Var, null);
        if (s4Var == null || (o4VarA = q1.a(p5Var, ((d4) s4Var).getInputId())) == null) {
            return;
        }
        o4VarA.d(this.f86282e, this.f86283f);
    }
}
