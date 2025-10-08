package x32;

import di5.p;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import zk5.w;
import zk5.z;

/* loaded from: classes11.dex */
public final class k {

    /* renamed from: c, reason: collision with root package name */
    public q2 f419834c;

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f419832a = oh5.h.a(c.f419801d);

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f419833b = oh5.h.a(new d(this));

    /* renamed from: d, reason: collision with root package name */
    public final w f419835d = z.a(0, null, null, 7, null);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(x32.k r5, int r6, kotlin.coroutines.Continuation r7) {
        /*
            r5.getClass()
            boolean r0 = r7 instanceof x32.g
            if (r0 == 0) goto L16
            r0 = r7
            x32.g r0 = (x32.g) r0
            int r1 = r0.f419811g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f419811g = r1
            goto L1b
        L16:
            x32.g r0 = new x32.g
            r0.<init>(r5, r7)
        L1b:
            java.lang.Object r7 = r0.f419809e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f419811g
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L2f
            java.lang.Object r5 = r0.f419808d
            x32.k r5 = (x32.k) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L61
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r2 = "send watermarkFlag: "
            r7.<init>(r2)
            r7.append(r6)
            java.lang.String r7 = r7.toString()
            java.lang.String r2 = "FinderPostWatermarkDetHelper"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r7, r3)
            zk5.w r7 = r5.f419835d
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r6)
            r0.f419808d = r5
            r0.f419811g = r4
            zk5.o r7 = (zk5.o) r7
            java.lang.Object r6 = r7.p(r2, r0)
            if (r6 != r1) goto L61
            goto L68
        L61:
            zk5.w r5 = r5.f419835d
            zk5.x0.a(r5, r3, r4, r3)
            oh5.f0 r1 = oh5.f0.f319900a
        L68:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: x32.k.a(x32.k, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final q2 b(p pVar) {
        return kotlinx.coroutines.l.d((x0) ((oh5.n) this.f419833b).getValue(), (b) ((oh5.n) this.f419832a).getValue(), null, pVar, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof x32.e
            if (r0 == 0) goto L13
            r0 = r5
            x32.e r0 = (x32.e) r0
            int r1 = r0.f419805f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f419805f = r1
            goto L18
        L13:
            x32.e r0 = new x32.e
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f419803d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f419805f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r5)
            goto L45
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L2f:
            kotlin.ResultKt.throwOnFailure(r5)
            zk5.w r5 = r4.f419835d
            boolean r2 = r5.l()
            if (r2 != 0) goto L4c
            r0.f419805f = r3
            zk5.k r5 = (zk5.k) r5
            java.lang.Object r5 = r5.n(r0)
            if (r5 != r1) goto L45
            return r1
        L45:
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            goto L4d
        L4c:
            r5 = 0
        L4d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "receive watermarkFlag: "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.String r2 = "FinderPostWatermarkDetHelper"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: x32.k.c(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
