package u75;

import android.util.SparseArray;
import java.io.IOException;
import java.util.List;

/* loaded from: classes13.dex */
public final class c4 {

    /* renamed from: a */
    public final t0 f370879a;

    /* renamed from: b */
    public final s0 f370880b;

    /* renamed from: c */
    public final a85.k f370881c;

    /* renamed from: d */
    public final d85.k f370882d;

    /* renamed from: e */
    public int f370883e;

    /* renamed from: f */
    public final kotlinx.coroutines.x0 f370884f;

    /* renamed from: g */
    public di5.a f370885g;

    /* renamed from: h */
    public final kotlinx.coroutines.x0 f370886h;

    /* renamed from: i */
    public u2 f370887i;

    /* renamed from: j */
    public final r95.c f370888j;

    /* renamed from: k */
    public boolean f370889k;

    /* renamed from: l */
    public boolean f370890l;

    /* renamed from: m */
    public final f85.m f370891m;

    /* renamed from: n */
    public final f85.l f370892n;

    /* renamed from: o */
    public final f85.j f370893o;

    /* renamed from: p */
    public final f85.j f370894p;

    /* renamed from: q */
    public final oh5.g f370895q;

    /* renamed from: r */
    public final oh5.g f370896r;

    /* renamed from: s */
    public final y75.c f370897s;

    /* renamed from: t */
    public final e85.h f370898t;

    /* renamed from: u */
    public final v f370899u;

    /* renamed from: v */
    public final oh5.g f370900v;

    /* renamed from: w */
    public final SparseArray f370901w;

    /* renamed from: x */
    public v2 f370902x;

    public c4(t0 hwCodecManager, s0 codecParamsChange, List list, a85.k exptParams) {
        kotlin.jvm.internal.o.g(hwCodecManager, "hwCodecManager");
        kotlin.jvm.internal.o.g(codecParamsChange, "codecParamsChange");
        kotlin.jvm.internal.o.g(exptParams, "exptParams");
        this.f370879a = hwCodecManager;
        this.f370880b = codecParamsChange;
        this.f370881c = exptParams;
        d85.k kVar = new d85.k();
        this.f370882d = kVar;
        kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c.plus(kotlinx.coroutines.r3.a(null, 1, null)));
        int i16 = xk5.a.f424571f;
        kotlinx.coroutines.l.d(x0VarA, null, null, new j3(this, xk5.c.d(10, xk5.d.f424575g), null), 3, null);
        this.f370884f = x0VarA;
        this.f370886h = kotlinx.coroutines.y0.a(kotlinx.coroutines.internal.b0.f293133a.plus(kotlinx.coroutines.r3.a(null, 1, null)));
        oh5.h.a(new n3(this));
        this.f370888j = new r95.c();
        this.f370891m = new f85.m();
        this.f370892n = new f85.l();
        this.f370893o = new f85.j();
        this.f370894p = new f85.j();
        oh5.i iVar = oh5.i.f319905f;
        this.f370895q = oh5.h.b(iVar, k3.f371032d);
        this.f370896r = oh5.h.b(iVar, x3.f371263d);
        y75.c cVar = new y75.c(kVar.f209103o, new z2(this));
        this.f370897s = cVar;
        e85.h hVar = new e85.h(exptParams.f1606b);
        this.f370898t = hVar;
        this.f370899u = new v(false, true, true, hwCodecManager, cVar, kVar.f209104p, hVar, list, new b4(this));
        this.f370900v = oh5.h.b(iVar, new d3(this));
        this.f370901w = new SparseArray();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean a(u75.c4 r7, int r8, l85.d r9, di5.p r10) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u75.c4.a(u75.c4, int, l85.d, di5.p):boolean");
    }

    public final void b(int i16, h85.h infoHolder) {
        kotlin.jvm.internal.o.g(infoHolder, "infoHolder");
        n85.c.f309425a.i("MicroMsg.MVR.ILinkVoIPRenderLogic", "bindRenderTarget mid " + i16 + ", holder " + infoHolder, new Object[0]);
        this.f370882d.f209104p.a(i16, infoHolder);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(int r9, e85.e r10, di5.p r11, kotlin.coroutines.Continuation r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof u75.f3
            if (r0 == 0) goto L13
            r0 = r12
            u75.f3 r0 = (u75.f3) r0
            int r1 = r0.f370949h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f370949h = r1
            goto L18
        L13:
            u75.f3 r0 = new u75.f3
            r0.<init>(r8, r12)
        L18:
            java.lang.Object r12 = r0.f370947f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f370949h
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            int r9 = r0.f370946e
            java.lang.Object r10 = r0.f370945d
            u75.c4 r10 = (u75.c4) r10
            kotlin.ResultKt.throwOnFailure(r12)
            goto L9c
        L2d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L35:
            kotlin.ResultKt.throwOnFailure(r12)
            android.util.SparseArray r12 = r8.f370901w
            java.lang.Object r12 = r12.get(r9)
            u75.w2 r12 = (u75.w2) r12
            r2 = 0
            java.lang.String r4 = "MicroMsg.MVR.ILinkVoIPRenderLogic"
            if (r12 == 0) goto L6f
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "getOesSurfaceTexture: get "
            r5.<init>(r6)
            r5.append(r9)
            java.lang.String r6 = " from cache"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.Object[] r6 = new java.lang.Object[r2]
            n85.a r7 = n85.c.f309425a
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            r7.i(r4, r5, r6)
            u75.g3 r5 = new u75.g3
            r5.<init>(r11, r12)
            android.graphics.SurfaceTexture r12 = r12.f371248a
            r12.setOnFrameAvailableListener(r5)
            if (r12 != 0) goto La5
        L6f:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r5 = "getOesSurfaceTexture: gen tex for "
            r12.<init>(r5)
            r12.append(r9)
            java.lang.String r12 = r12.toString()
            java.lang.Object[] r2 = new java.lang.Object[r2]
            n85.a r5 = n85.c.f309425a
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r5.i(r4, r12, r2)
            u75.i3 r12 = new u75.i3
            r2 = 0
            r12.<init>(r8, r11, r2)
            r0.f370945d = r8
            r0.f370946e = r9
            r0.f370949h = r3
            java.lang.Object r12 = kotlinx.coroutines.l.g(r10, r12, r0)
            if (r12 != r1) goto L9b
            return r1
        L9b:
            r10 = r8
        L9c:
            u75.w2 r12 = (u75.w2) r12
            android.util.SparseArray r10 = r10.f370901w
            r10.put(r9, r12)
            android.graphics.SurfaceTexture r12 = r12.f371248a
        La5:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: u75.c4.c(int, e85.e, di5.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(int r27, int r28, int r29, int r30, boolean r31, kotlin.coroutines.Continuation r32) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u75.c4.d(int, int, int, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void e() throws IOException {
        n85.c.f309425a.i("MicroMsg.MVR.ILinkVoIPRenderLogic", "release released " + this.f370889k, new Object[0]);
        if (this.f370889k) {
            return;
        }
        this.f370889k = true;
        kotlinx.coroutines.y0.e(this.f370884f, null, 1, null);
        r95.c cVar = this.f370888j;
        kotlinx.coroutines.l.d(cVar.f343661a, null, null, new r95.b(cVar, null), 3, null);
        SparseArray sparseArray = this.f370901w;
        sparseArray.clear();
        int size = sparseArray.size();
        if (size > 0) {
            int i16 = 0;
            while (true) {
                int i17 = i16 + 1;
                sparseArray.keyAt(i16);
                ((w2) sparseArray.valueAt(i16)).f371248a.release();
                if (i17 >= size) {
                    break;
                } else {
                    i16 = i17;
                }
            }
        }
        sparseArray.clear();
        this.f370899u.close();
        ((j) this.f370900v.getValue()).close();
        d85.k kVar = this.f370882d;
        kotlinx.coroutines.l.d((kotlinx.coroutines.x0) kVar.f209101m.getValue(), null, null, new u3(this, null), 3, null);
        kotlinx.coroutines.l.d((kotlinx.coroutines.x0) kVar.f209099h.getValue(), null, null, new v3(this, null), 3, null);
        kotlinx.coroutines.l.d(kVar.f209097f, null, null, new w3(this, null), 3, null);
        kVar.close();
        StringBuilder sb6 = new StringBuilder("ILinkVoIPRenderLogic release: close hander: ");
        a85.k kVar2 = this.f370881c;
        sb6.append(kVar2.f1607c);
        n85.c.f309425a.i("MicroMsg.MVR.ILinkVoIPRenderLogic", sb6.toString(), new Object[0]);
        if (kVar2.f1607c == 1) {
            this.f370898t.close();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(java.lang.String r5, int r6, e85.e r7, di5.p r8, kotlin.coroutines.Continuation r9) {
        /*
            r4 = this;
            boolean r0 = r9 instanceof u75.z3
            if (r0 == 0) goto L13
            r0 = r9
            u75.z3 r0 = (u75.z3) r0
            int r1 = r0.f371283h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f371283h = r1
            goto L18
        L13:
            u75.z3 r0 = new u75.z3
            r0.<init>(r4, r9)
        L18:
            java.lang.Object r9 = r0.f371281f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f371283h
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            int r6 = r0.f371280e
            java.lang.Object r5 = r0.f371279d
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4a
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r9)
            u75.a4 r9 = new u75.a4
            r9.<init>(r4, r5, r8)
            r0.f371279d = r5
            r0.f371280e = r6
            r0.f371283h = r3
            java.lang.Object r9 = r4.c(r6, r7, r9, r0)
            if (r9 != r1) goto L4a
            return r1
        L4a:
            android.graphics.SurfaceTexture r9 = (android.graphics.SurfaceTexture) r9
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "surfaceTextureScope: get "
            r7.<init>(r8)
            r7.append(r9)
            java.lang.String r8 = " for "
            r7.append(r8)
            r7.append(r6)
            java.lang.String r6 = " with tag "
            r7.append(r6)
            r7.append(r5)
            java.lang.String r5 = r7.toString()
            r6 = 0
            java.lang.Object[] r6 = new java.lang.Object[r6]
            java.lang.String r7 = "MicroMsg.MVR.ILinkVoIPRenderLogic"
            n85.a r8 = n85.c.f309425a
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            r8.i(r7, r5, r6)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: u75.c4.f(java.lang.String, int, e85.e, di5.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void g(int i16, h85.h infoHolder) {
        kotlin.jvm.internal.o.g(infoHolder, "infoHolder");
        n85.c.f309425a.i("MicroMsg.MVR.ILinkVoIPRenderLogic", "unbindRenderTarget() called with: memberId = " + i16 + ", infoHolder = " + infoHolder, new Object[0]);
        this.f370882d.f209104p.b(i16, infoHolder);
    }
}
