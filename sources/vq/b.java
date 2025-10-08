package vq;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import yo.t0;

/* loaded from: classes3.dex */
public abstract class b implements c {

    /* renamed from: a */
    public c f385388a;

    /* JADX WARN: Removed duplicated region for block: B:39:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object c(vq.b r5, yo.t0 r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof vq.a
            if (r0 == 0) goto L13
            r0 = r7
            vq.a r0 = (vq.a) r0
            int r1 = r0.f385387h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f385387h = r1
            goto L18
        L13:
            vq.a r0 = new vq.a
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f385385f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f385387h
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)
            goto L69
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            java.lang.Object r5 = r0.f385384e
            r6 = r5
            yo.t0 r6 = (yo.t0) r6
            java.lang.Object r5 = r0.f385383d
            vq.b r5 = (vq.b) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4f
        L3f:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.f385383d = r5
            r0.f385384e = r6
            r0.f385387h = r4
            java.lang.Object r7 = r5.a(r6, r0)
            if (r7 != r1) goto L4f
            return r1
        L4f:
            yo.s0 r7 = (yo.s0) r7
            boolean r2 = r7.f438063a
            if (r2 == 0) goto L73
            vq.c r5 = r5.f385388a
            if (r5 == 0) goto L6d
            r7 = 0
            r0.f385383d = r7
            r0.f385384e = r7
            r0.f385387h = r3
            vq.b r5 = (vq.b) r5
            java.lang.Object r7 = c(r5, r6, r0)
            if (r7 != r1) goto L69
            return r1
        L69:
            yo.s0 r7 = (yo.s0) r7
            if (r7 != 0) goto L73
        L6d:
            yo.s0 r7 = new yo.s0
            r5 = 0
            r7.<init>(r4, r5)
        L73:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: vq.b.c(vq.b, yo.t0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public abstract Object a(t0 t0Var, Continuation continuation);

    public b b(c chain) {
        o.g(chain, "chain");
        c cVar = this.f385388a;
        if (cVar == null || ((b) cVar).b(chain) == null) {
            this.f385388a = chain;
        }
        return this;
    }
}
