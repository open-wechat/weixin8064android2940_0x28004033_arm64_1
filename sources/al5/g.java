package al5;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import kotlinx.coroutines.z0;

/* loaded from: classes12.dex */
public abstract class g implements h0 {

    /* renamed from: d */
    public final th5.l f4200d;

    /* renamed from: e */
    public final int f4201e;

    /* renamed from: f */
    public final zk5.u f4202f;

    public g(th5.l lVar, int i16, zk5.u uVar) {
        this.f4200d = lVar;
        this.f4201e = i16;
        this.f4202f = uVar;
    }

    @Override // kotlinx.coroutines.flow.j
    public Object a(kotlinx.coroutines.flow.k kVar, Continuation continuation) {
        Object objF = y0.f(new e(kVar, this, null), continuation);
        return objF == uh5.a.f373049d ? objF : oh5.f0.f319900a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0015  */
    @Override // al5.h0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public kotlinx.coroutines.flow.j b(th5.l r5, int r6, zk5.u r7) {
        /*
            r4 = this;
            th5.l r0 = r4.f4200d
            th5.l r5 = r5.plus(r0)
            zk5.u r1 = zk5.u.SUSPEND
            zk5.u r2 = r4.f4202f
            int r3 = r4.f4201e
            if (r7 == r1) goto Lf
            goto L26
        Lf:
            r7 = -3
            if (r3 != r7) goto L13
            goto L25
        L13:
            if (r6 != r7) goto L17
        L15:
            r6 = r3
            goto L25
        L17:
            r7 = -2
            if (r3 != r7) goto L1b
            goto L25
        L1b:
            if (r6 != r7) goto L1e
            goto L15
        L1e:
            int r6 = r6 + r3
            if (r6 < 0) goto L22
            goto L25
        L22:
            r6 = 2147483647(0x7fffffff, float:NaN)
        L25:
            r7 = r2
        L26:
            boolean r0 = kotlin.jvm.internal.o.b(r5, r0)
            if (r0 == 0) goto L31
            if (r6 != r3) goto L31
            if (r7 != r2) goto L31
            return r4
        L31:
            al5.g r5 = r4.g(r5, r6, r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: al5.g.b(th5.l, int, zk5.u):kotlinx.coroutines.flow.j");
    }

    public String c() {
        return null;
    }

    public abstract Object f(zk5.r0 r0Var, Continuation continuation);

    public abstract g g(th5.l lVar, int i16, zk5.u uVar);

    public kotlinx.coroutines.flow.j h() {
        return null;
    }

    public zk5.t0 i(x0 x0Var) {
        int i16 = this.f4201e;
        if (i16 == -3) {
            i16 = -2;
        }
        z0 z0Var = z0.ATOMIC;
        di5.p fVar = new f(this, null);
        zk5.q0 q0Var = new zk5.q0(kotlinx.coroutines.l0.b(x0Var, this.f4200d), zk5.z.a(i16, this.f4202f, null, 4, null));
        q0Var.j0(z0Var, q0Var, fVar);
        return q0Var;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strC = c();
        if (strC != null) {
            arrayList.add(strC);
        }
        th5.m mVar = th5.m.f364638d;
        th5.l lVar = this.f4200d;
        if (lVar != mVar) {
            arrayList.add("context=" + lVar);
        }
        int i16 = this.f4201e;
        if (i16 != -3) {
            arrayList.add("capacity=" + i16);
        }
        zk5.u uVar = zk5.u.SUSPEND;
        zk5.u uVar2 = this.f4202f;
        if (uVar2 != uVar) {
            arrayList.add("onBufferOverflow=" + uVar2);
        }
        return getClass().getSimpleName() + '[' + ph5.n0.e0(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
