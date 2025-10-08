package wi5;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes14.dex */
public class d0 extends dk5.t {

    /* renamed from: b, reason: collision with root package name */
    public final jk5.v f392273b;

    /* renamed from: c, reason: collision with root package name */
    public final jk5.v f392274c;

    /* renamed from: d, reason: collision with root package name */
    public final jk5.x f392275d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f392276e;

    public d0(e0 e0Var, jk5.c0 c0Var) {
        if (c0Var == null) {
            h(0);
            throw null;
        }
        this.f392276e = e0Var;
        jk5.u uVar = (jk5.u) c0Var;
        this.f392273b = uVar.c(new z(this, e0Var));
        this.f392274c = uVar.c(new a0(this, e0Var));
        this.f392275d = uVar.b(new b0(this, e0Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void h(int r13) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wi5.d0.h(int):void");
    }

    @Override // dk5.t, dk5.s
    public Set b() {
        Set set = (Set) this.f392276e.f392291p.invoke();
        if (set != null) {
            return set;
        }
        h(17);
        throw null;
    }

    @Override // dk5.t, dk5.s
    public Set c() {
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet != null) {
            return setEmptySet;
        }
        h(18);
        throw null;
    }

    @Override // dk5.t, dk5.s
    public Collection d(sj5.g gVar, bj5.a aVar) {
        if (gVar == null) {
            h(5);
            throw null;
        }
        if (aVar == null) {
            h(6);
            throw null;
        }
        Collection collection = (Collection) ((jk5.r) this.f392273b).invoke(gVar);
        if (collection != null) {
            return collection;
        }
        h(7);
        throw null;
    }

    @Override // dk5.t, dk5.s
    public Collection e(sj5.g gVar, bj5.a aVar) {
        if (gVar == null) {
            h(1);
            throw null;
        }
        if (aVar == null) {
            h(2);
            throw null;
        }
        Collection collection = (Collection) ((jk5.r) this.f392274c).invoke(gVar);
        if (collection != null) {
            return collection;
        }
        h(3);
        throw null;
    }

    @Override // dk5.t, dk5.w
    public Collection f(dk5.i iVar, di5.l lVar) {
        if (iVar == null) {
            h(13);
            throw null;
        }
        if (lVar == null) {
            h(14);
            throw null;
        }
        Collection collection = (Collection) ((jk5.o) this.f392275d).invoke();
        if (collection != null) {
            return collection;
        }
        h(15);
        throw null;
    }

    @Override // dk5.t, dk5.s
    public Set g() {
        Set set = (Set) this.f392276e.f392291p.invoke();
        if (set != null) {
            return set;
        }
        h(19);
        throw null;
    }

    public final dk5.s i() {
        dk5.s sVarU = ((kk5.o0) ((kk5.l) this.f392276e.g()).a().iterator().next()).U();
        if (sVarU != null) {
            return sVarU;
        }
        h(9);
        throw null;
    }

    public final Collection j(sj5.g gVar, Collection collection) {
        if (gVar == null) {
            h(10);
            throw null;
        }
        if (collection == null) {
            h(11);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        wj5.x.f392541d.h(gVar, collection, Collections.emptySet(), this.f392276e, new c0(this, linkedHashSet));
        return linkedHashSet;
    }
}
