package kotlinx.coroutines;

import com.tencent.wcdb.core.Database;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public abstract class j1 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(kotlin.coroutines.Continuation r4) {
        /*
            boolean r0 = r4 instanceof kotlinx.coroutines.i1
            if (r0 == 0) goto L13
            r0 = r4
            kotlinx.coroutines.i1 r0 = (kotlinx.coroutines.i1) r0
            int r1 = r0.f293126e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f293126e = r1
            goto L18
        L13:
            kotlinx.coroutines.i1 r0 = new kotlinx.coroutines.i1
            r0.<init>(r4)
        L18:
            java.lang.Object r4 = r0.f293125d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f293126e
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L2b:
            kotlin.ResultKt.throwOnFailure(r4)
            goto L47
        L2f:
            kotlin.ResultKt.throwOnFailure(r4)
            r0.f293126e = r3
            kotlinx.coroutines.r r4 = new kotlinx.coroutines.r
            kotlin.coroutines.Continuation r0 = uh5.f.b(r0)
            r4.<init>(r0, r3)
            r4.j()
            java.lang.Object r4 = r4.i()
            if (r4 != r1) goto L47
            return r1
        L47:
            oh5.d r4 = new oh5.d
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.j1.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object b(long j16, Continuation continuation) {
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (j16 <= 0) {
            return f0Var;
        }
        r rVar = new r(uh5.f.b(continuation), 1);
        rVar.j();
        if (j16 < Database.DictDefaultMatchValue) {
            d(rVar.f293222e).n(j16, rVar);
        }
        Object objI = rVar.i();
        return objI == uh5.a.f373049d ? objI : f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(long r5, kotlin.coroutines.Continuation r7) {
        /*
            int r0 = xk5.a.f424571f
            r0 = 0
            long r2 = r5 ^ r0
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 < 0) goto L1f
            int r2 = (int) r2
            r3 = 1
            r2 = r2 & r3
            if (r2 != 0) goto L10
            goto L1f
        L10:
            int r2 = (int) r5
            r2 = r2 & r3
            int r4 = (int) r0
            r4 = r4 & r3
            int r2 = r2 - r4
            int r4 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r4 >= 0) goto L1a
            goto L1b
        L1a:
            r3 = 0
        L1b:
            if (r3 == 0) goto L23
            int r2 = -r2
            goto L23
        L1f:
            int r2 = kotlin.jvm.internal.o.j(r5, r0)
        L23:
            if (r2 <= 0) goto L30
            long r0 = xk5.a.b(r5)
            r5 = 1
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 >= 0) goto L30
            r0 = r5
        L30:
            java.lang.Object r5 = b(r0, r7)
            uh5.a r6 = uh5.a.f373049d
            if (r5 != r6) goto L39
            return r5
        L39:
            oh5.f0 r5 = oh5.f0.f319900a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.j1.c(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final h1 d(th5.l lVar) {
        int i16 = th5.f.Y0;
        th5.i iVar = lVar.get(th5.e.f364636d);
        h1 h1Var = iVar instanceof h1 ? (h1) iVar : null;
        return h1Var == null ? d1.f292821a : h1Var;
    }
}
