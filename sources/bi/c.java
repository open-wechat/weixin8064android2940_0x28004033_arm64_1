package bi;

import ai.b1;
import ai.u0;
import ai.v0;
import ai.z0;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;
import ub.g;
import ub.j;
import ub.q;

/* loaded from: classes11.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final u0 f16178a;

    /* renamed from: b, reason: collision with root package name */
    public final Queue f16179b = new LinkedList();

    /* renamed from: c, reason: collision with root package name */
    public final Queue f16180c = new LinkedList();

    /* renamed from: d, reason: collision with root package name */
    public final Set f16181d = new HashSet();

    /* renamed from: e, reason: collision with root package name */
    public final Set f16182e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public final Set f16183f = new HashSet();

    /* renamed from: g, reason: collision with root package name */
    public boolean f16184g;

    public c(u0 u0Var) {
        this.f16178a = u0Var;
    }

    public final void a(v0 v0Var, z0 z0Var, j jVar, String str, b1 b1Var) {
        boolean zContains;
        if (jVar == null) {
            return;
        }
        Set set = g.f371712a;
        boolean z16 = false;
        if (jVar instanceof ub.a) {
            ub.a aVar = (ub.a) jVar;
            zContains = aVar.f371695h != q.OBJECT ? true : ((HashSet) g.f371712a).contains(aVar.i().f371702h);
        } else {
            zContains = false;
        }
        if (zContains) {
            return;
        }
        if (!(jVar instanceof ub.c) ? false : ((HashSet) g.f371712a).contains(((ub.c) jVar).i().f371702h)) {
            return;
        }
        HashSet hashSet = (HashSet) this.f16181d;
        if (hashSet.contains(jVar)) {
            return;
        }
        boolean z17 = v0Var == null;
        Set set2 = this.f16182e;
        if (z17 || !((HashSet) set2).contains(jVar)) {
            if (this.f16184g) {
                if (jVar.i() != null && jVar.i().f371702h.equals(String.class.getName())) {
                    z16 = true;
                }
                if (z16) {
                    return;
                }
            }
            if (((HashSet) this.f16183f).contains(jVar)) {
                return;
            }
            z0 z0Var2 = new z0(v0Var, jVar, z0Var, str, b1Var);
            if (z17) {
                hashSet.add(jVar);
                ((LinkedList) this.f16179b).add(z0Var2);
            } else {
                ((HashSet) set2).add(jVar);
                ((LinkedList) this.f16180c).add(z0Var2);
            }
        }
    }
}
