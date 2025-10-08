package qf5;

import a10.s0;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import b10.y;
import bd0.q;
import bv4.n0;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.gen.StartAction;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.FlutterEngineGroup;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import kotlinx.coroutines.y0;

/* loaded from: classes12.dex */
public class n {

    /* renamed from: n */
    public static final Integer f336578n = 1000;

    /* renamed from: o */
    public static n f336579o;

    /* renamed from: a */
    public h f336580a;

    /* renamed from: b */
    public FlutterEngineGroup f336581b;

    /* renamed from: c */
    public FlutterEngine f336582c;

    /* renamed from: d */
    public int f336583d;

    /* renamed from: e */
    public sf5.b f336584e;

    /* renamed from: k */
    public j f336590k;

    /* renamed from: l */
    public i f336591l;

    /* renamed from: f */
    public final HashMap f336585f = new HashMap();

    /* renamed from: g */
    public final SparseArray f336586g = new SparseArray();

    /* renamed from: h */
    public Boolean f336587h = Boolean.FALSE;

    /* renamed from: j */
    public final AtomicInteger f336589j = new AtomicInteger(f336578n.intValue());

    /* renamed from: m */
    public l f336592m = null;

    /* renamed from: i */
    public final Handler f336588i = new Handler(Looper.getMainLooper());

    public static void a(n nVar, FlutterEngine flutterEngine) {
        FlutterEngineGroup flutterEngineGroup;
        nVar.getClass();
        flutterEngine.destroy();
        if (nVar.f336586g.size() != 0 || (flutterEngineGroup = nVar.f336581b) == null) {
            return;
        }
        nVar.f336581b = null;
        nVar.f336588i.postDelayed(new d(nVar, flutterEngineGroup), 1000L);
    }

    public static n i() {
        if (f336579o == null) {
            synchronized (n.class) {
                f336579o = new n();
            }
        }
        return f336579o;
    }

    public boolean b() {
        if (this.f336582c == null || this.f336587h.booleanValue()) {
            return false;
        }
        if (h(this.f336583d) == this.f336582c) {
            return true;
        }
        tf5.c.b("WxaRouter.WxaRouter", "WxaRouter canReleasePreloadFlutterEngine error", new Object[0]);
        return false;
    }

    public int c() {
        e(this.f336580a, false);
        int i16 = this.f336589j.get();
        tf5.c.c("WxaRouter.WxaRouter", "provideFlutterEngine defaultFlutterEngine: %d", Integer.valueOf(i16));
        d(this.f336580a, true);
        return i16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(qf5.h r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 689
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qf5.n.d(qf5.h, boolean):void");
    }

    public final void e(h hVar, boolean z16) {
        if ((this.f336590k == null || z16) && this.f336581b == null) {
            tf5.c.c("WxaRouter.WxaRouter", "createFlutterEngineGroup", new Object[0]);
            this.f336581b = new FlutterEngineGroup(hVar.f336576f);
        }
    }

    public void f(int i16) {
        tf5.c.c("WxaRouter.WxaRouter", "destroyPreloadFlutterEngine engineId:%d default:%d defaultUsed:%b", Integer.valueOf(i16), Integer.valueOf(this.f336583d), this.f336587h);
        if (i16 == 0 && (this.f336582c == null || this.f336587h.booleanValue())) {
            return;
        }
        if (i16 == 0) {
            i16 = this.f336583d;
        }
        FlutterEngine flutterEngineH = h(i16);
        if (i16 == this.f336583d && flutterEngineH != this.f336582c) {
            tf5.c.b("WxaRouter.WxaRouter", "WxaRouter destroyPreloadFlutterEngine error", new Object[0]);
        } else {
            k(i16, "destroyApp", new HashMap());
            q(i16);
        }
    }

    public sf5.b g(String str) {
        HashMap map = this.f336585f;
        if (map.containsKey(str)) {
            return (sf5.b) map.get(str);
        }
        return null;
    }

    public FlutterEngine h(int i16) {
        return (FlutterEngine) this.f336586g.get(i16);
    }

    public void j(FlutterEngine flutterEngine) {
        if (this.f336580a.f336573c == null) {
            tf5.c.c("WxaRouter.WxaRouter", "no method call handler.", new Object[0]);
            return;
        }
        p pVar = (p) flutterEngine.getPlugins().get(p.class);
        if (pVar != null) {
            HashSet hashSet = this.f336580a.f336573c;
            HashSet hashSet2 = pVar.f336595e;
            if (hashSet2.contains(hashSet)) {
                tf5.c.c("WxaRouter.WxaRouterPlugin", "had add method call handler %s", Integer.valueOf(hashSet.hashCode()));
            } else {
                hashSet2.addAll(hashSet);
            }
        }
    }

    public void k(int i16, String str, Object obj) {
        if (this.f336586g.indexOfKey(i16) <= -1) {
            tf5.c.e("WxaRouter.WxaRouter", "engine is null.", new Object[0]);
            return;
        }
        p pVar = (p) h(i16).getPlugins().get(p.class);
        if (pVar != null) {
            pVar.f336594d.a(str, obj, null);
        }
    }

    public void l(int i16, String str, Object obj, MethodChannel.Result result) {
        if (this.f336586g.indexOfKey(i16) <= -1) {
            tf5.c.e("WxaRouter.WxaRouter", "engine is null.", new Object[0]);
            return;
        }
        p pVar = (p) h(i16).getPlugins().get(p.class);
        if (pVar != null) {
            pVar.f336594d.a(str, obj, result);
        }
    }

    public boolean m() {
        return this.f336580a != null;
    }

    public void n() {
        if (this.f336582c == null || this.f336587h.booleanValue()) {
            e(this.f336580a, false);
            this.f336582c = null;
            this.f336587h = Boolean.FALSE;
            d(this.f336580a, false);
        }
    }

    public void o(k kVar) {
        j jVar = this.f336590k;
        if (jVar == null) {
            e(this.f336580a, false);
            return;
        }
        ((com.tencent.mm.plugin.lite.m) jVar).getClass();
        if (a3.q()) {
            kotlinx.coroutines.l.d(y0.b(), null, null, new com.tencent.mm.plugin.lite.l(kVar, null), 3, null);
            return;
        }
        com.tencent.mm.plugin.lite.o oVar = com.tencent.mm.plugin.lite.p.f135520a;
        m2.j("MicroMsg.LiteAppProcessProfileInit", "WxaRouter delegate prepareFlutterEngineGroup isn't in MainProcess!", null);
        if (kVar != null) {
            kVar.a();
        }
    }

    public int p(boolean z16, LiteAppReporter liteAppReporter) {
        if (liteAppReporter != null) {
            liteAppReporter.logStart(StartAction.LOAD_FLUTTER_ENGINE);
        }
        e(this.f336580a, false);
        FlutterEngine flutterEngine = this.f336582c;
        AtomicInteger atomicInteger = this.f336589j;
        if (flutterEngine == null) {
            if (!z16) {
                this.f336587h = Boolean.TRUE;
            }
            if (liteAppReporter != null) {
                liteAppReporter.logStart(StartAction.FLUTTER_ENGINE_NOT_PRELOADED);
            }
            int i16 = atomicInteger.get();
            tf5.c.c("WxaRouter.WxaRouter", "provideFlutterEngine defaultFlutterEngine: %d", Integer.valueOf(i16));
            d(this.f336580a, false);
            return i16;
        }
        if (this.f336587h.booleanValue()) {
            if (z16) {
                this.f336582c = null;
                this.f336587h = Boolean.FALSE;
            }
            if (liteAppReporter != null) {
                liteAppReporter.logStart(StartAction.FLUTTER_ENGINE_NOT_PRELOADED);
            }
            int i17 = atomicInteger.get();
            d(this.f336580a, false);
            tf5.c.c("WxaRouter.WxaRouter", "provideFlutterEngine createEngineId:%d", Integer.valueOf(i17));
            return i17;
        }
        tf5.c.c("WxaRouter.WxaRouter", "provideFlutterEngine prepare defaultFlutterEngine: %d", Integer.valueOf(this.f336583d));
        if (!z16) {
            this.f336587h = Boolean.TRUE;
        }
        if (this.f336590k != null) {
            if (a3.q()) {
                s0 s0Var = (s0) ((y) n0.c(y.class));
                q qVar = s0Var.f385e;
                if (qVar != null) {
                    qVar.h(s0Var.f396s);
                }
            } else {
                com.tencent.mm.plugin.lite.o oVar = com.tencent.mm.plugin.lite.p.f135520a;
                m2.j("MicroMsg.LiteAppProcessProfileInit", "WxaRouter delegate finishHoldEngineGroup isn't in MainProcess!", null);
            }
        }
        if (liteAppReporter != null) {
            liteAppReporter.logStart(StartAction.FLUTTER_ENGINE_PRELOADED);
        }
        return this.f336583d;
    }

    public void q(int i16) {
        tf5.c.c("WxaRouter.WxaRouter", "releaseEngine start: %d", Integer.valueOf(i16));
        FlutterEngine flutterEngineH = h(i16);
        if (flutterEngineH == null) {
            tf5.c.b("WxaRouter.WxaRouter", "WxaRouter releaseEngine engine is nil", new Object[0]);
            return;
        }
        if (flutterEngineH == this.f336582c) {
            this.f336587h = Boolean.FALSE;
            this.f336582c = null;
        }
        HashMap map = new HashMap();
        map.put("engineId", Integer.valueOf(i16));
        c cVar = new c(this, i16, flutterEngineH);
        f fVar = new f(this, cVar, "releaseEngine", 3000);
        i().l(i16, "releaseEngine", map, new g(this, fVar, "releaseEngine", cVar));
        this.f336588i.postDelayed(fVar, 3000);
        this.f336586g.remove(i16);
    }
}
