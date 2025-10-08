package com.tencent.mm.plugin.mvvmlist;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.b0;
import androidx.lifecycle.g0;
import androidx.lifecycle.j0;
import androidx.lifecycle.m;
import androidx.lifecycle.v;
import androidx.lifecycle.y;
import androidx.recyclerview.widget.h0;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.event.pending.UIPendingEventNotifier;
import com.tencent.mm.sdk.platformtools.x3;
import di5.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.m2;
import kotlinx.coroutines.flow.q2;
import kotlinx.coroutines.flow.y0;
import oh5.f0;
import oh5.g;
import oh5.h;
import pb3.a0;
import pb3.c0;
import pb3.d;
import pb3.e0;
import pb3.j;
import pb3.k;
import pb3.k0;
import pb3.m0;
import pb3.n;
import pb3.n0;
import pb3.o0;
import pb3.p0;
import pb3.q;
import pb3.r;
import pb3.s;
import pb3.t;
import pb3.u;
import pb3.x;
import pb3.z;
import ph5.d0;
import qb3.c;
import qb3.f;
import qb3.p;
import uh5.a;
import us4.i;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\b\u0016\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u00032\u00020\u0004:\u0001\u0012BW\u0012$\u0010\b\u001a \u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\u00a2\u0006\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/plugin/mvvmlist/MvvmList;", "Lpb3/d;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/lifecycle/y;", "Landroidx/lifecycle/v;", "Lqb3/f;", "Lqb3/c;", "Lqb3/d;", "dataSource", "Lpb3/n0;", "initConfig", "lifecycleOwner", "Lus4/i;", "workerScope", "", "initDataList", "<init>", "(Lqb3/f;Lpb3/n0;Landroidx/lifecycle/y;Lus4/i;Ljava/util/List;)V", "pb3/k", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public class MvvmList<T extends d> implements y, v {

    /* renamed from: d */
    public final f f143231d;

    /* renamed from: e */
    public final n0 f143232e;

    /* renamed from: f */
    public final y f143233f;

    /* renamed from: g */
    public final i f143234g;

    /* renamed from: h */
    public final List f143235h;

    /* renamed from: i */
    public boolean f143236i;

    /* renamed from: m */
    public boolean f143237m;

    /* renamed from: n */
    public volatile int f143238n;

    /* renamed from: o */
    public final ArrayList f143239o;

    /* renamed from: p */
    public final ArrayList f143240p;

    /* renamed from: q */
    public m0 f143241q;

    /* renamed from: r */
    public final j0 f143242r;

    /* renamed from: s */
    public final h2 f143243s;

    /* renamed from: t */
    public final long f143244t;

    /* renamed from: u */
    public final g0 f143245u;

    /* renamed from: v */
    public final m2 f143246v;

    /* renamed from: w */
    public final AtomicInteger f143247w;

    /* renamed from: x */
    public final g f143248x;

    /* renamed from: y */
    public final g f143249y;

    /* renamed from: z */
    public final g f143250z;

    public MvvmList(f dataSource, n0 initConfig, y lifecycleOwner, i workerScope, List<? extends T> initDataList) {
        o.g(dataSource, "dataSource");
        o.g(initConfig, "initConfig");
        o.g(lifecycleOwner, "lifecycleOwner");
        o.g(workerScope, "workerScope");
        o.g(initDataList, "initDataList");
        this.f143231d = dataSource;
        this.f143232e = initConfig;
        this.f143233f = lifecycleOwner;
        this.f143234g = workerScope;
        this.f143235h = initDataList;
        this.f143236i = true;
        this.f143239o = new ArrayList(initDataList);
        this.f143240p = new ArrayList();
        j0 j0Var = new j0();
        this.f143242r = j0Var;
        h2 h2VarB = q2.b(initConfig.f326463e, 0, null, 6, null);
        this.f143243s = h2VarB;
        this.f143244t = 100L;
        this.f143245u = j0Var;
        this.f143246v = h2VarB;
        this.f143247w = new AtomicInteger(0);
        this.f143248x = h.a(new q(this));
        this.f143249y = h.a(new r(this));
        this.f143250z = h.a(new t(this));
        lifecycleOwner.getLifecycle().a(this);
        if (!initDataList.isEmpty()) {
            i.d(workerScope, null, new pb3.h(this, null), 1, null);
            if (initConfig.a()) {
                a(k.f326438m, initConfig);
            } else {
                i.c(workerScope, null, new pb3.i(this, null), 1, null);
            }
        } else {
            a(k.f326438m, initConfig);
        }
        ah0.v.V(new j(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object B(com.tencent.mm.plugin.mvvmlist.MvvmList r6, pb3.n0 r7, kotlin.coroutines.Continuation r8) {
        /*
            boolean r0 = r8 instanceof pb3.l0
            if (r0 == 0) goto L13
            r0 = r8
            pb3.l0 r0 = (pb3.l0) r0
            int r1 = r0.f326450g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f326450g = r1
            goto L18
        L13:
            pb3.l0 r0 = new pb3.l0
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f326448e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f326450g
            r3 = 0
            java.lang.String r4 = "submitRefreshAll"
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 != r5) goto L2f
            java.lang.Object r6 = r0.f326447d
            com.tencent.mm.plugin.mvvmlist.MvvmList r6 = (com.tencent.mm.plugin.mvvmlist.MvvmList) r6
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L58
            goto L65
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.String r8 = r6.c()
            com.tencent.mm.sdk.platformtools.m2.j(r8, r4, r3)
            boolean r8 = r6.f143237m
            if (r8 != 0) goto L65
            pb3.k r8 = pb3.k.f326436h     // Catch: java.lang.Exception -> L58
            kotlinx.coroutines.q2 r7 = r6.a(r8, r7)     // Catch: java.lang.Exception -> L58
            r0.f326447d = r6     // Catch: java.lang.Exception -> L58
            r0.f326450g = r5     // Catch: java.lang.Exception -> L58
            kotlinx.coroutines.b3 r7 = (kotlinx.coroutines.b3) r7     // Catch: java.lang.Exception -> L58
            java.lang.Object r7 = r7.S(r0)     // Catch: java.lang.Exception -> L58
            if (r7 != r1) goto L65
            return r1
        L58:
            r7 = move-exception
            java.lang.String r8 = r6.c()
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r1 = "error"
            com.tencent.mm.sdk.platformtools.m2.n(r8, r7, r1, r0)
        L65:
            java.lang.String r6 = r6.c()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r4, r3)
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mvvmlist.MvvmList.B(com.tencent.mm.plugin.mvvmlist.MvvmList, pb3.n0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Object i(MvvmList mvvmList, int i16, Object obj, int i17, l lVar, Continuation continuation, int i18, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postLoadMoreTask");
        }
        Object obj3 = (i18 & 2) != 0 ? null : obj;
        if ((i18 & 4) != 0) {
            i17 = mvvmList.f143232e.f326460b;
        }
        return mvvmList.h(i16, obj3, i17, (i18 & 8) != 0 ? null : lVar, continuation);
    }

    public static /* synthetic */ void l(MvvmList mvvmList, k kVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: submitChange");
        }
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        mvvmList.k(kVar, z16);
    }

    public static /* synthetic */ void o(MvvmList mvvmList, List list, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: submitInsert");
        }
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        mvvmList.m(list, z16);
    }

    public static /* synthetic */ void p(MvvmList mvvmList, d dVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: submitInsert");
        }
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        mvvmList.n(dVar, z16);
    }

    public static void q(MvvmList mvvmList, n0 config, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: submitRefreshAll");
        }
        if ((i16 & 1) != 0) {
            config = mvvmList.f143232e;
        }
        mvvmList.getClass();
        o.g(config, "config");
        com.tencent.mm.sdk.platformtools.m2.j(mvvmList.c(), "submitRefreshAll", null);
        i.d(mvvmList.f143234g, null, new c0(mvvmList, config, null), 1, null);
    }

    public static /* synthetic */ void v(MvvmList mvvmList, List list, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: submitReset");
        }
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        mvvmList.u(list, z16);
    }

    public static /* synthetic */ void z(MvvmList mvvmList, d dVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: submitUpdate");
        }
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        mvvmList.y(dVar, z16);
    }

    public final Object A(int i16, l lVar, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        i.d(this.f143234g, null, new k0(i16, this, lVar, rVar, null), 1, null);
        Object objI = rVar.i();
        a aVar = a.f373049d;
        return objI;
    }

    public final kotlinx.coroutines.q2 a(k kVar, n0 n0Var) {
        return i.d(this.f143234g, null, new n(this, kVar, this.f143247w.incrementAndGet(), n0Var, null), 1, null);
    }

    public final b0 b() {
        return (b0) ((oh5.n) this.f143250z).getValue();
    }

    public String c() {
        return "MicroMsg.Mvvm.MvvmList";
    }

    public final void d(l callback) {
        o.g(callback, "callback");
        i.d(this.f143234g, null, new s(this, callback, null), 1, null);
    }

    public List e(List snapshotList) {
        o.g(snapshotList, "snapshotList");
        ph5.g0.s(snapshotList);
        ArrayList arrayList = new ArrayList(d0.q(snapshotList, 10));
        Iterator it = snapshotList.iterator();
        while (it.hasNext()) {
            Object objF0 = ((d) it.next()).F0();
            o.e(objF0, "null cannot be cast to non-null type T of com.tencent.mm.plugin.mvvmlist.MvvmList.handleSnapshotList$lambda$2");
            arrayList.add((d) objF0);
        }
        return arrayList;
    }

    public final kotlinx.coroutines.q2 f(Object obj, int i16) {
        if (this.f143232e.a()) {
            com.tencent.mm.sdk.platformtools.m2.j(c(), "auto load mode", null);
            return null;
        }
        return i.d(this.f143234g, null, new u(this, obj, i16, null), 1, null);
    }

    public final void g(qb3.o oVar, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mvvm.MvvmList", "postLiveStatData loadState:" + oVar.f335231a + " source:" + i16, null);
        this.f143242r.postValue(oVar);
        i.d(this.f143234g, null, new pb3.y(this, oVar, null), 1, null);
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return b();
    }

    public final Object h(int i16, Object obj, int i17, l lVar, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j(c(), "postLoadMoreTask " + this.f143236i + ' ' + i16, null);
        boolean z16 = this.f143236i;
        f0 f0Var = f0.f319900a;
        if (z16) {
            j(true);
            g(new qb3.o(p.f335234e, null), 1);
            Object objA = ((y0) kotlinx.coroutines.flow.l.q(this.f143231d.a(this.f143234g, new c(i16, this.f143240p.size(), i17, obj)), 1)).a(new z(this, lVar), continuation);
            if (objA == a.f373049d) {
                return objA;
            }
        }
        return f0Var;
    }

    public final void j(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(c(), "updateLoadingDataState:" + z16, null);
        this.f143237m = z16;
    }

    public final void k(k kVar, boolean z16) {
        int i16;
        int i17;
        com.tencent.mm.sdk.platformtools.m2.j(c(), "submitChange type:" + kVar + " pending:" + z16, null);
        long jA = fp.d.a();
        List listE = e(this.f143240p);
        long jA2 = fp.d.a();
        ArrayList arrayList = new ArrayList();
        synchronized (this.f143239o) {
            arrayList.addAll(this.f143239o);
            i16 = this.f143238n;
        }
        long jA3 = fp.d.a();
        androidx.recyclerview.widget.c0 c0VarA = h0.a(new pb3.g(arrayList, listE), true);
        p0 p0Var = new p0();
        c0VarA.a(p0Var);
        if (this.f143232e.c() && x3.e()) {
            i17 = i16;
            w(new o0(listE, i16, p0Var.f326472a, ph5.b0.c(kVar), 0, 16, null));
        } else {
            i17 = i16;
            ((UIPendingEventNotifier) this.f143249y.getValue()).a(new o0(listE, i17, p0Var.f326472a, ph5.b0.c(kVar), 0, 16, null), z16);
        }
        com.tencent.mm.sdk.platformtools.m2.j(c(), "check snapshot diff step1:" + (jA2 - jA) + " step2:" + (jA3 - jA2) + " step3:" + (fp.d.a() - jA2) + " dataListVersion:" + i17, null);
    }

    public final void m(List itemList, boolean z16) {
        o.g(itemList, "itemList");
        com.tencent.mm.sdk.platformtools.m2.j(c(), "submitInsert: " + itemList.size() + " allowDuplicated:" + z16, null);
        i.d(this.f143234g, null, new pb3.b0(itemList, this, z16, null), 1, null);
    }

    public final void n(d item, boolean z16) {
        o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j(c(), "submitInsert: " + item.v() + " allowDuplicated:" + z16, null);
        i.d(this.f143234g, null, new a0(z16, this, item, null), 1, null);
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(y source, m event) {
        o.g(source, "source");
        o.g(event, "event");
        if (event == m.ON_DESTROY) {
            i.d(this.f143234g, null, new x(this, null), 1, null);
        }
    }

    public final void r(String uniqueId) {
        o.g(uniqueId, "uniqueId");
        com.tencent.mm.sdk.platformtools.m2.j(c(), "submitRemove: uniqueId = ".concat(uniqueId), null);
        i.d(this.f143234g, null, new pb3.d0(this, uniqueId, null), 1, null);
    }

    public final void s(List uniqueIdList) {
        o.g(uniqueIdList, "uniqueIdList");
        com.tencent.mm.sdk.platformtools.m2.j(c(), "submitRemove: uniqueIdList = " + uniqueIdList.size(), null);
        i.d(this.f143234g, null, new e0(this, uniqueIdList, null), 1, null);
    }

    public final void t(d item) {
        o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j(c(), "submitRemove: " + item.v(), null);
        i.d(this.f143234g, null, new pb3.f0(this, item, null), 1, null);
    }

    public final void u(List itemList, boolean z16) {
        o.g(itemList, "itemList");
        com.tencent.mm.sdk.platformtools.m2.j(c(), "submitReset: " + itemList.size(), null);
        if (!z16) {
            i.d(this.f143234g, null, new pb3.g0(this, itemList, null), 1, null);
        } else {
            ArrayList arrayList = this.f143240p;
            arrayList.clear();
            arrayList.addAll(itemList);
            k(k.f326435g, false);
        }
    }

    public final void w(o0 o0Var) {
        String strC = c();
        StringBuilder sb6 = new StringBuilder("submitUIChange callback:");
        m0 m0Var = this.f143241q;
        sb6.append(m0Var != null ? Integer.valueOf(m0Var.hashCode()) : null);
        sb6.append(" eventVersion:");
        sb6.append(o0Var.f326470e);
        sb6.append(" compareDataListVersion:");
        sb6.append(o0Var.f326467b);
        sb6.append(" currentDataListVersion:");
        sb6.append(this.f143238n);
        com.tencent.mm.sdk.platformtools.m2.j(strC, sb6.toString(), null);
        if (this.f143238n > o0Var.f326467b) {
            return;
        }
        synchronized (this.f143239o) {
            this.f143239o.clear();
            this.f143239o.addAll(o0Var.f326466a);
            this.f143238n++;
        }
        m0 m0Var2 = this.f143241q;
        if (m0Var2 != null) {
            m0Var2.i(o0Var);
        }
        g(new qb3.o(p.f335235f, null), 0);
    }

    public final void x(l handler) {
        o.g(handler, "handler");
        i.d(this.f143234g, null, new pb3.j0(handler, this, null), 1, null);
    }

    public final void y(d item, boolean z16) {
        o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j(c(), "submitUpdate: " + item.v() + " notFoundInsert:" + z16, null);
        i.d(this.f143234g, null, new pb3.h0(this, item, z16, null), 1, null);
    }

    public /* synthetic */ MvvmList(f fVar, n0 n0Var, y yVar, i iVar, List list, int i16, kotlin.jvm.internal.i iVar2) {
        i lifecycleScope;
        if ((i16 & 8) != 0) {
            lifecycleScope = new LifecycleScope("MvvmList.LifecycleScope_" + System.currentTimeMillis(), yVar, 0, 4, null);
        } else {
            lifecycleScope = iVar;
        }
        this(fVar, n0Var, yVar, lifecycleScope, (i16 & 16) != 0 ? ph5.p0.f327427d : list);
    }
}
