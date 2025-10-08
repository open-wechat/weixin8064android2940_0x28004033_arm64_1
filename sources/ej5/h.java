package ej5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.List;
import kk5.o0;
import oh5.l;
import ti5.m;
import ti5.n0;
import ti5.r1;
import ti5.v1;
import ti5.x1;
import wi5.i0;
import wi5.j0;
import wi5.j1;

/* loaded from: classes14.dex */
public class h extends j1 implements a {
    public static final ti5.a M = new e();
    public static final ti5.a N = new f();
    public g K;
    public final boolean L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m mVar, v1 v1Var, ui5.k kVar, sj5.g gVar, ti5.c cVar, x1 x1Var, boolean z16) {
        super(mVar, v1Var, kVar, gVar, cVar, x1Var);
        if (mVar == null) {
            v(0);
            throw null;
        }
        if (kVar == null) {
            v(1);
            throw null;
        }
        if (gVar == null) {
            v(2);
            throw null;
        }
        if (cVar == null) {
            v(3);
            throw null;
        }
        if (x1Var == null) {
            v(4);
            throw null;
        }
        this.K = null;
        this.L = z16;
    }

    public static h I0(m mVar, ui5.k kVar, sj5.g gVar, x1 x1Var, boolean z16) {
        if (mVar == null) {
            v(5);
            throw null;
        }
        if (kVar == null) {
            v(6);
            throw null;
        }
        if (gVar == null) {
            v(7);
            throw null;
        }
        if (x1Var != null) {
            return new h(mVar, null, kVar, gVar, ti5.c.DECLARATION, x1Var, z16);
        }
        v(8);
        throw null;
    }

    public static /* synthetic */ void v(int i16) {
        String str = (i16 == 13 || i16 == 18 || i16 == 21) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i16 == 13 || i16 == 18 || i16 == 21) ? 2 : 3];
        switch (i16) {
            case 1:
            case 6:
            case 16:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
                break;
            case 3:
            case 15:
                objArr[0] = "kind";
                break;
            case 4:
            case 8:
            case 17:
                objArr[0] = oa.b.SOURCE;
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 9:
                objArr[0] = "contextReceiverParameters";
                break;
            case 10:
                objArr[0] = "typeParameters";
                break;
            case 11:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            case 14:
                objArr[0] = "newOwner";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i16 == 13) {
            objArr[1] = "initialize";
        } else if (i16 == 18) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i16 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i16) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "createJavaMethod";
                break;
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 21:
                break;
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i16 != 13 && i16 != 18 && i16 != 21) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // ej5.a
    public a C(o0 o0Var, List list, o0 o0Var2, l lVar) {
        if (list == null) {
            v(19);
            throw null;
        }
        if (o0Var2 == null) {
            v(20);
            throw null;
        }
        List listA = k.a(list, V(), this);
        r1 r1VarH = o0Var == null ? null : wj5.h.h(this, o0Var, ui5.i.f373303a);
        i0 i0Var = (i0) M();
        i0Var.f392331g = listA;
        i0Var.i(o0Var2);
        i0Var.f392333i = r1VarH;
        i0Var.f392340p = true;
        i0Var.f392339o = true;
        h hVar = (h) i0Var.build();
        if (lVar != null) {
            hVar.z0((ti5.a) lVar.f319907d, lVar.f319908e);
        }
        if (hVar != null) {
            return hVar;
        }
        v(21);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x005e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[LOOP:0: B:63:0x0014->B:107:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0059  */
    @Override // wi5.j1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public wi5.j1 H0(ti5.r1 r2, ti5.r1 r3, java.util.List r4, java.util.List r5, java.util.List r6, kk5.o0 r7, ti5.t0 r8, ti5.g0 r9, java.util.Map r10) {
        /*
            r1 = this;
            r0 = 0
            if (r4 == 0) goto La1
            if (r5 == 0) goto L9b
            if (r6 == 0) goto L95
            if (r9 == 0) goto L8f
            super.H0(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            java.util.List r2 = qk5.g0.f337796a
            java.util.List r2 = qk5.g0.f337796a
            java.util.Iterator r2 = r2.iterator()
        L14:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L88
            java.lang.Object r3 = r2.next()
            qk5.q r3 = (qk5.q) r3
            r3.getClass()
            r4 = 0
            sj5.g r5 = r3.f337832a
            if (r5 == 0) goto L33
            sj5.g r6 = r1.getName()
            boolean r5 = kotlin.jvm.internal.o.b(r6, r5)
            if (r5 != 0) goto L33
            goto L59
        L33:
            wk5.t r5 = r3.f337833b
            if (r5 == 0) goto L4b
            sj5.g r6 = r1.getName()
            java.lang.String r6 = r6.h()
            java.lang.String r7 = "asString(...)"
            kotlin.jvm.internal.o.f(r6, r7)
            boolean r5 = r5.d(r6)
            if (r5 != 0) goto L4b
            goto L59
        L4b:
            java.util.Collection r5 = r3.f337834c
            if (r5 == 0) goto L5b
            sj5.g r6 = r1.getName()
            boolean r5 = r5.contains(r6)
            if (r5 != 0) goto L5b
        L59:
            r5 = r4
            goto L5c
        L5b:
            r5 = 1
        L5c:
            if (r5 == 0) goto L14
            qk5.i[] r2 = r3.f337836e
            int r5 = r2.length
        L61:
            if (r4 >= r5) goto L74
            r6 = r2[r4]
            java.lang.String r6 = r6.b(r1)
            if (r6 == 0) goto L71
            qk5.k r2 = new qk5.k
            r2.<init>(r6)
            goto L8a
        L71:
            int r4 = r4 + 1
            goto L61
        L74:
            di5.l r2 = r3.f337835d
            java.lang.Object r2 = r2.invoke(r1)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L85
            qk5.k r3 = new qk5.k
            r3.<init>(r2)
            r2 = r3
            goto L8a
        L85:
            qk5.l r2 = qk5.l.f337821b
            goto L8a
        L88:
            qk5.j r2 = qk5.j.f337818b
        L8a:
            boolean r2 = r2.f337823a
            r1.f392361s = r2
            return r1
        L8f:
            r2 = 12
            v(r2)
            throw r0
        L95:
            r2 = 11
            v(r2)
            throw r0
        L9b:
            r2 = 10
            v(r2)
            throw r0
        La1:
            r2 = 9
            v(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ej5.h.H0(ti5.r1, ti5.r1, java.util.List, java.util.List, java.util.List, kk5.o0, ti5.t0, ti5.g0, java.util.Map):wi5.j1");
    }

    public void J0(boolean z16, boolean z17) {
        this.K = z16 ? z17 ? g.STABLE_SYNTHESIZED : g.STABLE_DECLARED : z17 ? g.NON_STABLE_SYNTHESIZED : g.NON_STABLE_DECLARED;
    }

    @Override // wi5.j0, ti5.b
    public boolean h0() {
        return this.K.f221828e;
    }

    @Override // wi5.j1, wi5.j0
    public j0 u0(m mVar, n0 n0Var, ti5.c cVar, sj5.g gVar, ui5.k kVar, x1 x1Var) {
        if (mVar == null) {
            v(14);
            throw null;
        }
        if (cVar == null) {
            v(15);
            throw null;
        }
        if (kVar == null) {
            v(16);
            throw null;
        }
        if (x1Var == null) {
            v(17);
            throw null;
        }
        v1 v1Var = (v1) n0Var;
        if (gVar == null) {
            gVar = getName();
        }
        h hVar = new h(mVar, v1Var, kVar, gVar, cVar, x1Var, this.L);
        g gVar2 = this.K;
        hVar.J0(gVar2.f221827d, gVar2.f221828e);
        return hVar;
    }
}
