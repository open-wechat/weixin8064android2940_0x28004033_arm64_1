package e2;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class g extends d0 {

    /* renamed from: b, reason: collision with root package name */
    public a2.r f217820b;

    /* renamed from: c, reason: collision with root package name */
    public float f217821c;

    /* renamed from: d, reason: collision with root package name */
    public List f217822d;

    /* renamed from: e, reason: collision with root package name */
    public float f217823e;

    /* renamed from: f, reason: collision with root package name */
    public float f217824f;

    /* renamed from: g, reason: collision with root package name */
    public a2.r f217825g;

    /* renamed from: h, reason: collision with root package name */
    public int f217826h;

    /* renamed from: i, reason: collision with root package name */
    public int f217827i;

    /* renamed from: j, reason: collision with root package name */
    public float f217828j;

    /* renamed from: k, reason: collision with root package name */
    public float f217829k;

    /* renamed from: l, reason: collision with root package name */
    public float f217830l;

    /* renamed from: m, reason: collision with root package name */
    public float f217831m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f217832n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f217833o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f217834p;

    /* renamed from: q, reason: collision with root package name */
    public c2.n f217835q;

    /* renamed from: r, reason: collision with root package name */
    public final a2.p0 f217836r;

    /* renamed from: s, reason: collision with root package name */
    public final a2.p0 f217837s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f217838t;

    /* renamed from: u, reason: collision with root package name */
    public final c0 f217839u;

    public g() {
        super(null);
        this.f217821c = 1.0f;
        int i16 = p1.f217927a;
        this.f217822d = ph5.p0.f327427d;
        this.f217823e = 1.0f;
        this.f217826h = 0;
        this.f217827i = 0;
        this.f217828j = 4.0f;
        this.f217830l = 1.0f;
        this.f217832n = true;
        this.f217833o = true;
        this.f217834p = true;
        this.f217836r = a2.k.a();
        this.f217837s = a2.k.a();
        this.f217838t = oh5.h.b(oh5.i.f319905f, f.f217816d);
        this.f217839u = new c0();
    }

    @Override // e2.d0
    public void a(c2.i iVar) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        if (this.f217832n) {
            c0 c0Var = this.f217839u;
            ((ArrayList) c0Var.f217772a).clear();
            a2.p0 p0Var = this.f217836r;
            ((a2.i) p0Var).c();
            List nodes = this.f217822d;
            kotlin.jvm.internal.o.g(nodes, "nodes");
            ((ArrayList) c0Var.f217772a).addAll(nodes);
            c0Var.c(p0Var);
            e();
        } else if (this.f217834p) {
            e();
        }
        this.f217832n = false;
        this.f217834p = false;
        a2.r rVar = this.f217820b;
        a2.p0 p0Var2 = this.f217837s;
        if (rVar != null) {
            c2.h.e(iVar, p0Var2, rVar, this.f217821c, null, null, 0, 56, null);
        }
        a2.r rVar2 = this.f217825g;
        if (rVar2 != null) {
            c2.n nVar = this.f217835q;
            if (this.f217833o || nVar == null) {
                nVar = new c2.n(this.f217824f, this.f217828j, this.f217826h, this.f217827i, null, 16, null);
                this.f217835q = nVar;
                this.f217833o = false;
            }
            c2.h.e(iVar, p0Var2, rVar2, this.f217823e, nVar, null, 0, 48, null);
        }
    }

    public final void e() {
        Path path;
        a2.p0 p0Var = this.f217837s;
        ((a2.i) p0Var).c();
        boolean z16 = this.f217829k == 0.0f;
        a2.p0 p0Var2 = this.f217836r;
        if (z16) {
            if (this.f217830l == 1.0f) {
                a2.o0.a(p0Var, p0Var2, 0L, 2, null);
                return;
            }
        }
        oh5.g gVar = this.f217838t;
        a2.j jVar = (a2.j) ((a2.s0) gVar.getValue());
        if (p0Var2 != null) {
            jVar.getClass();
            if (!(p0Var2 instanceof a2.i)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            path = ((a2.i) p0Var2).f721a;
        } else {
            path = null;
        }
        jVar.f733a.setPath(path, false);
        float length = ((a2.j) ((a2.s0) gVar.getValue())).f733a.getLength();
        float f16 = this.f217829k;
        float f17 = this.f217831m;
        float f18 = ((f16 + f17) % 1.0f) * length;
        float f19 = ((this.f217830l + f17) % 1.0f) * length;
        if (f18 <= f19) {
            ((a2.j) ((a2.s0) gVar.getValue())).a(f18, f19, p0Var, true);
        } else {
            ((a2.j) ((a2.s0) gVar.getValue())).a(f18, length, p0Var, true);
            ((a2.j) ((a2.s0) gVar.getValue())).a(0.0f, f19, p0Var, true);
        }
    }

    public String toString() {
        return this.f217836r.toString();
    }
}
