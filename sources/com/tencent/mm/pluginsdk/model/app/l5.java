package com.tencent.mm.pluginsdk.model.app;

import android.content.Context;
import java.util.HashMap;

@cv4.b
/* loaded from: classes7.dex */
public class l5 extends bv4.w {

    /* renamed from: d */
    public j5 f178736d = null;

    public static e aa() {
        return (e) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).aa();
    }

    public static f da() {
        ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).getClass();
        return qd3.p.fa();
    }

    public static y fa() {
        return qd3.p.ma();
    }

    public static z ga() {
        ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).getClass();
        return qd3.p.sa();
    }

    public static j5 ma() {
        rg0.j1.b().c();
        if (((l5) bv4.n0.c(l5.class)).f178736d == null) {
            ((l5) bv4.n0.c(l5.class)).f178736d = new j5();
        }
        return ((l5) bv4.n0.c(l5.class)).f178736d;
    }

    public static g0 sa() {
        return (g0) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).da();
    }

    public static d1 ya() {
        ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).getClass();
        return qd3.p.ya();
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        k5 k5Var = new k5(this);
        try {
            k5Var.run();
        } catch (Throwable th6) {
            if (!eo.h.a(20)) {
                throw th6;
            }
            k5Var.run();
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        int size;
        j5 j5Var = ((l5) bv4.n0.c(l5.class)).f178736d;
        if (j5Var != null) {
            j5Var.f178713o = 0;
        }
        synchronized (com.tencent.mm.pluginsdk.model.q2.f179120w) {
            HashMap map = com.tencent.mm.pluginsdk.model.q2.f179119v;
            size = map.size();
            map.clear();
        }
        if (com.tencent.mm.pluginsdk.model.q2.f179121x == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImportMultiVideo", "do clear remuxing job, worker is null, setCount %d", Integer.valueOf(size));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImportMultiVideo", "do clear remuxing job, setCount %d, workerJobCount %d", Integer.valueOf(size), Integer.valueOf(com.tencent.mm.pluginsdk.model.q2.f179121x.f182340a.size()));
        com.tencent.mm.pluginsdk.model.q2.f179121x.f182340a.clear();
        com.tencent.mm.pluginsdk.model.q2.f179121x = null;
    }
}
