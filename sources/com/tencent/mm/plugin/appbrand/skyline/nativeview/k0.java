package com.tencent.mm.plugin.appbrand.skyline.nativeview;

import android.os.Bundle;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.feature.finder.live.a5;
import com.tencent.mm.feature.finder.live.b5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import gl.d4;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final k0 f83707a = new k0();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f83708b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f83709c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f83710d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public static boolean f83711e;

    public final synchronized ga1.f a(int i16) {
        return (ga1.f) f83709c.get(Integer.valueOf(i16));
    }

    public final synchronized ga1.g b(int i16) {
        return (ga1.g) f83710d.get(Integer.valueOf(i16));
    }

    public final void c() {
        HashMap map;
        if (f83711e) {
            return;
        }
        f83711e = true;
        m2.j("SkylineNativeViewManager", "init process:" + com.tencent.mm.app.z.f51272c, null);
        ((b5) ((vb5.q) bv4.n0.c(vb5.q.class))).getClass();
        m2.j("FinderLiveForSkylineService", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        ga1.h hVar = (ga1.h) bv4.n0.c(ga1.h.class);
        a5 a5Var = new a5();
        ((s0) hVar).getClass();
        m2.j("SkylineNativeViewService", "registerViewFactory viewType:FinderLive mainProcess:true process:" + com.tencent.mm.app.z.f51272c, null);
        synchronized (f83707a) {
            map = f83708b;
            map.put("FinderLive", new t(true, a5Var));
        }
        dc1.g gVar = new dc1.g();
        synchronized (this) {
            map.put("RichText", new t(false, gVar));
        }
    }

    public final void d(int i16, String params) {
        kotlin.jvm.internal.o.g(params, "params");
        synchronized (this) {
            f83709c.remove(Integer.valueOf(i16));
        }
        ga1.g gVarB = b(i16);
        if (gVarB != null) {
            gVarB.c(params);
            synchronized (this) {
                f83710d.remove(Integer.valueOf(i16));
            }
        } else {
            String str = z9.f182649a;
            Bundle bundle = new Bundle();
            bundle.putInt(d4.COL_ID, i16);
            bundle.putString("params", params);
            com.tencent.mm.ipcinvoker.d0.d(str, bundle, b0.f83693d.getClass(), c0.f83695d);
        }
    }
}
