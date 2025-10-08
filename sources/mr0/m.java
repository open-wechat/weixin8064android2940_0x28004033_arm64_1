package mr0;

import java.util.concurrent.ConcurrentHashMap;
import rq0.y8;

/* loaded from: classes6.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final y8 f306310a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f306311b;

    public m(y8 playbackControlUIC) {
        kotlin.jvm.internal.o.g(playbackControlUIC, "playbackControlUIC");
        this.f306310a = playbackControlUIC;
        this.f306311b = new ConcurrentHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(com.tencent.maas.model.time.MJTime r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof mr0.k
            if (r0 == 0) goto L13
            r0 = r9
            mr0.k r0 = (mr0.k) r0
            int r1 = r0.f306305g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f306305g = r1
            goto L18
        L13:
            mr0.k r0 = new mr0.k
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f306303e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f306305g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            java.lang.Object r8 = r0.f306302d
            com.tencent.maas.model.time.MJTime r8 = (com.tencent.maas.model.time.MJTime) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5f
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            kotlin.ResultKt.throwOnFailure(r9)
            double r5 = r8.toMilliseconds()
            java.lang.String r9 = java.lang.String.valueOf(r5)
            java.util.concurrent.ConcurrentHashMap r2 = r7.f306311b
            boolean r2 = r2.contains(r9)
            if (r2 == 0) goto L49
            return r3
        L49:
            java.lang.System.currentTimeMillis()
            kotlinx.coroutines.o0 r2 = kotlinx.coroutines.p1.f293216c
            mr0.l r5 = new mr0.l
            r6 = 0
            r5.<init>(r7, r8, r9, r6)
            r0.f306302d = r8
            r0.f306305g = r4
            java.lang.Object r9 = kotlinx.coroutines.l.g(r2, r5, r0)
            if (r9 != r1) goto L5f
            return r1
        L5f:
            r8.toMilliseconds()
            java.lang.System.currentTimeMillis()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: mr0.m.a(com.tencent.maas.model.time.MJTime, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
