package m82;

import com.tencent.mm.modelbase.n1;
import di5.r;
import kotlin.coroutines.Continuation;
import rg0.j1;
import th5.l;

/* loaded from: classes.dex */
public abstract class g {
    /* JADX WARN: Removed duplicated region for block: B:38:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(com.tencent.mm.modelbase.i r12, th5.l r13, kotlin.coroutines.Continuation r14) {
        /*
            boolean r0 = r14 instanceof m82.d
            if (r0 == 0) goto L13
            r0 = r14
            m82.d r0 = (m82.d) r0
            int r1 = r0.f303338g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f303338g = r1
            goto L18
        L13:
            m82.d r0 = new m82.d
            r0.<init>(r14)
        L18:
            r5 = r0
            java.lang.Object r14 = r5.f303337f
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f303338g
            java.lang.String r8 = "cgi: "
            java.lang.String r9 = "FinderCgiCommon"
            r10 = 1
            r11 = 0
            if (r1 == 0) goto L3e
            if (r1 != r10) goto L36
            java.lang.Object r12 = r5.f303336e
            r13 = r12
            th5.l r13 = (th5.l) r13
            java.lang.Object r12 = r5.f303335d
            com.tencent.mm.modelbase.i r12 = (com.tencent.mm.modelbase.i) r12
            kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.util.concurrent.CancellationException -> L5a ch0.j -> L7d
            goto L54
        L36:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L3e:
            kotlin.ResultKt.throwOnFailure(r14)
            r2 = 0
            r4 = 0
            r6 = 3
            r7 = 0
            r5.f303335d = r12     // Catch: java.util.concurrent.CancellationException -> L5a ch0.j -> L7d
            r5.f303336e = r13     // Catch: java.util.concurrent.CancellationException -> L5a ch0.j -> L7d
            r5.f303338g = r10     // Catch: java.util.concurrent.CancellationException -> L5a ch0.j -> L7d
            r1 = r12
            java.lang.Object r14 = ch0.h.a(r1, r2, r4, r5, r6, r7)     // Catch: java.util.concurrent.CancellationException -> L5a ch0.j -> L7d
            if (r14 != r0) goto L54
            return r0
        L54:
            m82.i r0 = new m82.i     // Catch: java.util.concurrent.CancellationException -> L5a ch0.j -> L7d
            r0.<init>(r14, r13)     // Catch: java.util.concurrent.CancellationException -> L5a ch0.j -> L7d
            goto La0
        L5a:
            r14 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r8)
            r0.append(r12)
            java.lang.String r12 = " catch CancellationException: "
            r0.append(r12)
            r0.append(r14)
            java.lang.String r12 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r9, r12, r11)
            m82.b r0 = new m82.b
            m82.a r12 = new m82.a
            r12.<init>(r11, r14, r10, r11)
            r0.<init>(r12, r13)
            goto La0
        L7d:
            r14 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r8)
            r0.append(r12)
            java.lang.String r12 = " catch CgiException: "
            r0.append(r12)
            r0.append(r14)
            java.lang.String r12 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r9, r12, r11)
            m82.b r0 = new m82.b
            m82.a r12 = new m82.a
            r1 = 2
            r12.<init>(r14, r11, r1, r11)
            r0.<init>(r12, r13)
        La0:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: m82.g.a(com.tencent.mm.modelbase.i, th5.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object b(n1 n1Var, r rVar, Continuation continuation) {
        kotlinx.coroutines.r rVar2 = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar2.j();
        f fVar = new f(n1Var, rVar2, rVar);
        j1.d().a(n1Var.getType(), fVar);
        rVar2.l(new e(n1Var, fVar));
        j1.d().g(n1Var);
        Object objI = rVar2.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public static /* synthetic */ Object c(com.tencent.mm.modelbase.i iVar, l lVar, Continuation continuation, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            lVar = null;
        }
        return a(iVar, lVar, continuation);
    }

    public static final boolean d(com.tencent.mm.modelbase.f fVar) {
        return (fVar != null && fVar.f66520a == 0) && fVar.f66521b == 0;
    }
}
