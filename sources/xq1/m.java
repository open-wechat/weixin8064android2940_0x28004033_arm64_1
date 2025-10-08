package xq1;

import java.util.concurrent.atomic.AtomicInteger;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;

/* loaded from: classes12.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicInteger f426925a = new AtomicInteger(0);

    /* renamed from: b, reason: collision with root package name */
    public final int f426926b;

    /* renamed from: c, reason: collision with root package name */
    public final zk5.w f426927c;

    public m() {
        vq1.a aVar = vq1.a.f385429a;
        Integer num = vq1.a.f385431c;
        int iIntValue = num != null ? num.intValue() : 5;
        this.f426926b = iIntValue;
        this.f426927c = zk5.z.a(iIntValue, null, null, 6, null);
        kotlinx.coroutines.l.d(y0.a(p1.f293214a), null, null, new h(this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(xq1.i r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof xq1.j
            if (r0 == 0) goto L13
            r0 = r6
            xq1.j r0 = (xq1.j) r0
            int r1 = r0.f426918g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f426918g = r1
            goto L18
        L13:
            xq1.j r0 = new xq1.j
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f426916e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f426918g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r5 = r0.f426915d
            xq1.m r5 = (xq1.m) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L46
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            zk5.w r6 = r4.f426927c
            r0.f426915d = r4
            r0.f426918g = r3
            zk5.o r6 = (zk5.o) r6
            java.lang.Object r5 = r6.p(r5, r0)
            if (r5 != r1) goto L45
            return r1
        L45:
            r5 = r4
        L46:
            java.util.concurrent.atomic.AtomicInteger r6 = r5.f426925a
            r6.incrementAndGet()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "addReceiveCoroutineScope cur free sendingSize = "
            r6.<init>(r0)
            java.util.concurrent.atomic.AtomicInteger r5 = r5.f426925a
            int r5 = r5.get()
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r6 = 0
            java.lang.String r0 = "MicroMsg.ReceiverManager"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r5, r6)
            oh5.f0 r5 = oh5.f0.f319900a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: xq1.m.a(xq1.i, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof xq1.k
            if (r0 == 0) goto L13
            r0 = r7
            xq1.k r0 = (xq1.k) r0
            int r1 = r0.f426922g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f426922g = r1
            goto L18
        L13:
            xq1.k r0 = new xq1.k
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f426920e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f426922g
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            java.lang.Object r0 = r0.f426919d
            xq1.m r0 = (xq1.m) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4b
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            xq1.l r7 = new xq1.l
            r7.<init>(r6, r3)
            r0.f426919d = r6
            r0.f426922g = r4
            r4 = 60000(0xea60, double:2.9644E-319)
            java.lang.Object r7 = kotlinx.coroutines.y3.c(r4, r7, r0)
            if (r7 != r1) goto L4a
            return r1
        L4a:
            r0 = r6
        L4b:
            xq1.i r7 = (xq1.i) r7
            if (r7 == 0) goto L54
            java.util.concurrent.atomic.AtomicInteger r1 = r0.f426925a
            r1.decrementAndGet()
        L54:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = " getFreeCoroutineScope cur free sendingSize = "
            r1.<init>(r2)
            java.util.concurrent.atomic.AtomicInteger r0 = r0.f426925a
            int r0 = r0.get()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "MicroMsg.ReceiverManager"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r3)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: xq1.m.b(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
