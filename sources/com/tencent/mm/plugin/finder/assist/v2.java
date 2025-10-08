package com.tencent.mm.plugin.finder.assist;

import android.os.SystemClock;
import com.tencent.mm.autogen.events.HomeUITabChangeEvent;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.oh;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import nt0.kc;

/* loaded from: classes9.dex */
public final class v2 {

    /* renamed from: b, reason: collision with root package name */
    public static long f97122b;

    /* renamed from: d, reason: collision with root package name */
    public static int f97124d;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f97125e;

    /* renamed from: f, reason: collision with root package name */
    public static long f97126f;

    /* renamed from: a, reason: collision with root package name */
    public static final v2 f97121a = new v2();

    /* renamed from: c, reason: collision with root package name */
    public static final Object f97123c = new Object();

    static {
        com.tencent.mm.sdk.platformtools.r4 r4VarG = com.tencent.mm.sdk.platformtools.r4.G();
        a20 a20Var = a20.f118939a;
        r4VarG.putString("finder_vfs_storage_config", (String) ((o32.g) ((oh5.n) a20.f119053h8).getValue()).p());
        r4VarG.putLong("finder_vfs_storage_first_page_config", (((Number) ((o32.g) ((oh5.n) a20.f119195r1).getValue()).p()).intValue() + 86400) * 1000);
        r4VarG.putString("finder_live_vfs_storage_config", (String) ((o32.g) ((oh5.n) x52.c2.G).getValue()).p());
        r4VarG.putString("finder_live_replay_vfs_storage_config", (String) ((o32.g) ((oh5.n) x52.c2.H).getValue()).p());
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        new IListener<HomeUITabChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.assist.FinderFolderClearManager$1

            /* renamed from: d, reason: collision with root package name */
            public int f96491d = -1;

            {
                this.__eventId = -1095690568;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                HomeUITabChangeEvent event = (HomeUITabChangeEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                oh ohVar = event.f51785g;
                if (ohVar.f213766a != 2 && this.f96491d == 2 && v2.f97125e && v2.f97124d <= 0) {
                    v2 v2Var = v2.f97121a;
                    ah0.v.J(null, t2.f97071d);
                    v2.f97125e = false;
                }
                this.f96491d = ohVar.f213766a;
                return false;
            }
        }.alive();
    }

    public final void a() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFolderClearManager", "dumpAndMark", null);
        long jA = kc.a();
        if (jA - f97122b < a20.f118939a.u()) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        f97122b = jA;
        ArrayList arrayList = new ArrayList();
        j9 j9Var = j9.f96800a;
        for (r2 r2Var : j9.f96816q) {
            oh5.l lVarA = r2Var.a(false);
            ((Number) lVarA.f319907d).intValue();
            long jLongValue = ((Number) lVarA.f319908e).longValue();
            if (r2Var.f97033d && jLongValue > r2Var.f97032c) {
                synchronized (f97123c) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFolderClearManager", "mark: size " + jLongValue + ", name " + r2Var.f97031b + ", path " + r2Var.f97030a, null);
                    com.tencent.mm.sdk.platformtools.r4 r4VarG = com.tencent.mm.sdk.platformtools.r4.G();
                    Set stringSet = r4VarG.getStringSet("FINDER_MARK_DEL_FOLDERS", new HashSet());
                    kotlin.jvm.internal.o.d(stringSet);
                    stringSet.add(r2Var.f97030a);
                    r4VarG.putStringSet("FINDER_MARK_DEL_FOLDERS", stringSet);
                }
            }
            if (r2Var.f97034e > 0) {
                arrayList.add(new oh5.l(Long.valueOf(jLongValue), r2Var));
            }
        }
        if (arrayList.size() > 1) {
            ph5.g0.t(arrayList, new u2());
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.B(1267L, 3L, 1L);
        g0Var.B(1267L, 4L, jElapsedRealtime2);
        w00.e eVar = (w00.e) bv4.n0.c(w00.e.class);
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Long.valueOf(((Number) ((oh5.l) it.next()).f319907d).longValue()));
        }
        ((rj2.p) eVar).getClass();
        String strT = wk5.n0.T(wk5.n0.W(arrayList2.toString(), "]"), "[");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderStat", "report 18896: ".concat(strT), null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(18896, strT);
    }
}
