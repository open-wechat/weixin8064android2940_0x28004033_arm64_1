package s72;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f353389d;

    /* renamed from: e */
    public /* synthetic */ Object f353390e;

    /* renamed from: f */
    public final /* synthetic */ d0 f353391f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(d0 d0Var, Continuation continuation) {
        super(2, continuation);
        this.f353391f = d0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        v vVar = new v(this.f353391f, continuation);
        vVar.f353390e = obj;
        return vVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x005f -> B:73:0x0062). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r11.f353389d
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L25
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            java.lang.Object r1 = r11.f353390e
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            kotlin.ResultKt.throwOnFailure(r12)
            r12 = r11
            goto L62
        L15:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L1d:
            java.lang.Object r1 = r11.f353390e
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            kotlin.ResultKt.throwOnFailure(r12)
            goto L40
        L25:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r12 = r11.f353390e
            r1 = r12
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            s72.d0 r12 = r11.f353391f
            int r12 = r12.f352877o
            long r4 = (long) r12
            r6 = 1000(0x3e8, double:4.94E-321)
            long r4 = r4 * r6
            r11.f353390e = r1
            r11.f353389d = r3
            java.lang.Object r12 = kotlinx.coroutines.j1.b(r4, r11)
            if (r12 != r0) goto L40
            return r0
        L40:
            r12 = r11
        L41:
            boolean r4 = kotlinx.coroutines.y0.h(r1)
            if (r4 == 0) goto La5
            s72.d0 r4 = r12.f353391f
            wq4.py3 r4 = r4.f352873h
            r5 = 10
            int r4 = r4.getInteger(r5)
            if (r4 > 0) goto L56
            oh5.f0 r12 = oh5.f0.f319900a
            return r12
        L56:
            long r4 = (long) r4
            r12.f353390e = r1
            r12.f353389d = r2
            java.lang.Object r4 = kotlinx.coroutines.j1.b(r4, r12)
            if (r4 != r0) goto L62
            return r0
        L62:
            s72.d0 r4 = r12.f353391f
            java.util.concurrent.ConcurrentLinkedQueue r5 = r4.f352874i
            monitor-enter(r5)
            wq4.py3 r6 = r4.f352873h     // Catch: java.lang.Throwable -> L9c
            r7 = 11
            int r6 = r6.getInteger(r7)     // Catch: java.lang.Throwable -> L9c
            java.util.LinkedList r7 = new java.util.LinkedList     // Catch: java.lang.Throwable -> L9c
            r7.<init>()     // Catch: java.lang.Throwable -> L9c
            java.util.concurrent.ConcurrentLinkedQueue r8 = r4.f352874i     // Catch: java.lang.Throwable -> L9c
            int r9 = r8.size()     // Catch: java.lang.Throwable -> L9c
            if (r6 <= r9) goto L7d
            r6 = r9
        L7d:
            if (r3 > r6) goto L90
            r9 = r3
        L80:
            java.lang.Object r10 = r8.poll()     // Catch: java.lang.Throwable -> L9c
            qb2.fd r10 = (qb2.fd) r10     // Catch: java.lang.Throwable -> L9c
            if (r10 == 0) goto L8b
            r7.add(r10)     // Catch: java.lang.Throwable -> L9c
        L8b:
            if (r9 == r6) goto L90
            int r9 = r9 + 1
            goto L80
        L90:
            java.lang.String r6 = com.tencent.mm.sdk.platformtools.z.f182616a     // Catch: java.lang.Throwable -> L9c
            boolean r6 = vs4.c.a()     // Catch: java.lang.Throwable -> L9c
            if (r6 == 0) goto L9e
            r7.size()     // Catch: java.lang.Throwable -> L9c
            goto L9e
        L9c:
            r12 = move-exception
            goto La3
        L9e:
            r4.M3(r7)     // Catch: java.lang.Throwable -> L9c
            monitor-exit(r5)
            goto L41
        La3:
            monitor-exit(r5)
            throw r12
        La5:
            oh5.f0 r12 = oh5.f0.f319900a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.v.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
