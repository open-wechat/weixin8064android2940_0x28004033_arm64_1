package wi5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kk5.q2;
import kk5.t2;
import kk5.v2;
import ti5.x1;

/* loaded from: classes14.dex */
public class f1 extends u1 implements ti5.o1 {
    public ti5.r1 A;
    public ti5.r1 B;
    public List C;
    public g1 D;
    public ti5.q1 E;
    public ti5.i0 F;
    public ti5.i0 G;

    /* renamed from: o */
    public final ti5.t0 f392304o;

    /* renamed from: p */
    public ti5.g0 f392305p;

    /* renamed from: q */
    public Collection f392306q;

    /* renamed from: r */
    public final ti5.o1 f392307r;

    /* renamed from: s */
    public final ti5.c f392308s;

    /* renamed from: t */
    public final boolean f392309t;

    /* renamed from: u */
    public final boolean f392310u;

    /* renamed from: v */
    public final boolean f392311v;

    /* renamed from: w */
    public final boolean f392312w;

    /* renamed from: x */
    public final boolean f392313x;

    /* renamed from: y */
    public final boolean f392314y;

    /* renamed from: z */
    public List f392315z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(ti5.m mVar, ti5.o1 o1Var, ui5.k kVar, ti5.t0 t0Var, ti5.g0 g0Var, boolean z16, sj5.g gVar, ti5.c cVar, x1 x1Var, boolean z17, boolean z18, boolean z19, boolean z26, boolean z27, boolean z28) {
        super(mVar, kVar, gVar, null, z16, x1Var);
        if (mVar == null) {
            v(0);
            throw null;
        }
        if (kVar == null) {
            v(1);
            throw null;
        }
        if (t0Var == null) {
            v(2);
            throw null;
        }
        if (g0Var == null) {
            v(3);
            throw null;
        }
        if (gVar == null) {
            v(4);
            throw null;
        }
        if (cVar == null) {
            v(5);
            throw null;
        }
        if (x1Var == null) {
            v(6);
            throw null;
        }
        this.f392306q = null;
        this.f392315z = Collections.emptyList();
        this.f392304o = t0Var;
        this.f392305p = g0Var;
        this.f392307r = o1Var == null ? this : o1Var;
        this.f392308s = cVar;
        this.f392309t = z17;
        this.f392310u = z18;
        this.f392311v = z19;
        this.f392312w = z26;
        this.f392313x = z27;
        this.f392314y = z28;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void v(int r11) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wi5.f1.v(int):void");
    }

    public static f1 v0(ti5.m mVar, ui5.k kVar, ti5.t0 t0Var, ti5.g0 g0Var, boolean z16, sj5.g gVar, ti5.c cVar, x1 x1Var, boolean z17, boolean z18, boolean z19, boolean z26, boolean z27, boolean z28) {
        if (mVar == null) {
            v(7);
            throw null;
        }
        if (kVar == null) {
            v(8);
            throw null;
        }
        if (t0Var == null) {
            v(9);
            throw null;
        }
        if (g0Var == null) {
            v(10);
            throw null;
        }
        if (gVar == null) {
            v(11);
            throw null;
        }
        if (cVar == null) {
            v(12);
            throw null;
        }
        if (x1Var != null) {
            return new f1(mVar, null, kVar, t0Var, g0Var, z16, gVar, cVar, x1Var, z17, z18, z19, z26, z27, z28);
        }
        v(13);
        throw null;
    }

    public static ti5.n0 x0(v2 v2Var, ti5.n1 n1Var) {
        if (v2Var == null) {
            v(30);
            throw null;
        }
        if (n1Var == null) {
            v(31);
            throw null;
        }
        if (((d1) n1Var).f392284r != null) {
            return ((d1) n1Var).f392284r.d(v2Var);
        }
        return null;
    }

    public void A0(kk5.o0 o0Var, List list, ti5.r1 r1Var, ti5.r1 r1Var2, List list2) {
        if (o0Var == null) {
            v(17);
            throw null;
        }
        if (list == null) {
            v(18);
            throw null;
        }
        if (list2 == null) {
            v(19);
            throw null;
        }
        this.f392429h = o0Var;
        this.C = new ArrayList(list);
        this.B = r1Var2;
        this.A = r1Var;
        this.f392315z = list2;
    }

    @Override // ti5.m
    public Object D(ti5.o oVar, Object obj) {
        return oVar.a(this, obj);
    }

    public boolean E() {
        return this.f392310u;
    }

    @Override // ti5.o1
    public ti5.i0 I() {
        return this.F;
    }

    @Override // ti5.d
    public void K(Collection collection) {
        if (collection != null) {
            this.f392306q = collection;
        } else {
            v(40);
            throw null;
        }
    }

    @Override // ti5.n2
    public boolean S() {
        return this.f392314y;
    }

    @Override // wi5.t1, ti5.b
    public ti5.r1 Y() {
        return this.A;
    }

    @Override // wi5.t1, ti5.b
    public ti5.r1 a0() {
        return this.B;
    }

    @Override // ti5.o1
    public ti5.q1 b() {
        return this.E;
    }

    @Override // ti5.o1
    public ti5.p1 c() {
        return this.D;
    }

    @Override // ti5.r0
    public boolean d0() {
        return this.f392312w;
    }

    @Override // ti5.r0
    public ti5.t0 f() {
        ti5.t0 t0Var = this.f392304o;
        if (t0Var != null) {
            return t0Var;
        }
        v(24);
        throw null;
    }

    @Override // wi5.t1, ti5.b
    public kk5.o0 getReturnType() {
        kk5.o0 type = getType();
        if (type != null) {
            return type;
        }
        v(23);
        throw null;
    }

    @Override // wi5.t1, ti5.b
    public List getTypeParameters() {
        List list = this.C;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // ti5.q, ti5.r0
    public ti5.g0 getVisibility() {
        ti5.g0 g0Var = this.f392305p;
        if (g0Var != null) {
            return g0Var;
        }
        v(25);
        throw null;
    }

    @Override // ti5.b
    public Collection i() {
        Collection collectionEmptyList = this.f392306q;
        if (collectionEmptyList == null) {
            collectionEmptyList = Collections.emptyList();
        }
        if (collectionEmptyList != null) {
            return collectionEmptyList;
        }
        v(41);
        throw null;
    }

    public boolean isExternal() {
        return this.f392313x;
    }

    @Override // ti5.d
    public ti5.c j() {
        ti5.c cVar = this.f392308s;
        if (cVar != null) {
            return cVar;
        }
        v(39);
        throw null;
    }

    @Override // ti5.r0
    public boolean k0() {
        return this.f392311v;
    }

    @Override // ti5.o1
    public List n() {
        ArrayList arrayList = new ArrayList(2);
        g1 g1Var = this.D;
        if (g1Var != null) {
            arrayList.add(g1Var);
        }
        ti5.q1 q1Var = this.E;
        if (q1Var != null) {
            arrayList.add(q1Var);
        }
        return arrayList;
    }

    @Override // ti5.b
    public List p0() {
        List list = this.f392315z;
        if (list != null) {
            return list;
        }
        v(22);
        throw null;
    }

    @Override // ti5.m2
    public boolean q0() {
        return this.f392309t;
    }

    @Override // ti5.d
    /* renamed from: u0 */
    public ti5.o1 l0(ti5.m mVar, ti5.t0 t0Var, ti5.g0 g0Var, ti5.c cVar, boolean z16) throws t2 {
        e1 e1Var = new e1(this);
        if (mVar == null) {
            e1.a(0);
            throw null;
        }
        e1Var.f392293a = mVar;
        e1Var.f392296d = null;
        if (t0Var == null) {
            e1.a(6);
            throw null;
        }
        e1Var.f392294b = t0Var;
        if (g0Var == null) {
            e1.a(8);
            throw null;
        }
        e1Var.f392295c = g0Var;
        if (cVar == null) {
            e1.a(10);
            throw null;
        }
        e1Var.f392297e = cVar;
        e1Var.f392299g = z16;
        ti5.o1 o1VarB = e1Var.b();
        if (o1VarB != null) {
            return o1VarB;
        }
        v(42);
        throw null;
    }

    public Object w(ti5.a aVar) {
        return null;
    }

    public f1 w0(ti5.m mVar, ti5.t0 t0Var, ti5.g0 g0Var, ti5.o1 o1Var, ti5.c cVar, sj5.g gVar, x1 x1Var) {
        if (mVar == null) {
            v(32);
            throw null;
        }
        if (t0Var == null) {
            v(33);
            throw null;
        }
        if (g0Var == null) {
            v(34);
            throw null;
        }
        if (cVar == null) {
            v(35);
            throw null;
        }
        if (gVar == null) {
            v(36);
            throw null;
        }
        if (x1Var != null) {
            return new f1(mVar, o1Var, getAnnotations(), t0Var, g0Var, this.f392435i, gVar, cVar, x1Var, this.f392309t, E(), this.f392311v, this.f392312w, isExternal(), this.f392314y);
        }
        v(37);
        throw null;
    }

    @Override // ti5.o1
    public ti5.i0 y() {
        return this.G;
    }

    public void y0(g1 g1Var, ti5.q1 q1Var, ti5.i0 i0Var, ti5.i0 i0Var2) {
        this.D = g1Var;
        this.E = q1Var;
        this.F = i0Var;
        this.G = i0Var2;
    }

    public void z0(kk5.o0 o0Var) {
        if (o0Var != null) {
            return;
        }
        v(14);
        throw null;
    }

    @Override // ti5.a2
    public ti5.o1 d(v2 v2Var) {
        if (v2Var == null) {
            v(27);
            throw null;
        }
        if (v2Var.h()) {
            return this;
        }
        e1 e1Var = new e1(this);
        q2 q2VarG = v2Var.g();
        if (q2VarG == null) {
            e1.a(15);
            throw null;
        }
        e1Var.f392298f = q2VarG;
        e1Var.f392296d = a();
        return e1Var.b();
    }

    @Override // wi5.w
    public ti5.o1 a() {
        ti5.o1 o1Var = this.f392307r;
        ti5.o1 o1VarA = o1Var == this ? this : o1Var.a();
        if (o1VarA != null) {
            return o1VarA;
        }
        v(38);
        throw null;
    }
}
