package qq2;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.HandlerThread;
import android.os.SystemClock;
import bd0.o0;
import bd0.p0;
import bd0.q1;
import bd0.z0;
import bv4.n0;
import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;
import com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.smiley.s1;
import com.tencent.mm.ui.halfscreen.HalfScreenTransparentActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.vfs.w6;
import dz0.ha;
import dz0.z8;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.FlutterEngineCache;
import io.flutter.embedding.engine.plugins.PluginRegistry;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes12.dex */
public final class m implements p0 {
    @Override // bd0.p0
    public boolean a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return oj.k(context);
    }

    @Override // bd0.p0
    public void b(q1 routeInfo) {
        String str;
        String str2;
        String str3;
        kotlin.jvm.internal.o.g(routeInfo, "routeInfo");
        HashMap map = new HashMap();
        qt1.t tVar = (qt1.t) n0.c(qt1.t.class);
        if (tVar == null) {
            str = "";
        } else {
            nt1.g gVar = (nt1.g) tVar;
            if (kotlin.jvm.internal.o.b(gVar.f314586d, "")) {
                String str4 = com.tencent.mm.smiley.p0.f182850f;
                if (!w6.k(str4)) {
                    str4 = com.tencent.mm.smiley.p0.f182851g;
                }
                gVar.f314586d = str4;
            }
            str = gVar.f314586d;
        }
        map.put("SystemEmojiResPath", str);
        qt1.t tVar2 = (qt1.t) n0.c(qt1.t.class);
        if (tVar2 == null) {
            str2 = "";
        } else {
            nt1.g gVar2 = (nt1.g) tVar2;
            if (kotlin.jvm.internal.o.b(gVar2.f314587e, "")) {
                gVar2.f314587e = s1.f182888q;
            }
            str2 = gVar2.f314587e;
        }
        map.put("QQSmileyDirPath", str2);
        qt1.t tVar3 = (qt1.t) n0.c(qt1.t.class);
        if (tVar3 == null) {
            str3 = "";
        } else {
            nt1.g gVar3 = (nt1.g) tVar3;
            if (kotlin.jvm.internal.o.b(gVar3.f314588f, "")) {
                gVar3.f314588f = s1.f182887p;
            }
            str3 = gVar3.f314588f;
        }
        map.put("NewSmileyDirPath", str3);
        qt1.t tVar4 = (qt1.t) n0.c(qt1.t.class);
        map.put("EmojiPanelConfigPath", tVar4 != null ? ((nt1.g) tVar4).aa() : "");
        map.put("IsEnableInitOnIsolate", Boolean.valueOf(((qt1.t) n0.c(qt1.t.class)) == null ? true : ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_flutter_emoji_init_isolate, true)));
        map.put("IsEnableSupportEmoji", Boolean.valueOf(((qt1.t) n0.c(qt1.t.class)) != null ? ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_flutter_emoji_enable, true) : true));
        routeInfo.f14418g = map;
        if (kotlin.jvm.internal.o.b(routeInfo.f14414c, "root")) {
            HashMap initParams = routeInfo.f14418g;
            kotlin.jvm.internal.o.f(initParams, "initParams");
            initParams.put("densityScale", Float.valueOf((js4.e.g() * 1.0f) / 400));
        }
    }

    @Override // bd0.p0
    public boolean c() {
        boolean z16 = HalfScreenTransparentActivity.f195642h;
        return HalfScreenTransparentActivity.f195642h;
    }

    @Override // bd0.p0
    public Class d() {
        return MMFlutterViewActivity.class;
    }

    @Override // bd0.p0
    public void e(o0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        Set set = l.f339069a;
        HashSet hashSet = (HashSet) l.f339069a;
        hashSet.remove(callback);
        if (hashSet.isEmpty()) {
            ProcessExplicitBackgroundOwner.INSTANCE.removeLifecycleCallback(l.f339070b);
        }
    }

    @Override // bd0.p0
    public void f(o0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        Set set = l.f339069a;
        HashSet hashSet = (HashSet) l.f339069a;
        if (hashSet.isEmpty()) {
            ProcessExplicitBackgroundOwner.INSTANCE.addLifecycleCallback(l.f339070b);
        }
        hashSet.add(callback);
    }

    @Override // bd0.p0
    public HandlerThread g(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        int i16 = wd5.i.f391268b;
        return wd5.f.a(name, -2);
    }

    @Override // bd0.p0
    public Point getDisplayRealSize(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return oj.h(context);
    }

    @Override // bd0.p0
    public void h(z0 engine) {
        kotlin.jvm.internal.o.g(engine, "engine");
        rq2.x xVar = rq2.x.f348616a;
        boolean z16 = x8.f182599a;
        SystemClock.elapsedRealtime();
        eo.d0.n("dart2cpp");
        SystemClock.elapsedRealtime();
        rq2.p pVar = rq2.p.f348601a;
        FlutterEngine flutterEngine = engine.f14454b;
        PluginRegistry plugins = flutterEngine.getPlugins();
        kotlin.jvm.internal.o.f(plugins, "getPlugins(...)");
        pVar.a(plugins);
        flutterEngine.addDataReportListener(new wq2.c(flutterEngine));
        flutterEngine.getPlugins().add(new z8(engine.f14455c, engine.f14456d));
        ha haVar = new ha();
        haVar.f217210e = engine.f14457e;
        haVar.f217211f = engine.f14455c;
        flutterEngine.getPlugins().add(haVar);
        flutterEngine.setBackgroundExecutor(rq2.u.f348614d, ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_flutter_enable_surface_background_executor, false));
        FlutterEngineCache flutterEngineCache = FlutterEngineCache.getInstance();
        String str = engine.f14453a;
        flutterEngineCache.put(str, flutterEngine);
        flutterEngine.addEngineLifecycleListener(new rq2.v(str));
    }

    @Override // bd0.p0
    public Activity i() {
        WeakReference weakReferenceK = com.tencent.mm.app.x.k();
        if (weakReferenceK != null) {
            return (Activity) weakReferenceK.get();
        }
        return null;
    }
}
