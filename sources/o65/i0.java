package o65;

import java.util.concurrent.ConcurrentLinkedDeque;

/* loaded from: classes13.dex */
public final class i0 extends w {

    /* renamed from: t, reason: collision with root package name */
    public final String f316931t = "MultiInputEffectRenderController@" + hashCode();

    /* renamed from: u, reason: collision with root package name */
    public final ConcurrentLinkedDeque f316932u = new ConcurrentLinkedDeque();

    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0092 A[Catch: Exception -> 0x0096, TRY_LEAVE, TryCatch #0 {Exception -> 0x0096, blocks: (B:34:0x008e, B:36:0x0092), top: B:42:0x008e }] */
    @Override // o65.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List a(long r18) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o65.i0.a(long):java.util.List");
    }

    @Override // o65.w
    public void b() {
        e(new c0(this));
        super.b();
    }

    @Override // o65.w
    public String c() {
        return this.f316931t;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.o.g(r5, r0)
            java.lang.String r0 = r4.f316931t
            java.lang.String r1 = "removeInputTexture:"
            java.lang.String r1 = r1.concat(r5)
            r2 = 0
            java.lang.Object[] r3 = new java.lang.Object[r2]
            r65.b.c(r0, r1, r3)
            java.util.concurrent.ConcurrentLinkedDeque r0 = r4.f316932u
            java.util.Iterator r0 = r0.iterator()
        L19:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2f
            java.lang.Object r1 = r0.next()
            r3 = r1
            o65.z r3 = (o65.z) r3
            java.lang.String r3 = r3.f316992a
            boolean r3 = kotlin.jvm.internal.o.b(r3, r5)
            if (r3 == 0) goto L19
            goto L30
        L2f:
            r1 = 0
        L30:
            o65.z r1 = (o65.z) r1
            if (r1 != 0) goto L35
            return
        L35:
            o65.h0 r5 = new o65.h0
            r5.<init>(r1)
            android.os.Handler r0 = r4.f316967l
            if (r0 == 0) goto L62
            android.os.HandlerThread r0 = r4.f316968m
            if (r0 == 0) goto L4a
            boolean r0 = r0.isAlive()
            r3 = 1
            if (r0 != r3) goto L4a
            goto L4b
        L4a:
            r3 = r2
        L4b:
            if (r3 == 0) goto L62
            boolean r0 = r4.f316966k
            if (r0 != 0) goto L62
            boolean r0 = r4.f316965j
            if (r0 == 0) goto L62
            android.os.Handler r0 = r4.f316967l
            if (r0 == 0) goto L6b
            o65.u r2 = new o65.u
            r2.<init>(r5)
            r0.postAtFrontOfQueue(r2)
            goto L6b
        L62:
            java.util.ArrayList r0 = r4.f316969n
            monitor-enter(r0)
            java.util.ArrayList r3 = r4.f316969n     // Catch: java.lang.Throwable -> L71
            r3.add(r2, r5)     // Catch: java.lang.Throwable -> L71
            monitor-exit(r0)
        L6b:
            java.util.concurrent.ConcurrentLinkedDeque r5 = r4.f316932u
            r5.remove(r1)
            return
        L71:
            r5 = move-exception
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: o65.i0.j(java.lang.String):void");
    }
}
