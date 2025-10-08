package us4;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes14.dex */
public final class h {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f375423e = 0;

    /* renamed from: a, reason: collision with root package name */
    public final int f375424a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.a f375425b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f375426c;

    /* renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.sync.d f375427d;

    static {
        new AtomicInteger(0);
    }

    public h(int i16, di5.a timeTick) {
        kotlin.jvm.internal.o.g(timeTick, "timeTick");
        this.f375424a = i16;
        this.f375425b = timeTick;
        this.f375426c = oh5.h.a(d.f375405d);
        this.f375427d = kotlinx.coroutines.sync.l.a(false, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof us4.c
            if (r0 == 0) goto L13
            r0 = r6
            us4.c r0 = (us4.c) r0
            int r1 = r0.f375404i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f375404i = r1
            goto L18
        L13:
            us4.c r0 = new us4.c
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f375402g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f375404i
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 != r4) goto L34
            java.lang.Object r1 = r0.f375401f
            kotlinx.coroutines.sync.d r1 = (kotlinx.coroutines.sync.d) r1
            java.lang.Object r2 = r0.f375400e
            kotlin.jvm.internal.h0 r2 = (kotlin.jvm.internal.h0) r2
            java.lang.Object r0 = r0.f375399d
            us4.h r0 = (us4.h) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5d
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L3c:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.jvm.internal.h0 r2 = new kotlin.jvm.internal.h0
            r2.<init>()
            ph5.p0 r6 = ph5.p0.f327427d
            r2.f292782d = r6
            kotlinx.coroutines.sync.d r6 = r5.f375427d
            r0.f375399d = r5
            r0.f375400e = r2
            r0.f375401f = r6
            r0.f375404i = r4
            kotlinx.coroutines.sync.k r6 = (kotlinx.coroutines.sync.k) r6
            java.lang.Object r0 = r6.b(r3, r0)
            if (r0 != r1) goto L5b
            return r1
        L5b:
            r0 = r5
            r1 = r6
        L5d:
            java.util.concurrent.ConcurrentHashMap r6 = r0.b()     // Catch: java.lang.Throwable -> L92
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L92
            int r4 = r6.size()     // Catch: java.lang.Throwable -> L92
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L92
            java.util.Set r6 = r6.entrySet()     // Catch: java.lang.Throwable -> L92
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Throwable -> L92
        L72:
            boolean r4 = r6.hasNext()     // Catch: java.lang.Throwable -> L92
            if (r4 == 0) goto L88
            java.lang.Object r4 = r6.next()     // Catch: java.lang.Throwable -> L92
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4     // Catch: java.lang.Throwable -> L92
            java.lang.Object r4 = r4.getKey()     // Catch: java.lang.Throwable -> L92
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L92
            r0.add(r4)     // Catch: java.lang.Throwable -> L92
            goto L72
        L88:
            r2.f292782d = r0     // Catch: java.lang.Throwable -> L92
            kotlinx.coroutines.sync.k r1 = (kotlinx.coroutines.sync.k) r1
            r1.d(r3)
            java.lang.Object r6 = r2.f292782d
            return r6
        L92:
            r6 = move-exception
            kotlinx.coroutines.sync.k r1 = (kotlinx.coroutines.sync.k) r1
            r1.d(r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: us4.h.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final ConcurrentHashMap b() {
        return (ConcurrentHashMap) ((oh5.n) this.f375426c).getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v6, types: [kotlinx.coroutines.sync.d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof us4.e
            if (r0 == 0) goto L13
            r0 = r7
            us4.e r0 = (us4.e) r0
            int r1 = r0.f375411i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f375411i = r1
            goto L18
        L13:
            us4.e r0 = new us4.e
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f375409g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f375411i
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 != r4) goto L36
            java.lang.Object r6 = r0.f375408f
            kotlinx.coroutines.sync.d r6 = (kotlinx.coroutines.sync.d) r6
            java.lang.Object r1 = r0.f375407e
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.f375406d
            us4.h r0 = (us4.h) r0
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r6
            r6 = r1
            goto L55
        L36:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3e:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.sync.d r7 = r5.f375427d
            r0.f375406d = r5
            r0.f375407e = r6
            r0.f375408f = r7
            r0.f375411i = r4
            kotlinx.coroutines.sync.k r7 = (kotlinx.coroutines.sync.k) r7
            java.lang.Object r0 = r7.b(r3, r0)
            if (r0 != r1) goto L54
            return r1
        L54:
            r0 = r5
        L55:
            java.util.concurrent.ConcurrentHashMap r1 = r0.b()     // Catch: java.lang.Throwable -> L84
            boolean r1 = r1.containsKey(r6)     // Catch: java.lang.Throwable -> L84
            if (r1 != 0) goto L79
            java.util.concurrent.ConcurrentHashMap r1 = r0.b()     // Catch: java.lang.Throwable -> L84
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L84
            int r2 = r0.f375424a     // Catch: java.lang.Throwable -> L84
            if (r1 > r2) goto L79
            java.util.concurrent.ConcurrentHashMap r1 = r0.b()     // Catch: java.lang.Throwable -> L84
            di5.a r0 = r0.f375425b     // Catch: java.lang.Throwable -> L84
            java.lang.Object r0 = r0.invoke()     // Catch: java.lang.Throwable -> L84
            r1.put(r6, r0)     // Catch: java.lang.Throwable -> L84
            goto L7a
        L79:
            r4 = 0
        L7a:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Throwable -> L84
            kotlinx.coroutines.sync.k r7 = (kotlinx.coroutines.sync.k) r7
            r7.d(r3)
            return r6
        L84:
            r6 = move-exception
            kotlinx.coroutines.sync.k r7 = (kotlinx.coroutines.sync.k) r7
            r7.d(r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: us4.h.c(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v10, types: [kotlinx.coroutines.sync.d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof us4.f
            if (r0 == 0) goto L13
            r0 = r8
            us4.f r0 = (us4.f) r0
            int r1 = r0.f375417i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f375417i = r1
            goto L18
        L13:
            us4.f r0 = new us4.f
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f375415g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f375417i
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 != r4) goto L36
            java.lang.Object r7 = r0.f375414f
            kotlinx.coroutines.sync.d r7 = (kotlinx.coroutines.sync.d) r7
            java.lang.Object r1 = r0.f375413e
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.f375412d
            us4.h r0 = (us4.h) r0
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r7
            r7 = r1
            goto L55
        L36:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3e:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.sync.d r8 = r6.f375427d
            r0.f375412d = r6
            r0.f375413e = r7
            r0.f375414f = r8
            r0.f375417i = r4
            kotlinx.coroutines.sync.k r8 = (kotlinx.coroutines.sync.k) r8
            java.lang.Object r0 = r8.b(r3, r0)
            if (r0 != r1) goto L54
            return r1
        L54:
            r0 = r6
        L55:
            di5.a r1 = r0.f375425b     // Catch: java.lang.Throwable -> L84
            java.lang.Object r1 = r1.invoke()     // Catch: java.lang.Throwable -> L84
            java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.lang.Throwable -> L84
            long r1 = r1.longValue()     // Catch: java.lang.Throwable -> L84
            java.util.concurrent.ConcurrentHashMap r0 = r0.b()     // Catch: java.lang.Throwable -> L84
            java.lang.Object r7 = r0.remove(r7)     // Catch: java.lang.Throwable -> L84
            java.lang.Long r7 = (java.lang.Long) r7     // Catch: java.lang.Throwable -> L84
            if (r7 != 0) goto L74
            java.lang.Long r7 = new java.lang.Long     // Catch: java.lang.Throwable -> L84
            r4 = -1
            r7.<init>(r4)     // Catch: java.lang.Throwable -> L84
        L74:
            long r4 = r7.longValue()     // Catch: java.lang.Throwable -> L84
            long r1 = r1 - r4
            java.lang.Long r7 = new java.lang.Long     // Catch: java.lang.Throwable -> L84
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L84
            kotlinx.coroutines.sync.k r8 = (kotlinx.coroutines.sync.k) r8
            r8.d(r3)
            return r7
        L84:
            r7 = move-exception
            kotlinx.coroutines.sync.k r8 = (kotlinx.coroutines.sync.k) r8
            r8.d(r3)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: us4.h.d(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0053 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x006a -> B:13:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(long r7, kotlin.coroutines.Continuation r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof us4.g
            if (r0 == 0) goto L13
            r0 = r9
            us4.g r0 = (us4.g) r0
            int r1 = r0.f375422h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f375422h = r1
            goto L18
        L13:
            us4.g r0 = new us4.g
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f375420f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f375422h
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L43
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            long r7 = r0.f375419e
            java.lang.Object r2 = r0.f375418d
            us4.h r2 = (us4.h) r2
            kotlin.ResultKt.throwOnFailure(r9)
        L2f:
            r9 = r2
            goto L47
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            long r7 = r0.f375419e
            java.lang.Object r2 = r0.f375418d
            us4.h r2 = (us4.h) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L57
        L43:
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r6
        L47:
            r0.f375418d = r9
            r0.f375419e = r7
            r0.f375422h = r4
            java.lang.Object r2 = r9.a(r0)
            if (r2 != r1) goto L54
            return r1
        L54:
            r5 = r2
            r2 = r9
            r9 = r5
        L57:
            java.util.Collection r9 = (java.util.Collection) r9
            boolean r9 = r9.isEmpty()
            r9 = r9 ^ r4
            if (r9 == 0) goto L6d
            r0.f375418d = r2
            r0.f375419e = r7
            r0.f375422h = r3
            java.lang.Object r9 = kotlinx.coroutines.j1.b(r7, r0)
            if (r9 != r1) goto L2f
            return r1
        L6d:
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: us4.h.e(long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
