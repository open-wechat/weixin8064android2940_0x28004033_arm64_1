package t91;

import android.util.SparseIntArray;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.jsapi.auth.j4;
import com.tencent.mm.plugin.appbrand.jsapi.auth.o2;
import com.tencent.mm.plugin.appbrand.jsapi.g6;
import com.tencent.mm.plugin.appbrand.jsapi.qb;
import com.tencent.mm.plugin.appbrand.jsapi.z0;
import com.tencent.mm.plugin.appbrand.magicbrush_frame.mb_host.MBFramePkgManagementFsIPCInitArgs;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.p4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.atomic.AtomicBoolean;
import ph5.p1;

/* loaded from: classes8.dex */
public final class x0 extends pk0.j0 {
    public static j23.k P;
    public final String A;
    public pk0.f0 B;
    public final ConcurrentHashMap C;
    public final AtomicBoolean D;
    public final ConcurrentSkipListSet E;
    public di5.a F;
    public final AtomicBoolean G;
    public final u0 H;

    /* renamed from: x */
    public final i f362721x;

    /* renamed from: y */
    public final String f362722y;

    /* renamed from: z */
    public final ICommLibReader f362723z;
    public static final s0 I = new s0(null);

    /* renamed from: J */
    public static final HashMap f362720J = new HashMap();
    public static final HashMap K = new HashMap();
    public static final HashMap L = new HashMap();
    public static final SparseIntArray M = new SparseIntArray();
    public static final HashMap N = new HashMap();
    public static final pk0.f Q = new r0();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(i host, String str, ICommLibReader wxaCommLib) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(host, "host");
        kotlin.jvm.internal.o.g(wxaCommLib, "wxaCommLib");
        this.f362721x = host;
        this.f362722y = str;
        this.f362723z = wxaCommLib;
        String str2 = "MicroMsg.MagicSclMBFrameBiz(" + hashCode() + ')';
        this.A = str2;
        this.C = new ConcurrentHashMap();
        this.D = new AtomicBoolean(false);
        this.E = new ConcurrentSkipListSet(w0.f362715d);
        this.G = new AtomicBoolean(false);
        m2.j(str2, "<init>", null);
        pk0.f fVar = Q;
        kotlin.jvm.internal.o.d(fVar);
        this.f327895r = fVar;
        P();
        this.H = new u0(this);
    }

    @Override // l23.s
    public j23.i E(String containerTag) {
        kotlin.jvm.internal.o.g(containerTag, "containerTag");
        return new t0();
    }

    @Override // pk0.j0
    public String L() {
        return "MagicWeAppMagicBrushFrame";
    }

    @Override // pk0.j0
    public void P() {
        String str;
        super.P();
        if (p4.f139359c) {
            R0();
        }
        MBBuildConfig mBBuildConfig = new MBBuildConfig(null, null, null, null, false, false, false, null, 255, null);
        mBBuildConfig.f139142v = this;
        mBBuildConfig.f139133m = true;
        HashSet hashSetB = p1.b(new u91.a(), new u91.b(), new u91.d(), new u91.c());
        ub1.b bVar = new ub1.b();
        bVar.a(o2.class, null);
        bVar.a(qb.class, null);
        bVar.a(com.tencent.mm.plugin.appbrand.jsapi.storage.p.class, null);
        bVar.a(com.tencent.mm.plugin.appbrand.jsapi.storage.v.class, null);
        bVar.a(com.tencent.mm.plugin.appbrand.jsapi.storage.j0.class, null);
        bVar.a(com.tencent.mm.plugin.appbrand.jsapi.storage.k0.class, null);
        bVar.a(com.tencent.mm.plugin.appbrand.jsapi.storage.c.class, null);
        bVar.a(com.tencent.mm.plugin.appbrand.jsapi.storage.d.class, null);
        bVar.a(com.tencent.mm.plugin.appbrand.jsapi.storage.e.class, null);
        bVar.a(com.tencent.mm.plugin.appbrand.jsapi.storage.f.class, null);
        bVar.a(com.tencent.mm.plugin.appbrand.jsapi.storage.s.class, null);
        bVar.a(com.tencent.mm.plugin.appbrand.jsapi.storage.v.class, null);
        bVar.a(com.tencent.mm.plugin.appbrand.jsapi.storage.b0.class, null);
        bVar.a(com.tencent.mm.plugin.appbrand.jsapi.storage.c0.class, null);
        bVar.a(com.tencent.mm.plugin.appbrand.jsapi.storage.h.class, null);
        bVar.a(com.tencent.mm.plugin.appbrand.jsapi.storage.i.class, null);
        bVar.a(w51.e.class, vb1.a.f380742d);
        bVar.a(w51.f.class, vb1.b.f380744d);
        bVar.a(w51.g.class, null);
        bVar.a(j4.class, null);
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : bVar.entrySet()) {
            Class cls = ((ub1.a) entry.getValue()).f371804a;
            hashSet.add(z0.class.isAssignableFrom(cls) ? new vb1.p(cls) : new vb1.n(cls));
        }
        hashSetB.addAll(hashSet);
        mBBuildConfig.a(hashSetB);
        j23.e0 e0Var = this.f327887g;
        if (e0Var == null || (str = ((p23.r0) e0Var).f323881b) == null) {
            str = "";
        }
        mBBuildConfig.f139134n = new MBFramePkgManagementFsIPCInitArgs(str, this.f362722y, this.f362723z);
        mBBuildConfig.f139128e.add(g6.class.getName());
        f0(mBBuildConfig);
        g0();
    }

    @Override // pk0.j0, j23.q
    public void R0() {
        AtomicBoolean atomicBoolean = this.D;
        ConcurrentSkipListSet concurrentSkipListSet = this.E;
        super.R0();
        m2.j(this.A, "onServiceReady", null);
        while (true) {
            try {
                if (!(!concurrentSkipListSet.isEmpty())) {
                    return;
                }
                di5.a aVar = (di5.a) concurrentSkipListSet.pollFirst();
                if (aVar != null) {
                    aVar.invoke();
                }
            } finally {
                atomicBoolean.set(true);
            }
        }
    }

    @Override // pk0.j0, j23.q
    public void S7() {
        AppUIForegroundOwner appUIForegroundOwner = AppUIForegroundOwner.INSTANCE;
        boolean zIsForeground = appUIForegroundOwner.isForeground();
        m2.j(this.A, "onConnException foreground: " + zIsForeground, null);
        super.S7();
        if (vs4.c.a()) {
            ah0.v.V(v0.f362708d);
        }
        if (!zIsForeground) {
            u0 u0Var = this.H;
            appUIForegroundOwner.removeLifecycleCallback(u0Var);
            appUIForegroundOwner.addLifecycleCallback(u0Var);
        } else {
            di5.a aVar = this.F;
            if (aVar != null) {
                aVar.invoke();
            }
        }
    }

    @Override // pk0.j0, j23.q
    public void onDestroy(int i16) {
        super.onDestroy(i16);
        this.G.set(true);
    }
}
