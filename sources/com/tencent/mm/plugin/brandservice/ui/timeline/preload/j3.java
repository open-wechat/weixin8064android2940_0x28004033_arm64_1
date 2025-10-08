package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import com.tencent.mm.autogen.events.MMTrimMemoryEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.y3;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class j3 {

    /* renamed from: a */
    public static final j3 f88961a = new j3();

    /* renamed from: b */
    public static final oh5.g f88962b = oh5.h.a(b3.f88835d);

    /* renamed from: c */
    public static final ReentrantLock f88963c;

    /* renamed from: d */
    public static final Condition f88964d;

    /* renamed from: e */
    public static z2 f88965e;

    /* renamed from: f */
    public static WebPrefetcherManifest$MMTrimMemoryEventListener f88966f;

    /* renamed from: g */
    public static com.tencent.mm.app.k2 f88967g;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f88963c = reentrantLock;
        f88964d = reentrantLock.newCondition();
    }

    public final Object a(int i16, String url, Continuation continuation) {
        boolean z16;
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        lh4.y yVarF = f88961a.f();
        a3 a3Var = new a3(nVar);
        kotlin.jvm.internal.o.g(url, "url");
        Iterator it = yVarF.D.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            if (((lh4.z) it.next()).a(i16, url, a3Var)) {
                z16 = true;
                break;
            }
        }
        if (!z16) {
            Result.Companion companion = Result.INSTANCE;
            nVar.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
        }
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public final boolean b() {
        return ((Boolean) ((oh5.n) f88962b).getValue()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(lh4.a r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.tencent.mm.plugin.brandservice.ui.timeline.preload.c3
            if (r0 == 0) goto L13
            r0 = r8
            com.tencent.mm.plugin.brandservice.ui.timeline.preload.c3 r0 = (com.tencent.mm.plugin.brandservice.ui.timeline.preload.c3) r0
            int r1 = r0.f88842f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f88842f = r1
            goto L18
        L13:
            com.tencent.mm.plugin.brandservice.ui.timeline.preload.c3 r0 = new com.tencent.mm.plugin.brandservice.ui.timeline.preload.c3
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f88840d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f88842f
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L31
            if (r2 != r5) goto L29
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5d
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            kotlin.ResultKt.throwOnFailure(r8)
            wq4.mz2 r8 = r7.f298191b
            java.lang.String r8 = r8.f405266e
            if (r8 == 0) goto L43
            int r8 = r8.length()
            if (r8 != 0) goto L41
            goto L43
        L41:
            r8 = r4
            goto L44
        L43:
            r8 = r5
        L44:
            if (r8 == 0) goto L4c
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            goto L88
        L4c:
            lh4.y r8 = r6.f()
            r0.f88842f = r5
            lh4.k r2 = lh4.y.I
            java.lang.String r2 = "getAllCaches"
            java.lang.Object r8 = r8.T0(r7, r2, r3, r0)
            if (r8 != r1) goto L5d
            return r1
        L5d:
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto L6b
            boolean r7 = wk5.n0.K(r8)
            r7 = r7 ^ r5
            if (r7 == 0) goto L69
            r3 = r8
        L69:
            if (r3 != 0) goto L6d
        L6b:
            java.lang.String r3 = "[]"
        L6d:
            lf0.e r7 = new lf0.e
            r7.<init>(r3)
            java.util.LinkedList r8 = new java.util.LinkedList
            r8.<init>()
            int r0 = r7.length()
        L7b:
            if (r4 >= r0) goto L87
            java.lang.String r1 = r7.getString(r4)
            r8.add(r1)
            int r4 = r4 + 1
            goto L7b
        L87:
            r7 = r8
        L88:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.brandservice.ui.timeline.preload.j3.c(lh4.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(lh4.a r6, java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.tencent.mm.plugin.brandservice.ui.timeline.preload.d3
            if (r0 == 0) goto L13
            r0 = r8
            com.tencent.mm.plugin.brandservice.ui.timeline.preload.d3 r0 = (com.tencent.mm.plugin.brandservice.ui.timeline.preload.d3) r0
            int r1 = r0.f88856g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f88856g = r1
            goto L18
        L13:
            com.tencent.mm.plugin.brandservice.ui.timeline.preload.d3 r0 = new com.tencent.mm.plugin.brandservice.ui.timeline.preload.d3
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f88854e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f88856g
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            java.lang.Object r6 = r0.f88853d
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6a
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r8)
            wq4.mz2 r8 = r6.f298191b
            java.lang.String r8 = r8.f405266e
            if (r8 == 0) goto L46
            int r8 = r8.length()
            if (r8 != 0) goto L44
            goto L46
        L44:
            r8 = r3
            goto L47
        L46:
            r8 = r4
        L47:
            if (r8 == 0) goto L4f
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r4)
            return r6
        L4f:
            lh4.y r8 = r5.f()
            java.lang.String r2 = r6.f298192c
            java.lang.String[] r2 = new java.lang.String[]{r7, r2}
            java.util.List r2 = ph5.c0.i(r2)
            r0.f88853d = r7
            r0.f88856g = r4
            java.lang.String r7 = "getFetchPkgType"
            java.lang.Object r8 = r8.T0(r6, r7, r2, r0)
            if (r8 != r1) goto L6a
            return r1
        L6a:
            java.lang.String r8 = (java.lang.String) r8
            int r6 = com.tencent.mm.sdk.platformtools.x8.D1(r8, r3)
            if (r6 == 0) goto L78
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r6)
            return r7
        L78:
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.brandservice.ui.timeline.preload.j3.d(lh4.a, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final synchronized String e(String url, lh4.a manifest) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(manifest, "manifest");
        String str = manifest.f298191b.f405266e;
        boolean z16 = true;
        if (!(str == null || str.length() == 0)) {
            p2 p2Var = p2.f89035a;
            y3 y3Var = p2.f89036b;
            String ManifestUrl = manifest.f298191b.f405266e;
            kotlin.jvm.internal.o.f(ManifestUrl, "ManifestUrl");
            if (y3Var.m(ManifestUrl)) {
                String ManifestUrl2 = manifest.f298191b.f405266e;
                kotlin.jvm.internal.o.f(ManifestUrl2, "ManifestUrl");
                if (!y3Var.n(ManifestUrl2, true)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebPrefetcherManifest", "getId manifest not have getId and ignore %s", manifest.f298191b.f405266e);
                    return null;
                }
            }
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        c0Var.f292771d = true;
        System.currentTimeMillis();
        ReentrantLock reentrantLock = f88963c;
        reentrantLock.lock();
        try {
            f88961a.f().U0(manifest, "getId", ph5.b0.c(url), new e3(h0Var, url, c0Var));
            f88964d.await(100L, TimeUnit.MILLISECONDS);
            reentrantLock.unlock();
            Object obj = h0Var.f292782d;
            if (obj != null) {
                System.currentTimeMillis();
            }
            String str2 = manifest.f298191b.f405266e;
            if (str2 != null && !c0Var.f292771d) {
                p2 p2Var2 = p2.f89035a;
                r4 r4Var = (r4) p2.f89036b.i();
                if (h0Var.f292782d == null) {
                    z16 = false;
                }
                r4Var.C(str2, z16);
            }
            if (h0Var.f292782d == null && wk5.i0.w(url, "https://view.inews.qq.com/", false)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebPrefetcherManifest", "getId fail:".concat(url), null);
            }
            return (String) h0Var.f292782d;
        } catch (Throwable th6) {
            reentrantLock.unlock();
            throw th6;
        }
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [com.tencent.mm.plugin.brandservice.ui.timeline.preload.WebPrefetcherManifest$MMTrimMemoryEventListener, com.tencent.mm.sdk.event.IListener] */
    public final synchronized lh4.y f() {
        z2 z2Var;
        if (f88965e == null) {
            z2 z2Var2 = new z2();
            f88965e = z2Var2;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebPrefetcherManifest", "createEngine %s", Integer.valueOf(z2Var2.hashCode()));
        }
        if (f88966f == null && ((Boolean) ((oh5.n) kh4.w.f289557z).getValue()).booleanValue()) {
            ?? r06 = new IListener<MMTrimMemoryEvent>() { // from class: com.tencent.mm.plugin.brandservice.ui.timeline.preload.WebPrefetcherManifest$MMTrimMemoryEventListener
                {
                    com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
                    this.__eventId = 708811463;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    MMTrimMemoryEvent event = (MMTrimMemoryEvent) iEvent;
                    kotlin.jvm.internal.o.g(event, "event");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebPrefetcherManifest", "MMTrimMemoryEvent callback received", null);
                    j3.f88961a.i();
                    ql3.f.INSTANCE.t(1454L, 131L, 1L);
                    return false;
                }
            };
            r06.alive();
            f88966f = r06;
        }
        if (f88967g == null) {
            lh4.k kVar = lh4.y.I;
            if (((Boolean) ((oh5.n) lh4.y.M).getValue()).booleanValue()) {
                g3 g3Var = new g3();
                g3Var.alive();
                f88967g = g3Var;
            }
        }
        z2Var = f88965e;
        kotlin.jvm.internal.o.d(z2Var);
        return z2Var;
    }

    public final void g(lh4.a manifest, String func, List params, di5.l onCallback) {
        kotlin.jvm.internal.o.g(manifest, "manifest");
        kotlin.jvm.internal.o.g(func, "func");
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(onCallback, "onCallback");
        f().U0(manifest, func, params, onCallback);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final lh4.a h(java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.brandservice.ui.timeline.preload.j3.h(java.lang.String):lh4.a");
    }

    public final synchronized void i() {
        z2 z2Var = f88965e;
        if (z2Var != null) {
            ql3.f.INSTANCE.t(1454L, 135L, 1L);
            ((rd5.t0) rd5.t0.f344539d).j(new lh4.r(z2Var), 3000L);
            z2Var.destroy();
            com.tencent.mm.app.k2 k2Var = z2Var.G;
            if (k2Var != null) {
                k2Var.dead();
            }
        }
        f88965e = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object j(lh4.a r5, java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.tencent.mm.plugin.brandservice.ui.timeline.preload.h3
            if (r0 == 0) goto L13
            r0 = r7
            com.tencent.mm.plugin.brandservice.ui.timeline.preload.h3 r0 = (com.tencent.mm.plugin.brandservice.ui.timeline.preload.h3) r0
            int r1 = r0.f88945g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f88945g = r1
            goto L18
        L13:
            com.tencent.mm.plugin.brandservice.ui.timeline.preload.h3 r0 = new com.tencent.mm.plugin.brandservice.ui.timeline.preload.h3
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f88943e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f88945g
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6f
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            kotlin.ResultKt.throwOnFailure(r7)
            wq4.mz2 r7 = r5.f298191b
            java.lang.String r7 = r7.f405266e
            if (r7 == 0) goto L41
            int r7 = r7.length()
            if (r7 != 0) goto L3f
            goto L41
        L3f:
            r7 = 0
            goto L42
        L41:
            r7 = r3
        L42:
            if (r7 == 0) goto L53
            oh5.g r5 = com.tencent.mm.plugin.brandservice.ui.timeline.preload.j3.f88962b
            oh5.n r5 = (oh5.n) r5
            java.lang.Object r5 = r5.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            goto L79
        L53:
            lh4.y r7 = r4.f()
            java.lang.String r2 = r5.f298192c
            java.lang.String[] r2 = new java.lang.String[]{r6, r2}
            java.util.List r2 = ph5.c0.i(r2)
            r0.f88942d = r6
            r0.f88945g = r3
            java.lang.String r6 = "shouldFetchContent"
            java.lang.Object r7 = r7.T0(r5, r6, r2, r0)
            if (r7 != r1) goto L6f
            return r1
        L6f:
            r5 = r7
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r5 = "true"
            boolean r5 = kotlin.jvm.internal.o.b(r7, r5)
        L79:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.brandservice.ui.timeline.preload.j3.j(lh4.a, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object k(lh4.a r5, java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.tencent.mm.plugin.brandservice.ui.timeline.preload.i3
            if (r0 == 0) goto L13
            r0 = r7
            com.tencent.mm.plugin.brandservice.ui.timeline.preload.i3 r0 = (com.tencent.mm.plugin.brandservice.ui.timeline.preload.i3) r0
            int r1 = r0.f88954g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f88954g = r1
            goto L18
        L13:
            com.tencent.mm.plugin.brandservice.ui.timeline.preload.i3 r0 = new com.tencent.mm.plugin.brandservice.ui.timeline.preload.i3
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f88952e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f88954g
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6e
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            kotlin.ResultKt.throwOnFailure(r7)
            wq4.mz2 r7 = r5.f298191b
            java.lang.String r7 = r7.f405266e
            if (r7 == 0) goto L41
            int r7 = r7.length()
            if (r7 != 0) goto L3f
            goto L41
        L3f:
            r7 = 0
            goto L42
        L41:
            r7 = r3
        L42:
            if (r7 == 0) goto L53
            oh5.g r5 = com.tencent.mm.plugin.brandservice.ui.timeline.preload.j3.f88962b
            oh5.n r5 = (oh5.n) r5
            java.lang.Object r5 = r5.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            goto L78
        L53:
            lh4.y r7 = r4.f()
            java.lang.String r2 = r5.f298192c
            java.lang.String[] r2 = new java.lang.String[]{r6, r2}
            java.util.List r2 = ph5.c0.i(r2)
            r0.f88951d = r6
            r0.f88954g = r3
            java.lang.String r6 = "fetch"
            java.lang.Object r7 = r7.T0(r5, r6, r2, r0)
            if (r7 != r1) goto L6e
            return r1
        L6e:
            r5 = r7
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r5 = "true"
            boolean r5 = kotlin.jvm.internal.o.b(r7, r5)
        L78:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.brandservice.ui.timeline.preload.j3.k(lh4.a, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
