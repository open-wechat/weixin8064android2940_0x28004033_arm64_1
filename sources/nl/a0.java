package nl;

import yg.d3;
import yg.o2;
import yg.x2;

/* loaded from: classes11.dex */
public class a0 extends d3 {

    /* renamed from: d, reason: collision with root package name */
    public x2 f312524d = x2.b(0L);

    /* renamed from: e, reason: collision with root package name */
    public x2 f312525e = x2.b(0L);

    /* renamed from: f, reason: collision with root package name */
    public x2 f312526f = x2.b(0L);

    /* renamed from: g, reason: collision with root package name */
    public x2 f312527g = x2.b(0L);

    /* renamed from: h, reason: collision with root package name */
    public x2 f312528h = x2.b(0L);

    /* renamed from: i, reason: collision with root package name */
    public x2 f312529i = x2.b(0L);

    /* renamed from: j, reason: collision with root package name */
    public x2 f312530j = x2.b(0L);

    public static a0 b() {
        a0 a0Var = new a0();
        y yVar = w.f312612d;
        a0Var.f312524d = x2.b(Long.valueOf(yVar.f312637c));
        a0Var.f312525e = x2.b(Long.valueOf(yVar.f312640f));
        y yVar2 = w.f312614f;
        a0Var.f312526f = x2.b(Long.valueOf(yVar2.f312637c));
        a0Var.f312527g = x2.b(Long.valueOf(yVar2.f312640f));
        y yVar3 = w.f312618j;
        a0Var.f312528h = x2.b(Long.valueOf(yVar3.f312637c));
        a0Var.f312529i = x2.b(Long.valueOf(yVar3.f312640f));
        a0Var.f312530j = x2.b(Long.valueOf(w.f312611c));
        return a0Var;
    }

    @Override // yg.d3
    public o2 a(d3 d3Var) {
        return new z(this, (a0) d3Var, this);
    }
}
