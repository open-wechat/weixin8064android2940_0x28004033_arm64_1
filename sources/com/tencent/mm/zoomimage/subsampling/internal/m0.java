package com.tencent.mm.zoomimage.subsampling.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.d2;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.q2;

/* loaded from: classes14.dex */
public final class m0 {
    public wa5.e A;
    public Map B;

    /* renamed from: a, reason: collision with root package name */
    public final String f201615a;

    /* renamed from: b, reason: collision with root package name */
    public final wa5.k f201616b;

    /* renamed from: c, reason: collision with root package name */
    public final y1 f201617c;

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f201618d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f201619e;

    /* renamed from: f, reason: collision with root package name */
    public kotlinx.coroutines.x0 f201620f;

    /* renamed from: g, reason: collision with root package name */
    public v1 f201621g;

    /* renamed from: h, reason: collision with root package name */
    public v0 f201622h;

    /* renamed from: i, reason: collision with root package name */
    public final w0 f201623i;

    /* renamed from: j, reason: collision with root package name */
    public q2 f201624j;

    /* renamed from: k, reason: collision with root package name */
    public final h2 f201625k;

    /* renamed from: l, reason: collision with root package name */
    public long f201626l;

    /* renamed from: m, reason: collision with root package name */
    public long f201627m;

    /* renamed from: n, reason: collision with root package name */
    public final androidx.lifecycle.v f201628n;

    /* renamed from: o, reason: collision with root package name */
    public va5.k f201629o;

    /* renamed from: p, reason: collision with root package name */
    public int f201630p;

    /* renamed from: q, reason: collision with root package name */
    public va5.n f201631q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f201632r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f201633s;

    /* renamed from: t, reason: collision with root package name */
    public androidx.lifecycle.o f201634t;

    /* renamed from: u, reason: collision with root package name */
    public final List f201635u;

    /* renamed from: v, reason: collision with root package name */
    public va5.c f201636v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f201637w;

    /* renamed from: x, reason: collision with root package name */
    public List f201638x;

    /* renamed from: y, reason: collision with root package name */
    public List f201639y;

    /* renamed from: z, reason: collision with root package name */
    public int f201640z;

    public m0(String module, wa5.k logger, x0 x0Var, y1 zoomableBridge, di5.l onReadyChanged, di5.l onTileChanged) {
        kotlin.jvm.internal.o.g(module, "module");
        kotlin.jvm.internal.o.g(logger, "logger");
        kotlin.jvm.internal.o.g(zoomableBridge, "zoomableBridge");
        kotlin.jvm.internal.o.g(onReadyChanged, "onReadyChanged");
        kotlin.jvm.internal.o.g(onTileChanged, "onTileChanged");
        this.f201615a = module;
        this.f201616b = logger;
        this.f201617c = zoomableBridge;
        this.f201618d = onReadyChanged;
        this.f201619e = onTileChanged;
        this.f201623i = new w0();
        this.f201625k = kotlinx.coroutines.flow.q2.b(0, 0, null, 7, null);
        int i16 = wa5.g.f390239c;
        long j16 = wa5.g.f390238b;
        this.f201626l = j16;
        this.f201627m = j16;
        this.f201628n = new androidx.lifecycle.v() { // from class: com.tencent.mm.zoomimage.subsampling.internal.SubsamplingCore$stoppedLifecycleObserver$1
            @Override // androidx.lifecycle.v
            public final void onStateChanged(androidx.lifecycle.y owner, androidx.lifecycle.m mVar) throws Throwable {
                v1 v1Var;
                kotlin.jvm.internal.o.g(owner, "owner");
                kotlin.jvm.internal.o.g(mVar, "<anonymous parameter 1>");
                m0 m0Var = this.f201532d;
                m0Var.getClass();
                m0Var.f201616b.a(new j0(m0Var, owner, false));
                androidx.lifecycle.o oVar = m0Var.f201634t;
                if (oVar != null) {
                    boolean z16 = !oVar.b().a(androidx.lifecycle.n.STARTED);
                    wa5.b.d();
                    if (m0Var.f201633s != z16) {
                        m0Var.f201616b.a(new h0(m0Var, z16));
                        m0Var.f201633s = z16;
                        String str = z16 ? "stopped" : "started";
                        if (z16 && (v1Var = m0Var.f201621g) != null) {
                            v1Var.a(str);
                        }
                        m0Var.d(str);
                    }
                }
            }
        };
        this.f201630p = 39;
        this.f201631q = va5.n.f380724b;
        ph5.p0 p0Var = ph5.p0.f327427d;
        this.f201635u = p0Var;
        this.f201638x = p0Var;
        this.f201639y = p0Var;
        this.A = wa5.e.f390233e;
        this.B = ph5.q0.f327432d;
    }

    public static final String a(m0 m0Var) {
        String strA;
        va5.k kVar = m0Var.f201629o;
        return (kVar == null || (strA = kVar.a()) == null) ? "null" : strA;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0340 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void e(com.tencent.mm.zoomimage.subsampling.internal.m0 r28, wa5.e r29, float r30, int r31, int r32, java.lang.String r33, int r34, java.lang.Object r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1043
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.zoomimage.subsampling.internal.m0.e(com.tencent.mm.zoomimage.subsampling.internal.m0, wa5.e, float, int, int, java.lang.String, int, java.lang.Object):void");
    }

    public final void b(String str) {
        q2 q2Var = this.f201624j;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            ((b3) q2Var).b(d2.a("cleanTileDecoder:" + str, null));
            this.f201624j = null;
        }
        v0 v0Var = this.f201622h;
        va5.c cVar = this.f201636v;
        if (v0Var != null) {
            this.f201616b.a(new f(this, str));
            kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new g(v0Var, null), 2, null);
            this.f201622h = null;
        }
        if (cVar != null) {
            this.f201636v = null;
        }
        if (v0Var != null || cVar != null) {
            d(str);
        }
        ((ya5.b) this.f201617c).a(wa5.g.f390238b);
    }

    public final void c(String str) {
        v1 v1Var = this.f201621g;
        if (v1Var != null) {
            this.f201616b.a(new h(this, str));
            v1Var.a(str);
            this.f201621g = null;
            this.B = ph5.q0.f327432d;
            ph5.p0 p0Var = ph5.p0.f327427d;
            this.f201638x = p0Var;
            this.f201639y = p0Var;
            this.f201640z = 0;
            this.A = wa5.e.f390233e;
            d(str);
            this.f201619e.invoke(this);
        }
    }

    public final void d(String str) {
        boolean z16 = false;
        boolean z17 = this.f201636v != null;
        boolean z18 = this.f201621g != null;
        boolean z19 = this.f201622h != null;
        boolean z26 = !this.f201633s;
        if (z17 && z18 && z19 && z26) {
            z16 = true;
        }
        this.f201616b.a(new s(this, str, z16, z17, z18, z19, z26));
        this.f201637w = z16;
        this.f201618d.invoke(this);
        kotlinx.coroutines.x0 x0Var = this.f201620f;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new t(this, str, null), 3, null);
        }
    }

    public final void f(String str) {
        c(str);
        b(str);
        va5.k kVar = this.f201629o;
        long j16 = this.f201627m;
        kotlinx.coroutines.x0 x0Var = this.f201620f;
        if (kVar != null && !wa5.h.b(j16) && x0Var != null) {
            this.f201624j = kotlinx.coroutines.l.d(x0Var, null, null, new y(this, kVar, j16, str, null), 3, null);
        } else {
            this.f201616b.a(new v(this, str, kVar, j16, x0Var));
        }
    }

    public final void g(String str) {
        c(str);
        va5.k kVar = this.f201629o;
        v0 v0Var = this.f201622h;
        va5.c cVar = this.f201636v;
        long j16 = this.f201626l;
        long j17 = this.f201627m;
        wa5.k kVar2 = this.f201616b;
        if (kVar == null || v0Var == null || cVar == null || wa5.h.b(j16) || wa5.h.b(j17)) {
            kVar2.a(new z(this, str, kVar, j17, j16, v0Var));
            return;
        }
        v1 v1Var = new v1(this.f201616b, kVar, v0Var, null, this.f201623i, cVar, j17, j16, new b0(this), new c0(this), new d0(this), null);
        v1Var.f201762q = this.f201630p;
        boolean z16 = this.f201632r;
        if (v1Var.f201763r != z16) {
            v1Var.f201763r = z16;
            v1Var.d("disabledBackgroundTilesChanged");
        }
        va5.n nVar = this.f201631q;
        kotlin.jvm.internal.o.g(nVar, "<set-?>");
        v1Var.f201764s = nVar;
        List list = v1Var.f201765t;
        int iC = ph5.b1.c(ph5.d0.q(list, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            va5.i iVar = (va5.i) it.next();
            Integer numValueOf = Integer.valueOf(iVar.f380707a);
            long j18 = ((va5.m) ph5.n0.g0(iVar.f380708b)).f380716a;
            linkedHashMap.put(numValueOf, new wa5.c(wa5.d.a(((int) (j18 >> 32)) + 1, wa5.c.a(j18) + 1)));
        }
        this.B = linkedHashMap;
        kVar2.a(new a0(this, str, cVar, j16, v1Var, kVar));
        this.f201621g = v1Var;
        d(str);
    }
}
