package hu0;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r7;
import java.io.File;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes7.dex */
public final class c1 extends ug0.g {

    /* renamed from: f */
    public final oh5.g f264872f;

    /* renamed from: g */
    public final oh5.g f264873g;

    /* renamed from: h */
    public final oh5.g f264874h;

    /* renamed from: i */
    public final oh5.g f264875i;

    /* renamed from: m */
    public final kotlinx.coroutines.sync.d f264876m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(ug0.o plugin) {
        super(plugin);
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f264872f = oh5.h.a(b1.f264865d);
        this.f264873g = oh5.h.a(v0.f265112d);
        this.f264874h = oh5.h.a(x0.f265171d);
        this.f264875i = oh5.h.a(new q0(plugin));
        this.f264876m = kotlinx.coroutines.sync.l.a(false, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0016  */
    /* JADX WARN: Type inference failed for: r5v9, types: [kotlinx.coroutines.sync.d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object I3(hu0.c1 r5, hu0.n0 r6, kotlin.coroutines.Continuation r7) {
        /*
            r5.getClass()
            boolean r0 = r7 instanceof hu0.o0
            if (r0 == 0) goto L16
            r0 = r7
            hu0.o0 r0 = (hu0.o0) r0
            int r1 = r0.f265038i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f265038i = r1
            goto L1b
        L16:
            hu0.o0 r0 = new hu0.o0
            r0.<init>(r5, r7)
        L1b:
            java.lang.Object r7 = r0.f265036g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f265038i
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 != r4) goto L39
            java.lang.Object r5 = r0.f265035f
            kotlinx.coroutines.sync.d r5 = (kotlinx.coroutines.sync.d) r5
            java.lang.Object r6 = r0.f265034e
            hu0.n0 r6 = (hu0.n0) r6
            java.lang.Object r0 = r0.f265033d
            hu0.c1 r0 = (hu0.c1) r0
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r5
            r5 = r0
            goto L57
        L39:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L41:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.sync.d r7 = r5.f264876m
            r0.f265033d = r5
            r0.f265034e = r6
            r0.f265035f = r7
            r0.f265038i = r4
            kotlinx.coroutines.sync.k r7 = (kotlinx.coroutines.sync.k) r7
            java.lang.Object r0 = r7.b(r3, r0)
            if (r0 != r1) goto L57
            goto L87
        L57:
            java.util.concurrent.ConcurrentLinkedQueue r0 = r5.N3()     // Catch: java.lang.Throwable -> L88
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L88
        L5f:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L88
            if (r1 == 0) goto L78
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L88
            hu0.n0 r1 = (hu0.n0) r1     // Catch: java.lang.Throwable -> L88
            java.lang.String r1 = r1.f265026a     // Catch: java.lang.Throwable -> L88
            java.lang.String r2 = r6.f265026a     // Catch: java.lang.Throwable -> L88
            boolean r1 = kotlin.jvm.internal.o.b(r1, r2)     // Catch: java.lang.Throwable -> L88
            if (r1 == 0) goto L5f
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L88
            goto L81
        L78:
            java.util.concurrent.ConcurrentLinkedQueue r5 = r5.N3()     // Catch: java.lang.Throwable -> L88
            r5.add(r6)     // Catch: java.lang.Throwable -> L88
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L88
        L81:
            r1 = r5
            kotlinx.coroutines.sync.k r7 = (kotlinx.coroutines.sync.k) r7
            r7.d(r3)
        L87:
            return r1
        L88:
            r5 = move-exception
            kotlinx.coroutines.sync.k r7 = (kotlinx.coroutines.sync.k) r7
            r7.d(r3)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: hu0.c1.I3(hu0.c1, hu0.n0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object J3(hu0.c1 r17, hu0.j1 r18, hu0.n0 r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hu0.c1.J3(hu0.c1, hu0.j1, hu0.n0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String K3(String str) {
        if (x8.K0(str)) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder();
        String str2 = rg0.j1.b().j() + "cdnTemp";
        r7 r7Var = q7.f199827a;
        sb6.append(vj0.b.i0(str2));
        sb6.append(File.separator);
        sb6.append(str);
        return sb6.toString();
    }

    public final us4.h L3() {
        return (us4.h) ((oh5.n) this.f264873g).getValue();
    }

    public final ConcurrentLinkedQueue M3() {
        return (ConcurrentLinkedQueue) ((oh5.n) this.f264874h).getValue();
    }

    public final ConcurrentLinkedQueue N3() {
        return (ConcurrentLinkedQueue) ((oh5.n) this.f264872f).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x008e A[Catch: all -> 0x00c7, TryCatch #0 {all -> 0x00c7, blocks: (B:73:0x0080, B:74:0x0088, B:76:0x008e, B:78:0x009c), top: B:87:0x0080 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00c5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00c6 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object O3(java.lang.String r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof hu0.z0
            if (r0 == 0) goto L13
            r0 = r12
            hu0.z0 r0 = (hu0.z0) r0
            int r1 = r0.f265183i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f265183i = r1
            goto L18
        L13:
            hu0.z0 r0 = new hu0.z0
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.f265181g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f265183i
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 0
            r5 = 1
            r6 = 3
            r7 = 2
            if (r2 == 0) goto L55
            if (r2 == r5) goto L49
            if (r2 == r7) goto L39
            if (r2 != r6) goto L31
            kotlin.ResultKt.throwOnFailure(r12)
            goto Lc6
        L31:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L39:
            java.lang.Object r11 = r0.f265180f
            kotlinx.coroutines.sync.d r11 = (kotlinx.coroutines.sync.d) r11
            java.lang.Object r2 = r0.f265179e
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r7 = r0.f265178d
            hu0.c1 r7 = (hu0.c1) r7
            kotlin.ResultKt.throwOnFailure(r12)
            goto L80
        L49:
            java.lang.Object r11 = r0.f265179e
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r2 = r0.f265178d
            hu0.c1 r2 = (hu0.c1) r2
            kotlin.ResultKt.throwOnFailure(r12)
            goto L6a
        L55:
            kotlin.ResultKt.throwOnFailure(r12)
            us4.h r12 = r10.L3()
            r0.f265178d = r10
            r0.f265179e = r11
            r0.f265183i = r5
            java.lang.Object r12 = r12.d(r11, r0)
            if (r12 != r1) goto L69
            return r1
        L69:
            r2 = r10
        L6a:
            kotlinx.coroutines.sync.d r12 = r2.f264876m
            r0.f265178d = r2
            r0.f265179e = r11
            r0.f265180f = r12
            r0.f265183i = r7
            kotlinx.coroutines.sync.k r12 = (kotlinx.coroutines.sync.k) r12
            java.lang.Object r7 = r12.b(r4, r0)
            if (r7 != r1) goto L7d
            return r1
        L7d:
            r7 = r2
            r2 = r11
            r11 = r12
        L80:
            java.util.concurrent.ConcurrentLinkedQueue r12 = r7.N3()     // Catch: java.lang.Throwable -> Lc7
            java.util.Iterator r12 = r12.iterator()     // Catch: java.lang.Throwable -> Lc7
        L88:
            boolean r8 = r12.hasNext()     // Catch: java.lang.Throwable -> Lc7
            if (r8 == 0) goto La4
            java.lang.Object r8 = r12.next()     // Catch: java.lang.Throwable -> Lc7
            hu0.n0 r8 = (hu0.n0) r8     // Catch: java.lang.Throwable -> Lc7
            java.lang.String r9 = r8.f265026a     // Catch: java.lang.Throwable -> Lc7
            boolean r9 = kotlin.jvm.internal.o.b(r9, r2)     // Catch: java.lang.Throwable -> Lc7
            if (r9 == 0) goto L88
            java.util.concurrent.ConcurrentLinkedQueue r9 = r7.N3()     // Catch: java.lang.Throwable -> Lc7
            r9.remove(r8)     // Catch: java.lang.Throwable -> Lc7
            goto L88
        La4:
            kotlinx.coroutines.sync.k r11 = (kotlinx.coroutines.sync.k) r11
            r11.d(r4)
            r0.f265178d = r4
            r0.f265179e = r4
            r0.f265180f = r4
            r0.f265183i = r6
            oh5.g r11 = r7.f264875i
            oh5.n r11 = (oh5.n) r11
            java.lang.Object r11 = r11.getValue()
            com.tencent.mm.sdk.coroutines.LifecycleScope r11 = (com.tencent.mm.sdk.coroutines.LifecycleScope) r11
            hu0.t0 r12 = new hu0.t0
            r12.<init>(r7, r4)
            us4.i.d(r11, r4, r12, r5, r4)
            if (r3 != r1) goto Lc6
            return r1
        Lc6:
            return r3
        Lc7:
            r12 = move-exception
            kotlinx.coroutines.sync.k r11 = (kotlinx.coroutines.sync.k) r11
            r11.d(r4)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: hu0.c1.O3(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
