package gf3;

import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.autogen.events.OnlineVideoEvent;
import com.tencent.mm.plugin.priority.model.precheck.downloader.C2CMsgPreDownloader$onlineVideoListener$1;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import gl.l1;
import java.util.List;
import lt4.d0;
import lt4.h0;
import lt4.u;
import nt0.kc;
import ph5.c0;
import we3.n;

/* loaded from: classes7.dex */
public final class j implements hf3.l {

    /* renamed from: a */
    public hf3.i f238013a;

    /* renamed from: b */
    public long f238014b;

    /* renamed from: d */
    public boolean f238016d;

    /* renamed from: c */
    public final kotlinx.coroutines.sync.d f238015c = kotlinx.coroutines.sync.l.a(false, 1, null);

    /* renamed from: e */
    public long f238017e = -1;

    /* renamed from: f */
    public int f238018f = -1;

    /* renamed from: g */
    public final oh5.g f238019g = oh5.h.a(i.f238012d);

    /* renamed from: h */
    public final oh5.g f238020h = oh5.h.a(e.f237996d);

    /* renamed from: i */
    public final C2CMsgPreDownloader$onlineVideoListener$1 f238021i = new IListener<OnlineVideoEvent>((we3.n) n0.c(we3.n.class)) { // from class: com.tencent.mm.plugin.priority.model.precheck.downloader.C2CMsgPreDownloader$onlineVideoListener$1
        public C2CMsgPreDownloader$onlineVideoListener$1(n nVar) {
            super(nVar);
            this.__eventId = -2133747774;
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x00a5  */
        @Override // com.tencent.mm.sdk.event.IListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean callback(com.tencent.mm.sdk.event.IEvent r24) {
            /*
                r23 = this;
                r0 = r24
                com.tencent.mm.autogen.events.OnlineVideoEvent r0 = (com.tencent.mm.autogen.events.OnlineVideoEvent) r0
                java.lang.String r1 = "event"
                kotlin.jvm.internal.o.g(r0, r1)
                r1 = 2
                hf3.i[] r2 = new hf3.i[r1]
                r3 = r23
                gf3.j r4 = r3.f144387d
                hf3.i r5 = r4.f238013a
                r6 = 0
                r2[r6] = r5
                gf3.q r4 = r4.f()
                hf3.i r4 = r4.f238054c
                r5 = 1
                r2[r5] = r4
                java.util.List r2 = ph5.c0.i(r2)
                java.util.Iterator r2 = r2.iterator()
            L26:
                boolean r4 = r2.hasNext()
                if (r4 == 0) goto Lb3
                java.lang.Object r4 = r2.next()
                hf3.i r4 = (hf3.i) r4
                if (r4 == 0) goto La5
                boolean r7 = r4 instanceof hf3.k
                if (r7 == 0) goto La5
                dl.jn r7 = r0.f51936g
                int r8 = r7.f213290a
                r9 = 6
                if (r8 != r9) goto La5
                hf3.k r4 = (hf3.k) r4
                java.lang.String r7 = r7.f213292c
                java.lang.String r8 = "mediaId"
                kotlin.jvm.internal.o.f(r7, r8)
                java.lang.String r8 = r4.f261277i
                boolean r7 = kotlin.jvm.internal.o.b(r7, r8)
                if (r7 == 0) goto La5
                java.lang.Class<jp1.s> r7 = jp1.s.class
                bv4.m r7 = bv4.n0.c(r7)
                jp1.s r7 = (jp1.s) r7
                long r11 = r4.f261273f
                jf3.a r8 = r4.f261272e
                java.lang.String r13 = r8.F0()
                java.lang.String r9 = "getFromUser(...)"
                kotlin.jvm.internal.o.f(r13, r9)
                int r9 = r8.D0()
                long r14 = (long) r9
                int r9 = r8.O0()
                long r9 = (long) r9
                int r1 = r8.E0()
                long r5 = (long) r1
                long r20 = r8.getCreateTime()
                r8 = r7
                bf3.e r8 = (bf3.e) r8
                r16 = 3
                r18 = r9
                r9 = r16
                r16 = r18
                r18 = r5
                r8.ga(r9, r11, r13, r14, r16, r18, r20)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r5 = "c2c pre download video task find in storage, msgSvrId:"
                r1.<init>(r5)
                long r5 = r4.f261273f
                r1.append(r5)
                java.lang.String r1 = r1.toString()
                java.lang.String r5 = "MicroMsg.C2CVideoMsgTask"
                r6 = 0
                com.tencent.mm.sdk.platformtools.m2.j(r5, r1, r6)
                r1 = 1
                r5 = 2
                r7 = 0
                hf3.i.e(r4, r1, r7, r5, r6)
                goto Lab
            La5:
                r7 = r6
                r22 = r5
                r5 = r1
                r1 = r22
            Lab:
                r6 = r7
                r22 = r5
                r5 = r1
                r1 = r22
                goto L26
            Lb3:
                r7 = r6
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.priority.model.precheck.downloader.C2CMsgPreDownloader$onlineVideoListener$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:30:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(gf3.j r4, kotlin.coroutines.Continuation r5) {
        /*
            r4.getClass()
            boolean r0 = r5 instanceof gf3.a
            if (r0 == 0) goto L16
            r0 = r5
            gf3.a r0 = (gf3.a) r0
            int r1 = r0.f237981g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f237981g = r1
            goto L1b
        L16:
            gf3.a r0 = new gf3.a
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r5 = r0.f237979e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f237981g
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.f237978d
            gf3.j r4 = (gf3.j) r4
            kotlin.ResultKt.throwOnFailure(r5)
            goto L4c
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            hf3.i r5 = r4.f238013a
            if (r5 == 0) goto L41
            r2 = 6
            r5.a(r2)
        L41:
            r0.f237978d = r4
            r0.f237981g = r3
            java.lang.Object r5 = r4.e(r0)
            if (r5 != r1) goto L4c
            goto L64
        L4c:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "cancel now pre download task, task:"
            r5.<init>(r0)
            hf3.i r4 = r4.f238013a
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r5 = 0
            java.lang.String r0 = "MicroMsg.C2CMsgPreDownloader"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r4, r5)
            oh5.f0 r1 = oh5.f0.f319900a
        L64:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: gf3.j.a(gf3.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0016  */
    /* JADX WARN: Type inference failed for: r5v5, types: [kotlinx.coroutines.sync.d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(gf3.j r5, kotlin.coroutines.Continuation r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof gf3.c
            if (r0 == 0) goto L16
            r0 = r6
            gf3.c r0 = (gf3.c) r0
            int r1 = r0.f237991h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f237991h = r1
            goto L1b
        L16:
            gf3.c r0 = new gf3.c
            r0.<init>(r5, r6)
        L1b:
            java.lang.Object r6 = r0.f237989f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f237991h
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 != r4) goto L35
            java.lang.Object r5 = r0.f237988e
            kotlinx.coroutines.sync.d r5 = (kotlinx.coroutines.sync.d) r5
            java.lang.Object r0 = r0.f237987d
            gf3.j r0 = (gf3.j) r0
            kotlin.ResultKt.throwOnFailure(r6)
            r6 = r5
            r5 = r0
            goto L51
        L35:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3d:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.sync.d r6 = r5.f238015c
            r0.f237987d = r5
            r0.f237988e = r6
            r0.f237991h = r4
            kotlinx.coroutines.sync.k r6 = (kotlinx.coroutines.sync.k) r6
            java.lang.Object r0 = r6.b(r3, r0)
            if (r0 != r1) goto L51
            goto L62
        L51:
            boolean r0 = r5.f238016d     // Catch: java.lang.Throwable -> L63
            if (r0 == 0) goto L56
            goto L59
        L56:
            r5.f238016d = r4     // Catch: java.lang.Throwable -> L63
            r4 = 0
        L59:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Throwable -> L63
            kotlinx.coroutines.sync.k r6 = (kotlinx.coroutines.sync.k) r6
            r6.d(r3)
        L62:
            return r1
        L63:
            r5 = move-exception
            kotlinx.coroutines.sync.k r6 = (kotlinx.coroutines.sync.k) r6
            r6.d(r3)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: gf3.j.b(gf3.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0016  */
    /* JADX WARN: Type inference failed for: r5v5, types: [kotlinx.coroutines.sync.d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(gf3.j r5, hf3.i r6, kotlin.coroutines.Continuation r7) {
        /*
            r5.getClass()
            boolean r0 = r7 instanceof gf3.f
            if (r0 == 0) goto L16
            r0 = r7
            gf3.f r0 = (gf3.f) r0
            int r1 = r0.f238002i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f238002i = r1
            goto L1b
        L16:
            gf3.f r0 = new gf3.f
            r0.<init>(r5, r7)
        L1b:
            java.lang.Object r7 = r0.f238000g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f238002i
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 != r4) goto L39
            java.lang.Object r5 = r0.f237999f
            kotlinx.coroutines.sync.d r5 = (kotlinx.coroutines.sync.d) r5
            java.lang.Object r6 = r0.f237998e
            hf3.i r6 = (hf3.i) r6
            java.lang.Object r0 = r0.f237997d
            gf3.j r0 = (gf3.j) r0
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
            kotlinx.coroutines.sync.d r7 = r5.f238015c
            r0.f237997d = r5
            r0.f237998e = r6
            r0.f237999f = r7
            r0.f238002i = r4
            kotlinx.coroutines.sync.k r7 = (kotlinx.coroutines.sync.k) r7
            java.lang.Object r0 = r7.b(r3, r0)
            if (r0 != r1) goto L57
            goto L60
        L57:
            r5.f238013a = r6     // Catch: java.lang.Throwable -> L61
            kotlinx.coroutines.sync.k r7 = (kotlinx.coroutines.sync.k) r7
            r7.d(r3)
            oh5.f0 r1 = oh5.f0.f319900a
        L60:
            return r1
        L61:
            r5 = move-exception
            kotlinx.coroutines.sync.k r7 = (kotlinx.coroutines.sync.k) r7
            r7.d(r3)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: gf3.j.c(gf3.j, hf3.i, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void d(long j16, int i16, long j17) {
        m2.j("MicroMsg.C2CMsgPreDownloader", "c2c pre download: try cancel msgId:" + j16 + ", msgType:" + i16, null);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j17);
        sb6.append('_');
        sb6.append(i16);
        String string = sb6.toString();
        we3.n nVar = (we3.n) n0.c(we3.n.class);
        nVar.requireAccountInitialized();
        nVar.A.P3(string, 5);
        hf3.i iVar = this.f238013a;
        if (iVar != null) {
            jf3.a aVar = iVar.f261272e;
            if (aVar.getMsgId() == j16 && aVar.K0() == i16) {
                hf3.a.b(iVar, 0, 1, null);
            }
        }
        q qVarF = f();
        LifecycleScope scope = (LifecycleScope) ((oh5.n) this.f238020h).getValue();
        qVarF.getClass();
        kotlin.jvm.internal.o.g(scope, "scope");
        hf3.i iVar2 = qVarF.f238054c;
        if (iVar2 != null && kotlin.jvm.internal.o.b(iVar2.f261272e.J0(), string)) {
            hf3.a.b(iVar2, 0, 1, null);
        }
        us4.i.d(scope, null, new l(qVarF, string, null), 1, null);
        this.f238017e = j16;
        this.f238018f = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof gf3.b
            if (r0 == 0) goto L13
            r0 = r6
            gf3.b r0 = (gf3.b) r0
            int r1 = r0.f237986h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f237986h = r1
            goto L18
        L13:
            gf3.b r0 = new gf3.b
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f237984f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f237986h
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r1 = r0.f237983e
            kotlinx.coroutines.sync.d r1 = (kotlinx.coroutines.sync.d) r1
            java.lang.Object r0 = r0.f237982d
            gf3.j r0 = (gf3.j) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4e
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L38:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.sync.d r6 = r5.f238015c
            r0.f237982d = r5
            r0.f237983e = r6
            r0.f237986h = r3
            kotlinx.coroutines.sync.k r6 = (kotlinx.coroutines.sync.k) r6
            java.lang.Object r0 = r6.b(r4, r0)
            if (r0 != r1) goto L4c
            return r1
        L4c:
            r0 = r5
            r1 = r6
        L4e:
            r6 = 0
            r0.f238016d = r6     // Catch: java.lang.Throwable -> L5b
            r0.f238013a = r4     // Catch: java.lang.Throwable -> L5b
            kotlinx.coroutines.sync.k r1 = (kotlinx.coroutines.sync.k) r1
            r1.d(r4)
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        L5b:
            r6 = move-exception
            kotlinx.coroutines.sync.k r1 = (kotlinx.coroutines.sync.k) r1
            r1.d(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: gf3.j.e(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final q f() {
        return (q) ((oh5.n) this.f238019g).getValue();
    }

    public final void g() {
        if (!w4.z(a3.f181960a)) {
            m2.s("MicroMsg.C2CMsgPreDownloader", "pre download now task find start, is not wifi", null);
            return;
        }
        we3.n nVar = (we3.n) n0.c(we3.n.class);
        nVar.requireAccountInitialized();
        jf3.b bVar = nVar.A;
        bVar.getClass();
        long jC = kc.c() - 300000;
        lt4.a aVar = l1.C;
        h0 h0VarN = aVar.n(Long.valueOf(jC));
        lt4.a aVar2 = l1.f250690y;
        u uVar = (u) h0VarN.d(aVar2.k(c0.i(1, 2)));
        uVar.f(l1.B.i(1));
        uVar.f(l1.A.q(0));
        List listI = c0.i(aVar2.u(), aVar.v());
        d0 d0VarI = l1.f250686u.i();
        d0VarI.f300464c = "MicroMsg.C2CPreDownloadStorage";
        d0VarI.f300465d = uVar;
        d0VarI.f300467f = listI;
        jf3.a aVar3 = (jf3.a) d0VarI.a().o(bVar.f182664g.L2(), jf3.a.class);
        if (aVar3 != null) {
            m2.j("MicroMsg.C2CMsgPreDownloader", "pre download test, item status:" + aVar3.P0() + ", svrId" + aVar3.J0(), null);
            String strJ0 = aVar3.J0();
            kotlin.jvm.internal.o.f(strJ0, "getMsgItemId(...)");
            us4.i.d((LifecycleScope) ((oh5.n) this.f238020h).getValue(), null, new g(strJ0, this, null), 1, null);
        }
    }

    public final void h(boolean z16) {
        StringBuilder sb6 = new StringBuilder("try start pre download, quota:");
        sb6.append(CdnLogic.queryAvailableQuota()[0]);
        sb6.append(", downloadingTask:");
        hf3.i iVar = this.f238013a;
        sb6.append(iVar != null ? Long.valueOf(iVar.f261273f) : null);
        m2.j("MicroMsg.C2CMsgPreDownloader", sb6.toString(), null);
        us4.i.d((LifecycleScope) ((oh5.n) this.f238020h).getValue(), null, new h(this, z16, null), 1, null);
    }
}
