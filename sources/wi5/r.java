package wi5;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kk5.v2;
import ti5.x1;

/* loaded from: classes14.dex */
public class r extends j0 implements ti5.f {
    public final boolean K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(ti5.g gVar, ti5.l lVar, ui5.k kVar, boolean z16, ti5.c cVar, x1 x1Var) {
        super(gVar, lVar, kVar, sj5.i.f356885e, cVar, x1Var);
        if (gVar == null) {
            v(0);
            throw null;
        }
        if (kVar == null) {
            v(1);
            throw null;
        }
        if (cVar == null) {
            v(2);
            throw null;
        }
        if (x1Var == null) {
            v(3);
            throw null;
        }
        this.K = z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void v(int r8) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wi5.r.v(int):void");
    }

    @Override // wi5.j0, ti5.m
    public Object D(ti5.o oVar, Object obj) {
        return oVar.c(this, obj);
    }

    @Override // wi5.j0
    /* renamed from: D0 */
    public r u0(ti5.m mVar, ti5.n0 n0Var, ti5.c cVar, sj5.g gVar, ui5.k kVar, x1 x1Var) {
        if (mVar == null) {
            v(23);
            throw null;
        }
        if (cVar == null) {
            v(24);
            throw null;
        }
        if (kVar == null) {
            v(25);
            throw null;
        }
        if (x1Var == null) {
            v(26);
            throw null;
        }
        ti5.c cVar2 = ti5.c.DECLARATION;
        if (cVar == cVar2 || cVar == ti5.c.SYNTHESIZED) {
            return new r((ti5.g) mVar, this, kVar, this.K, cVar2, x1Var);
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + mVar + "\nkind: " + cVar);
    }

    @Override // wi5.w, ti5.m
    /* renamed from: E0, reason: merged with bridge method [inline-methods] */
    public ti5.g e() {
        ti5.g gVar = (ti5.g) super.e();
        if (gVar != null) {
            return gVar;
        }
        v(17);
        throw null;
    }

    @Override // ti5.l
    public ti5.g F() {
        ti5.g gVarE = e();
        if (gVarE != null) {
            return gVarE;
        }
        v(18);
        throw null;
    }

    @Override // wi5.w
    /* renamed from: F0, reason: merged with bridge method [inline-methods] */
    public ti5.f a() {
        ti5.f fVar = (ti5.f) super.a();
        if (fVar != null) {
            return fVar;
        }
        v(19);
        throw null;
    }

    public r G0(List list, ti5.g0 g0Var) {
        if (list == null) {
            v(13);
            throw null;
        }
        if (g0Var != null) {
            H0(list, g0Var, e().l());
            return this;
        }
        v(14);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public wi5.r H0(java.util.List r11, ti5.g0 r12, java.util.List r13) {
        /*
            r10 = this;
            r0 = 0
            if (r11 == 0) goto L62
            if (r12 == 0) goto L5c
            if (r13 == 0) goto L56
            r2 = 0
            ti5.g r1 = r10.e()
            boolean r3 = r1.q()
            if (r3 == 0) goto L22
            ti5.m r1 = r1.e()
            boolean r3 = r1 instanceof ti5.g
            if (r3 == 0) goto L22
            ti5.g r1 = (ti5.g) r1
            ti5.r1 r1 = r1.O()
            r3 = r1
            goto L23
        L22:
            r3 = r0
        L23:
            ti5.g r1 = r10.e()
            java.util.List r4 = r1.e0()
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L3e
            java.util.List r1 = r1.e0()
            if (r1 == 0) goto L38
            goto L44
        L38:
            r11 = 15
            v(r11)
            throw r0
        L3e:
            java.util.List r1 = java.util.Collections.emptyList()
            if (r1 == 0) goto L50
        L44:
            r4 = r1
            r7 = 0
            ti5.t0 r8 = ti5.t0.f364909e
            r1 = r10
            r5 = r13
            r6 = r11
            r9 = r12
            r1.x0(r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
        L50:
            r11 = 16
            v(r11)
            throw r0
        L56:
            r11 = 12
            v(r11)
            throw r0
        L5c:
            r11 = 11
            v(r11)
            throw r0
        L62:
            r11 = 10
            v(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: wi5.r.H0(java.util.List, ti5.g0, java.util.List):wi5.r");
    }

    @Override // wi5.j0, ti5.a2
    /* renamed from: I0, reason: merged with bridge method [inline-methods] */
    public ti5.f d(v2 v2Var) {
        if (v2Var != null) {
            return (ti5.f) super.d(v2Var);
        }
        v(20);
        throw null;
    }

    @Override // wi5.j0, ti5.d
    public void K(Collection collection) {
        if (collection != null) {
            return;
        }
        v(22);
        throw null;
    }

    @Override // wi5.j0, ti5.d, ti5.b
    public Collection i() {
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet != null) {
            return setEmptySet;
        }
        v(21);
        throw null;
    }

    @Override // ti5.l
    public boolean isPrimary() {
        return this.K;
    }

    @Override // ti5.d
    public ti5.d l0(ti5.m mVar, ti5.t0 t0Var, ti5.g0 g0Var, ti5.c cVar, boolean z16) {
        ti5.f fVar = (ti5.f) s0(mVar, t0Var, g0Var, cVar, z16);
        if (fVar != null) {
            return fVar;
        }
        v(27);
        throw null;
    }
}
