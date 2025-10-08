package jy;

import android.app.Activity;
import android.content.Context;
import bd0.t;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObject;
import di5.l;
import et1.m;
import et1.p;
import et1.q;
import et1.r;
import gf5.f6;
import gf5.g6;
import gf5.x5;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.FlutterEngineCache;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.PluginRegistry;
import kotlin.jvm.internal.o;
import urgen.ur_E2DE.UR_49D9;

/* loaded from: classes12.dex */
public final class a extends BaseObject implements r {

    /* renamed from: d */
    public final b f284617d;

    public a(b router) {
        o.g(router, "router");
        this.f284617d = router;
    }

    @Override // et1.r
    public void W0(x5 jumpInfo, p pVar, g6 preloadConfig, l lVar) {
        o.g(jumpInfo, "jumpInfo");
        o.g(preloadConfig, "preloadConfig");
        c cVar = new c();
        b bVar = this.f284617d;
        String str = bVar.f284618a;
        o.g(str, "<set-?>");
        cVar.f284620a = str;
        cVar.f284621b = "preload";
        cVar.f284622c = jumpInfo;
        cVar.f284623d = lVar;
        bVar.c(g0(pVar), jumpInfo, preloadConfig, cVar);
    }

    public final np.a g0(p pVar) {
        np.a aVar;
        String strUR_B5EC;
        PluginRegistry plugins;
        if (pVar != null) {
            aVar = hy.b.b(pVar);
        } else {
            Context context = a3.f181960a;
            o.f(context, "getContext(...)");
            aVar = new np.a(context);
        }
        if (pVar != null) {
            q qVar = (q) pVar;
            et1.l lVarG0 = qVar.g0();
            if ((lVarG0 != null ? ((m) lVarG0).g0() : null) == f6.EcsOpenPlatform_Flutter) {
                et1.l lVarG02 = qVar.g0();
                if (lVarG02 != null) {
                    m mVar = (m) lVarG02;
                    synchronized (mVar) {
                        if (mVar.f223826d[1]) {
                            strUR_B5EC = mVar.f223828f;
                        } else {
                            strUR_B5EC = UR_49D9.UR_B5EC(mVar.getCppPointer());
                            synchronized (mVar) {
                                mVar.f223828f = strUR_B5EC;
                                mVar.f223826d[1] = true;
                            }
                        }
                    }
                } else {
                    strUR_B5EC = null;
                }
                if (strUR_B5EC == null) {
                    m2.s("ECS_O.BaseRouter", "handlerOpen From Flutter, but engineId is null", null);
                } else {
                    FlutterEngine flutterEngine = FlutterEngineCache.getInstance().get(strUR_B5EC);
                    FlutterPlugin flutterPlugin = (flutterEngine == null || (plugins = flutterEngine.getPlugins()) == null) ? null : plugins.get(t.class);
                    t tVar = flutterPlugin instanceof t ? (t) flutterPlugin : null;
                    Activity activity = tVar != null ? tVar.f14432d : null;
                    if (activity == null) {
                        m2.s("ECS_O.BaseRouter", "handlerOpen From Flutter, but activity is null", null);
                    } else {
                        aVar.f313045a = activity;
                    }
                }
            }
        }
        return aVar;
    }

    @Override // et1.r
    public void i1(x5 jumpInfo, p pVar, l lVar) {
        o.g(jumpInfo, "jumpInfo");
        c cVar = new c();
        b bVar = this.f284617d;
        String str = bVar.f284618a;
        o.g(str, "<set-?>");
        cVar.f284620a = str;
        cVar.f284621b = "open";
        cVar.f284622c = jumpInfo;
        cVar.f284623d = lVar;
        bVar.b(g0(pVar), jumpInfo, cVar);
    }

    @Override // et1.r
    public String name() {
        return this.f284617d.f284618a;
    }

    @Override // et1.r
    public boolean y(x5 jumpInfo, p pVar) {
        np.a aVar;
        o.g(jumpInfo, "jumpInfo");
        if (pVar != null) {
            aVar = hy.b.b(pVar);
        } else {
            Context context = a3.f181960a;
            o.f(context, "getContext(...)");
            aVar = new np.a(context);
        }
        return this.f284617d.a(aVar, jumpInfo);
    }
}
