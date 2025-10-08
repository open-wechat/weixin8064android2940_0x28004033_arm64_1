package j1;

import java.util.Arrays;

/* loaded from: classes12.dex */
public abstract class c2 {

    /* renamed from: a */
    public static final a2 f275571a = new a2();

    /* JADX WARN: Removed duplicated region for block: B:15:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(java.lang.Object r0, di5.l r1, j1.o r2, int r3) {
        /*
            java.lang.String r3 = "effect"
            kotlin.jvm.internal.o.g(r1, r3)
            j1.y0 r2 = (j1.y0) r2
            r3 = -1371986847(0xffffffffae392461, float:-4.209644E-11)
            r2.U(r3)
            r3 = 1157296644(0x44faf204, float:2007.563)
            r2.U(r3)
            boolean r0 = r2.e(r0)
            java.lang.Object r3 = r2.y()
            if (r0 != 0) goto L23
            int r0 = j1.o.f275753a
            java.lang.Object r0 = j1.n.f275719a
            if (r3 != r0) goto L2b
        L23:
            j1.y1 r0 = new j1.y1
            r0.<init>(r1)
            r2.g0(r0)
        L2b:
            r0 = 0
            r2.o(r0)
            r2.o(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.c2.a(java.lang.Object, di5.l, j1.o, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(java.lang.Object r0, java.lang.Object r1, di5.l r2, j1.o r3, int r4) {
        /*
            java.lang.String r4 = "effect"
            kotlin.jvm.internal.o.g(r2, r4)
            j1.y0 r3 = (j1.y0) r3
            r4 = 1429097729(0x552e4d01, float:1.197786E13)
            r3.U(r4)
            r4 = 511388516(0x1e7b2b64, float:1.3296802E-20)
            r3.U(r4)
            boolean r0 = r3.e(r0)
            boolean r1 = r3.e(r1)
            r0 = r0 | r1
            java.lang.Object r1 = r3.y()
            if (r0 != 0) goto L28
            int r0 = j1.o.f275753a
            java.lang.Object r0 = j1.n.f275719a
            if (r1 != r0) goto L30
        L28:
            j1.y1 r0 = new j1.y1
            r0.<init>(r2)
            r3.g0(r0)
        L30:
            r0 = 0
            r3.o(r0)
            r3.o(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.c2.b(java.lang.Object, java.lang.Object, di5.l, j1.o, int):void");
    }

    public static final void c(Object obj, di5.p block, o oVar, int i16) {
        kotlin.jvm.internal.o.g(block, "block");
        y0 y0Var = (y0) oVar;
        y0Var.U(1179185413);
        th5.l lVarF = y0Var.f275859c.f();
        y0Var.U(1157296644);
        boolean zE = y0Var.e(obj);
        Object objY = y0Var.y();
        if (zE || objY == n.f275719a) {
            y0Var.g0(new n2(lVarF, block));
        }
        y0Var.o(false);
        y0Var.o(false);
    }

    public static final void d(Object obj, Object obj2, di5.p block, o oVar, int i16) {
        kotlin.jvm.internal.o.g(block, "block");
        y0 y0Var = (y0) oVar;
        y0Var.U(590241125);
        th5.l lVarF = y0Var.f275859c.f();
        y0Var.U(511388516);
        boolean zE = y0Var.e(obj) | y0Var.e(obj2);
        Object objY = y0Var.y();
        if (zE || objY == n.f275719a) {
            y0Var.g0(new n2(lVarF, block));
        }
        y0Var.o(false);
        y0Var.o(false);
    }

    public static final void e(Object obj, Object obj2, Object obj3, di5.p block, o oVar, int i16) {
        kotlin.jvm.internal.o.g(block, "block");
        y0 y0Var = (y0) oVar;
        y0Var.U(-54093371);
        th5.l lVarF = y0Var.f275859c.f();
        y0Var.U(1618982084);
        boolean zE = y0Var.e(obj) | y0Var.e(obj2) | y0Var.e(obj3);
        Object objY = y0Var.y();
        if (zE || objY == n.f275719a) {
            y0Var.g0(new n2(lVarF, block));
        }
        y0Var.o(false);
        y0Var.o(false);
    }

    public static final void f(Object[] keys, di5.p block, o oVar, int i16) {
        kotlin.jvm.internal.o.g(keys, "keys");
        kotlin.jvm.internal.o.g(block, "block");
        y0 y0Var = (y0) oVar;
        y0Var.U(-139560008);
        th5.l lVarF = y0Var.f275859c.f();
        Object[] objArrCopyOf = Arrays.copyOf(keys, keys.length);
        y0Var.U(-568225417);
        boolean zE = false;
        for (Object obj : objArrCopyOf) {
            zE |= y0Var.e(obj);
        }
        Object objY = y0Var.y();
        if (zE || objY == n.f275719a) {
            y0Var.g0(new n2(lVarF, block));
        }
        y0Var.o(false);
        y0Var.o(false);
    }

    public static final void g(di5.a effect, o oVar, int i16) {
        kotlin.jvm.internal.o.g(effect, "effect");
        y0 y0Var = (y0) oVar;
        y0Var.U(-1288466761);
        y0Var.G(new r0(effect));
        y0Var.o(false);
    }

    public static final kotlinx.coroutines.x0 h(th5.l coroutineContext, o composer) throws Throwable {
        kotlin.jvm.internal.o.g(coroutineContext, "coroutineContext");
        kotlin.jvm.internal.o.g(composer, "composer");
        kotlinx.coroutines.p2 p2Var = kotlinx.coroutines.p2.f293217d;
        if (coroutineContext.get(p2Var) == null) {
            th5.l lVarF = ((y0) composer).f275859c.f();
            return kotlinx.coroutines.y0.a(lVarF.plus(new kotlinx.coroutines.t2((kotlinx.coroutines.q2) lVarF.get(p2Var))).plus(coroutineContext));
        }
        kotlinx.coroutines.b0 b0VarA = kotlinx.coroutines.u2.a(null, 1, null);
        ((kotlinx.coroutines.t2) b0VarA).T(new kotlinx.coroutines.d0(new IllegalArgumentException("CoroutineContext supplied to rememberCoroutineScope may not include a parent job"), false, 2, null));
        return kotlinx.coroutines.y0.a(b0VarA);
    }
}
