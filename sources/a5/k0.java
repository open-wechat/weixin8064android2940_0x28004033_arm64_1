package a5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.flow.z1;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public abstract class k0 {

    /* renamed from: d, reason: collision with root package name */
    public static final Object f1064d = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final zk5.w f1065a;

    /* renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.z f1066b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f1067c;

    public k0(x0 scope) {
        kotlin.jvm.internal.o.g(scope, "scope");
        zk5.w wVarA = zk5.z.a(0, null, null, 6, null);
        this.f1065a = wVarA;
        this.f1066b = new kotlinx.coroutines.a0(null);
        this.f1067c = new AtomicBoolean(false);
        kotlinx.coroutines.flow.l.o(new kotlinx.coroutines.flow.h0(new z1(kotlinx.coroutines.flow.l.f(wVarA), new h0(this, null)), new i0(this, null)), scope);
    }

    public static final void a(k0 k0Var) {
        oh5.f0 f0Var = oh5.f0.f319900a;
        kotlinx.coroutines.z zVar = k0Var.f1066b;
        zk5.w wVar = k0Var.f1065a;
        if (k0Var.f1067c.compareAndSet(false, true)) {
            try {
                i iVar = (i) k0Var;
                ArrayList arrayList = (ArrayList) iVar.f1054i;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    zk5.x0.a(((j) it.next()).f1057a, null, 1, null);
                }
                arrayList.clear();
                g0 g0Var = iVar.f1051f;
                if (g0Var != null) {
                    o2.a(g0Var.f1043a, null, 1, null);
                }
            } finally {
                zk5.x0.a(wVar, null, 1, null);
                ((kotlinx.coroutines.a0) zVar).T(f0Var);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof a5.j0
            if (r0 == 0) goto L13
            r0 = r6
            a5.j0 r0 = (a5.j0) r0
            int r1 = r0.f1060e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1060e = r1
            goto L18
        L13:
            a5.j0 r0 = new a5.j0
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f1059d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f1060e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5f
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L32:
            java.lang.Object r2 = r0.f1062g
            a5.k0 r2 = (a5.k0) r2
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4f
        L3a:
            kotlin.ResultKt.throwOnFailure(r6)
            zk5.w r6 = r5.f1065a
            java.lang.Object r2 = a5.k0.f1064d
            r0.f1062g = r5
            r0.f1060e = r4
            zk5.o r6 = (zk5.o) r6
            java.lang.Object r6 = r6.p(r2, r0)
            if (r6 != r1) goto L4e
            return r1
        L4e:
            r2 = r5
        L4f:
            kotlinx.coroutines.z r6 = r2.f1066b
            r2 = 0
            r0.f1062g = r2
            r0.f1060e = r3
            kotlinx.coroutines.a0 r6 = (kotlinx.coroutines.a0) r6
            java.lang.Object r6 = r6.f(r0)
            if (r6 != r1) goto L5f
            return r1
        L5f:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: a5.k0.b(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
