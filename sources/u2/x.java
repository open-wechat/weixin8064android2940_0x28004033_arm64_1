package u2;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import q2.c1;

/* loaded from: classes12.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final m f369097a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f369098b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f369099c;

    /* renamed from: d, reason: collision with root package name */
    public x f369100d;

    /* renamed from: e, reason: collision with root package name */
    public final k f369101e;

    /* renamed from: f, reason: collision with root package name */
    public final int f369102f;

    /* renamed from: g, reason: collision with root package name */
    public final q2.w f369103g;

    public x(m outerSemanticsEntity, boolean z16) {
        kotlin.jvm.internal.o.g(outerSemanticsEntity, "outerSemanticsEntity");
        this.f369097a = outerSemanticsEntity;
        this.f369098b = z16;
        this.f369101e = outerSemanticsEntity.c();
        this.f369102f = ((p) ((n) outerSemanticsEntity.f332454e)).f369088d;
        this.f369103g = outerSemanticsEntity.f332453d.f332354h;
    }

    public static List b(x xVar, List list, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            list = new ArrayList();
        }
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        xVar.getClass();
        List listK = xVar.k(z16, false);
        int size = listK.size();
        for (int i17 = 0; i17 < size; i17++) {
            x xVar2 = (x) listK.get(i17);
            if (xVar2.i()) {
                list.add(xVar2);
            } else if (!xVar2.f369101e.f369070f) {
                b(xVar2, list, false, 2, null);
            }
        }
        return list;
    }

    public final x a(h hVar, di5.l lVar) {
        x xVar = new x(new m(new q2.w(true).I, new p(this.f369102f + (hVar != null ? 1000000000 : 2000000000), false, false, lVar)), false);
        xVar.f369099c = true;
        xVar.f369100d = this;
        return xVar;
    }

    public final c1 c() {
        boolean z16 = this.f369101e.f369069e;
        m mVar = this.f369097a;
        if (!z16) {
            return mVar.f332453d;
        }
        m mVarC = y.c(this.f369103g);
        if (mVarC != null) {
            mVar = mVarC;
        }
        return mVar.f332453d;
    }

    public final z1.g d() {
        return !this.f369103g.x() ? z1.g.f441012e : o2.a0.b(c());
    }

    public final List e(boolean z16, boolean z17, boolean z18) {
        return (z17 || !this.f369101e.f369070f) ? i() ? b(this, null, z16, 1, null) : k(z16, z18) : ph5.p0.f327427d;
    }

    public final k f() {
        boolean zI = i();
        k kVar = this.f369101e;
        if (!zI) {
            return kVar;
        }
        kVar.getClass();
        k kVar2 = new k();
        kVar2.f369069e = kVar.f369069e;
        kVar2.f369070f = kVar.f369070f;
        kVar2.f369068d.putAll(kVar.f369068d);
        j(kVar2);
        return kVar2;
    }

    public final x g() {
        x xVar = this.f369100d;
        if (xVar != null) {
            return xVar;
        }
        q2.w wVar = this.f369103g;
        boolean z16 = this.f369098b;
        q2.w wVarA = z16 ? y.a(wVar, v.f369095d) : null;
        if (wVarA == null) {
            wVarA = y.a(wVar, w.f369096d);
        }
        m mVarD = wVarA != null ? y.d(wVarA) : null;
        if (mVarD == null) {
            return null;
        }
        return new x(mVarD, z16);
    }

    public final List h() {
        return e(false, false, true);
    }

    public final boolean i() {
        return this.f369098b && this.f369101e.f369069e;
    }

    public final void j(k kVar) {
        if (this.f369101e.f369070f) {
            return;
        }
        List listK = k(false, false);
        int size = listK.size();
        for (int i16 = 0; i16 < size; i16++) {
            x xVar = (x) listK.get(i16);
            if (!xVar.i()) {
                kVar.getClass();
                k child = xVar.f369101e;
                kotlin.jvm.internal.o.g(child, "child");
                for (Map.Entry entry : ((LinkedHashMap) child.f369068d).entrySet()) {
                    n0 n0Var = (n0) entry.getKey();
                    Object value = entry.getValue();
                    Map map = kVar.f369068d;
                    Object objInvoke = n0Var.f369086b.invoke(((LinkedHashMap) map).get(n0Var), value);
                    if (objInvoke != null) {
                        map.put(n0Var, objInvoke);
                    }
                }
                xVar.j(kVar);
            }
        }
    }

    public final List k(boolean z16, boolean z17) {
        ArrayList arrayList;
        if (this.f369099c) {
            return ph5.p0.f327427d;
        }
        ArrayList arrayList2 = new ArrayList();
        q2.w wVar = this.f369103g;
        if (z16) {
            arrayList = new ArrayList();
            p0.b(wVar, arrayList);
        } else {
            arrayList = new ArrayList();
            y.b(wVar, arrayList);
        }
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            arrayList2.add(new x((m) arrayList.get(i16), this.f369098b));
        }
        if (z17) {
            n0 n0Var = h0.f369036p;
            k kVar = this.f369101e;
            h hVar = (h) l.a(kVar, n0Var);
            if (hVar != null && kVar.f369069e && (!arrayList2.isEmpty())) {
                arrayList2.add(a(hVar, new t(hVar)));
            }
            n0 n0Var2 = h0.f369021a;
            if (kVar.d(n0Var2) && (!arrayList2.isEmpty()) && kVar.f369069e) {
                List list = (List) l.a(kVar, n0Var2);
                String str = list != null ? (String) ph5.n0.X(list) : null;
                if (str != null) {
                    arrayList2.add(0, a(null, new u(str)));
                }
            }
        }
        return arrayList2;
    }
}
