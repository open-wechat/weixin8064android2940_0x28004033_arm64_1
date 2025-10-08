package y1;

import androidx.compose.ui.platform.e3;
import androidx.compose.ui.platform.f3;
import androidx.compose.ui.platform.i3;
import o2.g1;
import q2.c1;
import q2.r1;
import q2.s1;

/* loaded from: classes12.dex */
public final class p extends i3 implements p2.b, p2.d, s1, g1 {

    /* renamed from: a1 */
    public static final /* synthetic */ int f428671a1 = 0;

    /* renamed from: d */
    public p f428672d;

    /* renamed from: e */
    public final k1.i f428673e;

    /* renamed from: f */
    public j0 f428674f;

    /* renamed from: g */
    public p f428675g;

    /* renamed from: h */
    public i f428676h;

    /* renamed from: i */
    public i2.b f428677i;

    /* renamed from: m */
    public o2.f f428678m;

    /* renamed from: n */
    public c0 f428679n;

    /* renamed from: o */
    public final x f428680o;

    /* renamed from: p */
    public h0 f428681p;

    /* renamed from: q */
    public c1 f428682q;

    /* renamed from: r */
    public boolean f428683r;

    /* renamed from: s */
    public j2.d f428684s;

    /* renamed from: t */
    public final k1.i f428685t;

    /* JADX WARN: Illegal instructions before constructor call */
    public p(j0 initialFocus, di5.l inspectorInfo, int i16, kotlin.jvm.internal.i iVar) {
        if ((i16 & 2) != 0) {
            boolean z16 = f3.f6243a;
            inspectorInfo = e3.f6234d;
        }
        kotlin.jvm.internal.o.g(initialFocus, "initialFocus");
        kotlin.jvm.internal.o.g(inspectorInfo, "inspectorInfo");
        super(inspectorInfo);
        this.f428673e = new k1.i(new p[16], 0);
        this.f428674f = initialFocus;
        this.f428680o = new y();
        this.f428685t = new k1.i(new j2.d[16], 0);
    }

    @Override // p2.b
    public void N(p2.e scope) {
        k1.i iVar;
        k1.i iVar2;
        int iOrdinal;
        c1 c1Var;
        q2.w wVar;
        r1 r1Var;
        k focusManager;
        kotlin.jvm.internal.o.g(scope, "scope");
        p pVar = (p) scope.a(w.f428689a);
        if (!kotlin.jvm.internal.o.b(pVar, this.f428672d)) {
            if (pVar == null && (((iOrdinal = this.f428674f.ordinal()) == 0 || iOrdinal == 2) && (c1Var = this.f428682q) != null && (wVar = c1Var.f332354h) != null && (r1Var = wVar.f332488m) != null && (focusManager = r1Var.getFocusManager()) != null)) {
                ((m) focusManager).a(true);
            }
            p pVar2 = this.f428672d;
            if (pVar2 != null && (iVar2 = pVar2.f428673e) != null) {
                iVar2.k(this);
            }
            if (pVar != null && (iVar = pVar.f428673e) != null) {
                iVar.b(this);
            }
        }
        this.f428672d = pVar;
        i iVar3 = (i) scope.a(h.f428648a);
        if (!kotlin.jvm.internal.o.b(iVar3, this.f428676h)) {
            i iVar4 = this.f428676h;
            if (iVar4 != null) {
                iVar4.d(this);
            }
            if (iVar3 != null) {
                iVar3.a(this);
            }
        }
        this.f428676h = iVar3;
        h0 h0Var = (h0) scope.a(g0.f428647a);
        if (!kotlin.jvm.internal.o.b(h0Var, this.f428681p)) {
            h0 h0Var2 = this.f428681p;
            if (h0Var2 != null) {
                h0Var2.c(this);
            }
            if (h0Var != null) {
                h0Var.a(this);
            }
        }
        this.f428681p = h0Var;
        this.f428677i = (i2.b) scope.a(n2.c.f308235a);
        this.f428678m = (o2.f) scope.a(o2.h.f315982a);
        this.f428684s = (j2.d) scope.a(j2.f.f276124a);
        this.f428679n = (c0) scope.a(b0.f428635a);
        b0.a(this);
    }

    public final void a(j0 value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.f428674f = value;
        i iVar = this.f428676h;
        if (iVar != null) {
            iVar.c();
        }
    }

    @Override // p2.d
    public p2.f getKey() {
        return w.f428689a;
    }

    @Override // p2.d
    public Object getValue() {
        return this;
    }

    @Override // o2.g1
    public void h(o2.z coordinates) {
        kotlin.jvm.internal.o.g(coordinates, "coordinates");
        boolean z16 = this.f428682q == null;
        this.f428682q = (c1) coordinates;
        if (z16) {
            b0.a(this);
        }
        if (this.f428683r) {
            this.f428683r = false;
            k0.f(this);
        }
    }

    @Override // q2.s1
    public boolean isValid() {
        return this.f428672d != null;
    }

    @Override // v1.t
    public boolean m(di5.l predicate) {
        kotlin.jvm.internal.o.g(predicate, "predicate");
        return v1.r.a(this, predicate);
    }

    @Override // v1.t
    public v1.t p(v1.t other) {
        kotlin.jvm.internal.o.g(other, "other");
        return v1.q.a(this, other);
    }

    @Override // v1.t
    public Object w(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return operation.invoke(this, obj);
    }

    @Override // v1.t
    public Object x(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return operation.invoke(obj, this);
    }
}
