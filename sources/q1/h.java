package q1;

import di5.p;
import di5.q;
import di5.r;
import di5.s;
import di5.t;
import di5.u;
import j1.e4;
import j1.i3;
import j1.j1;
import j1.k3;
import j1.o;
import j1.y0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.m0;

/* loaded from: classes12.dex */
public final class h implements a {

    /* renamed from: d, reason: collision with root package name */
    public final int f332157d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f332158e;

    /* renamed from: f, reason: collision with root package name */
    public Object f332159f;

    /* renamed from: g, reason: collision with root package name */
    public i3 f332160g;

    /* renamed from: h, reason: collision with root package name */
    public List f332161h;

    public h(int i16, boolean z16) {
        this.f332157d = i16;
        this.f332158e = z16;
    }

    @Override // di5.r
    public /* bridge */ /* synthetic */ Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        return d(obj, obj2, (o) obj3, ((Number) obj4).intValue());
    }

    @Override // di5.t
    public /* bridge */ /* synthetic */ Object I(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return f(obj, obj2, obj3, obj4, (o) obj5, ((Number) obj6).intValue());
    }

    @Override // di5.u
    public /* bridge */ /* synthetic */ Object K(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        return g(obj, obj2, obj3, obj4, obj5, (o) obj6, ((Number) obj7).intValue());
    }

    @Override // di5.b
    public /* bridge */ /* synthetic */ Object S(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        return h(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, (o) obj9, ((Number) obj10).intValue());
    }

    public Object a(Object obj, o c16, int i16) {
        kotlin.jvm.internal.o.g(c16, "c");
        y0 y0Var = (y0) c16;
        y0Var.V(this.f332157d);
        i(y0Var);
        int iA = (y0Var.e(this) ? i.a(2, 1) : i.a(1, 1)) | i16;
        Object obj2 = this.f332159f;
        if (obj2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        }
        m0.e(obj2, 3);
        Object objInvoke = ((q) obj2).invoke(obj, y0Var, Integer.valueOf(iA));
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new b(this, obj, i16);
        }
        return objInvoke;
    }

    public Object d(Object obj, Object obj2, o c16, int i16) {
        kotlin.jvm.internal.o.g(c16, "c");
        y0 y0Var = (y0) c16;
        y0Var.V(this.f332157d);
        i(y0Var);
        int iA = (y0Var.e(this) ? i.a(2, 2) : i.a(1, 2)) | i16;
        Object obj3 = this.f332159f;
        if (obj3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Function4<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        }
        m0.e(obj3, 4);
        Object objE = ((r) obj3).E(obj, obj2, y0Var, Integer.valueOf(iA));
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new c(this, obj, obj2, i16);
        }
        return objE;
    }

    public Object e(Object obj, Object obj2, Object obj3, o c16, int i16) {
        kotlin.jvm.internal.o.g(c16, "c");
        y0 y0Var = (y0) c16;
        y0Var.V(this.f332157d);
        i(y0Var);
        int iA = (y0Var.e(this) ? i.a(2, 3) : i.a(1, 3)) | i16;
        Object obj4 = this.f332159f;
        if (obj4 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Function5<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        }
        m0.e(obj4, 5);
        Object objV = ((s) obj4).v(obj, obj2, obj3, y0Var, Integer.valueOf(iA));
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new d(this, obj, obj2, obj3, i16);
        }
        return objV;
    }

    public Object f(Object obj, Object obj2, Object obj3, Object obj4, o c16, int i16) {
        kotlin.jvm.internal.o.g(c16, "c");
        y0 y0Var = (y0) c16;
        y0Var.V(this.f332157d);
        i(y0Var);
        int iA = (y0Var.e(this) ? i.a(2, 4) : i.a(1, 4)) | i16;
        Object obj5 = this.f332159f;
        if (obj5 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Function6<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'p4')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        }
        m0.e(obj5, 6);
        Object objI = ((t) obj5).I(obj, obj2, obj3, obj4, y0Var, Integer.valueOf(iA));
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new e(this, obj, obj2, obj3, obj4, i16);
        }
        return objI;
    }

    public Object g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, o c16, int i16) {
        kotlin.jvm.internal.o.g(c16, "c");
        y0 y0Var = (y0) c16;
        y0Var.V(this.f332157d);
        i(y0Var);
        int iA = i16 | (y0Var.e(this) ? i.a(2, 5) : i.a(1, 5));
        Object obj6 = this.f332159f;
        if (obj6 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Function7<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'p4')] kotlin.Any?, @[ParameterName(name = 'p5')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        }
        m0.e(obj6, 7);
        Object objK = ((u) obj6).K(obj, obj2, obj3, obj4, obj5, y0Var, Integer.valueOf(iA));
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new f(this, obj, obj2, obj3, obj4, obj5, i16);
        }
        return objK;
    }

    public Object h(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, o c16, int i16) {
        kotlin.jvm.internal.o.g(c16, "c");
        y0 y0Var = (y0) c16;
        y0Var.V(this.f332157d);
        i(y0Var);
        int iA = i16 | (y0Var.e(this) ? i.a(2, 8) : i.a(1, 8));
        Object obj9 = this.f332159f;
        if (obj9 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Function10<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'p4')] kotlin.Any?, @[ParameterName(name = 'p5')] kotlin.Any?, @[ParameterName(name = 'p6')] kotlin.Any?, @[ParameterName(name = 'p7')] kotlin.Any?, @[ParameterName(name = 'p8')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        }
        m0.e(obj9, 10);
        Object objS = ((di5.b) obj9).S(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, y0Var, Integer.valueOf(iA));
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new g(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, i16);
        }
        return objS;
    }

    public final void i(o oVar) {
        y0 y0Var;
        k3 k3VarT;
        if (!this.f332158e || (k3VarT = (y0Var = (y0) oVar).t()) == null) {
            return;
        }
        y0Var.getClass();
        k3VarT.f275695b |= 1;
        if (i.d(this.f332160g, k3VarT)) {
            this.f332160g = k3VarT;
            return;
        }
        List list = this.f332161h;
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            this.f332161h = arrayList;
            arrayList.add(k3VarT);
            return;
        }
        ArrayList arrayList2 = (ArrayList) list;
        int size = arrayList2.size();
        for (int i16 = 0; i16 < size; i16++) {
            if (i.d((i3) arrayList2.get(i16), k3VarT)) {
                arrayList2.set(i16, k3VarT);
                return;
            }
        }
        arrayList2.add(k3VarT);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o c16 = (o) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(c16, "c");
        y0 y0Var = (y0) c16;
        y0Var.V(this.f332157d);
        i(y0Var);
        int iA = iIntValue | (y0Var.e(this) ? i.a(2, 0) : i.a(1, 0));
        Object obj3 = this.f332159f;
        if (obj3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        }
        m0.e(obj3, 2);
        Object objInvoke = ((p) obj3).invoke(y0Var, Integer.valueOf(iA));
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            m0.e(this, 2);
            ((k3) e4VarQ).f275697d = this;
        }
        return objInvoke;
    }

    public final void j(Object block) {
        kotlin.jvm.internal.o.g(block, "block");
        if (kotlin.jvm.internal.o.b(this.f332159f, block)) {
            return;
        }
        boolean z16 = this.f332159f == null;
        this.f332159f = block;
        if (z16 || !this.f332158e) {
            return;
        }
        i3 i3Var = this.f332160g;
        if (i3Var != null) {
            k3 k3Var = (k3) i3Var;
            j1 j1Var = k3Var.f275694a;
            if (j1Var != null) {
                j1Var.l(k3Var, null);
            }
            this.f332160g = null;
        }
        List list = this.f332161h;
        if (list != null) {
            ArrayList arrayList = (ArrayList) list;
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                k3 k3Var2 = (k3) ((i3) arrayList.get(i16));
                j1 j1Var2 = k3Var2.f275694a;
                if (j1Var2 != null) {
                    j1Var2.l(k3Var2, null);
                }
            }
            arrayList.clear();
        }
    }

    @Override // di5.s
    public /* bridge */ /* synthetic */ Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return e(obj, obj2, obj3, (o) obj4, ((Number) obj5).intValue());
    }

    @Override // di5.q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return a(obj, (o) obj2, ((Number) obj3).intValue());
    }
}
