package n23;

import android.content.Context;
import android.view.Surface;
import b43.g0;
import com.tencent.magicbrush.biz.MBBizManager;
import com.tencent.mm.app.z;
import com.tencent.mm.appbrand.commonjni.AppBrandJsBridgeBinding;
import com.tencent.mm.plugin.appbrand.jsapi.se;
import com.tencent.mm.plugin.appbrand.page.k2;
import com.tencent.mm.plugin.appbrand.page.l2;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.d4;
import com.tencent.mm.plugin.magicbrush.u3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import j23.y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import ph5.d0;
import q23.b1;
import q23.c1;
import q23.h1;
import q23.k0;
import q23.l0;
import q23.m0;
import q23.n0;
import wk5.p0;

/* loaded from: classes8.dex */
public final class t extends d4 implements gg.a {

    /* renamed from: e */
    public final Context f308369e;

    /* renamed from: f */
    public final y f308370f;

    /* renamed from: g */
    public final j23.u f308371g;

    /* renamed from: h */
    public final ConcurrentHashMap f308372h;

    /* renamed from: i */
    public final HashMap f308373i;

    /* renamed from: m */
    public final HashMap f308374m;

    /* renamed from: n */
    public boolean f308375n;

    public t(Context context, y publicServiceMgr, j23.u pluginMgr) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(publicServiceMgr, "publicServiceMgr");
        kotlin.jvm.internal.o.g(pluginMgr, "pluginMgr");
        this.f308369e = context;
        this.f308370f = publicServiceMgr;
        this.f308371g = pluginMgr;
        this.f308372h = new ConcurrentHashMap();
        this.f308373i = new HashMap();
        this.f308374m = new HashMap();
        this.f308375n = oj.C();
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void D6(String instanceName, boolean z16) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        o23.d dVar = (o23.d) this.f308372h.get(instanceName);
        if (dVar != null) {
            dVar.setMute(z16);
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void G3(String instanceName) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        o23.d dVar = (o23.d) this.f308372h.get(instanceName);
        if (dVar != null) {
            ((b1) dVar).S();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public String K7() {
        String str = z.f51272c;
        kotlin.jvm.internal.o.f(str, "getProcessName(...)");
        return str;
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void N7(String instanceName, String event, String data) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(data, "data");
        o23.d dVar = (o23.d) this.f308372h.get(instanceName);
        if (dVar != null) {
            ((b1) dVar).M(event, data);
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public synchronized void Oe(String process, u3 clientMgr) {
        kotlin.jvm.internal.o.g(process, "process");
        kotlin.jvm.internal.o.g(clientMgr, "clientMgr");
        m2.j("MagicBrushServerMgr", "registerClientMgr with process ".concat(process), null);
        this.f308373i.put(process, new r23.o(clientMgr, new s(this, process)));
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void P3(String instanceName, MBBuildConfig config) {
        b1 b1Var;
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(config, "config");
        m2.j("MagicBrushServerMgr", "setupBizServer with process " + config.f139130g, null);
        synchronized (this) {
            u3 u3Var = (u3) this.f308373i.get(config.f139130g);
            if (u3Var != null) {
                b1Var = new b1(this.f308369e, instanceName, new MBBizManager(this, instanceName), new r23.p(instanceName, u3Var));
                this.f308372h.put(instanceName, b1Var);
            } else {
                b1Var = null;
            }
            if (b1Var != null) {
                b1Var.Q(config);
            }
            m2.j("MagicBrushServerMgr", "setupBizServer with result: " + b1Var, null);
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void Zd(String instanceName) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        o23.d dVar = (o23.d) this.f308372h.get(instanceName);
        if (dVar != null) {
            ((b1) dVar).O();
        }
        g(instanceName, false);
    }

    public final synchronized void d(String process) {
        kotlin.jvm.internal.o.g(process, "process");
        m2.j("MagicBrushServerMgr", "clear all biz with process[" + process + "]: " + this.f308372h, null);
        if ((!this.f308372h.isEmpty()) && kotlin.jvm.internal.o.b(process, "")) {
            y33.j jVar = y33.j.f429387e;
            String string = this.f308372h.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            y33.i.Lb(jVar, "magicbrush", "clearWithServerExist", string, null, 1.0E-5f, 8, null);
        }
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : this.f308372h.entrySet()) {
            String str = (String) entry.getKey();
            o23.d dVar = (o23.d) entry.getValue();
            if (!kotlin.jvm.internal.o.b(process, "")) {
                MBBuildConfig mBBuildConfig = ((b1) dVar).f332561i;
                if (mBBuildConfig == null) {
                    kotlin.jvm.internal.o.o("config");
                    throw null;
                }
                if (kotlin.jvm.internal.o.b(mBBuildConfig.f139130g, process)) {
                }
            }
            g0.f11874a.b(str, new l(dVar));
            hashSet.add(str);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            this.f308372h.remove((String) it.next());
        }
        this.f308373i.remove(process);
    }

    public final synchronized void e(boolean z16) {
        m2.j("MagicBrushServerMgr", "onAppForegroundStateChange: isForeground = " + z16, null);
        h(z16 ? l2.NAME : k2.NAME, "");
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void e7(String instanceName, String script, int i16) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(script, "script");
        o23.d dVar = (o23.d) this.f308372h.get(instanceName);
        if (dVar != null) {
            b1 b1Var = (b1) dVar;
            if (b1Var.D < 2) {
                m2.e(b1Var.L, "evaluate discard, script is ".concat(p0.y0(script, 100)), null);
            } else if (i16 > 0) {
                b1Var.F().evaluateJavascript(script, new q23.u(b1Var, i16));
            } else {
                b1Var.F().evaluateJavascript(script, null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void ef(String instanceName, int i16) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        synchronized (this) {
            o23.d dVar = (o23.d) this.f308372h.remove(instanceName);
            if (dVar != null) {
                dVar.l(i16);
            }
            this.f308374m.remove(instanceName);
        }
    }

    public final void g(String bizInstance, boolean z16) {
        Collection collectionValues = this.f308372h.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof o23.c) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            h1 h1Var = (h1) ((o23.c) it.next());
            synchronized (h1Var) {
                kotlin.jvm.internal.o.g(bizInstance, "bizInstance");
                Set set = h1Var.R;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : set) {
                    if (kotlin.jvm.internal.o.b(((c1) obj2).f332578a, bizInstance)) {
                        arrayList2.add(obj2);
                    }
                }
                Iterator it5 = arrayList2.iterator();
                boolean z17 = false;
                while (it5.hasNext()) {
                    c1 c1Var = (c1) it5.next();
                    m2.j(h1Var.L, bizInstance + " changed to pause? " + z16, null);
                    c1Var.f332579b = z16;
                    z17 = true;
                }
                if (z17) {
                    h1Var.X();
                }
            }
        }
    }

    public final void h(String eventName, String data) {
        kotlin.jvm.internal.o.g(eventName, "eventName");
        kotlin.jvm.internal.o.g(data, "data");
        Set<String> setKeySet = this.f308372h.keySet();
        kotlin.jvm.internal.o.f(setKeySet, "<get-keys>(...)");
        for (String str : setKeySet) {
            g0 g0Var = g0.f11874a;
            kotlin.jvm.internal.o.d(str);
            g0Var.b(str, new r(this, str, eventName, data));
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void k3(String instanceName, int i16, Surface surface, int i17, int i18) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(surface, "surface");
        String str = (String) this.f308374m.get(instanceName);
        if (str != null) {
            instanceName = str;
        }
        o23.d dVar = (o23.d) this.f308372h.get(instanceName);
        if (dVar != null) {
            b1 b1Var = (b1) dVar;
            b1Var.F().post(new l0(b1Var, i16, surface, i17, i18));
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void le(String str, int i16, int i17, int i18, long j16, int[] pointerIds, float[] x16, float[] y16) {
        String instanceName = str;
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(pointerIds, "pointerIds");
        kotlin.jvm.internal.o.g(x16, "x");
        kotlin.jvm.internal.o.g(y16, "y");
        int iMin = Math.min(x16.length, y16.length);
        ArrayList arrayList = new ArrayList(iMin);
        int i19 = 0;
        for (int i26 = 0; i26 < iMin; i26++) {
            arrayList.add(new oh5.l(Float.valueOf(x16[i26]), Float.valueOf(y16[i26])));
        }
        int length = pointerIds.length;
        ArrayList arrayList2 = new ArrayList(Math.min(d0.q(arrayList, 10), length));
        for (Object obj : arrayList) {
            if (i19 >= length) {
                break;
            }
            oh5.l lVar = (oh5.l) obj;
            arrayList2.add(new jg.c(pointerIds[i19], ((Number) lVar.f319907d).floatValue(), ((Number) lVar.f319908e).floatValue()));
            i19++;
        }
        String str2 = (String) this.f308374m.get(instanceName);
        if (str2 != null) {
            instanceName = str2;
        }
        o23.d dVar = (o23.d) this.f308372h.get(instanceName);
        if (dVar != null) {
            b1 b1Var = (b1) dVar;
            b1Var.F().post(new k0(b1Var, i17, i18, j16, arrayList2, i16));
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void lh(String instanceName, int i16) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        String str = (String) this.f308374m.get(instanceName);
        if (str != null) {
            instanceName = str;
        }
        o23.d dVar = (o23.d) this.f308372h.get(instanceName);
        if (dVar != null) {
            b1 b1Var = (b1) dVar;
            b1Var.F().post(new m0(b1Var, i16));
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void se(String instanceName) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        o23.d dVar = (o23.d) this.f308372h.get(instanceName);
        if (dVar != null) {
            ((b1) dVar).L();
        }
        g(instanceName, true);
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void u7(String instanceName, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        String str = (String) this.f308374m.get(instanceName);
        if (str != null) {
            instanceName = str;
        }
        o23.d dVar = (o23.d) this.f308372h.get(instanceName);
        if (dVar != null) {
            b1 b1Var = (b1) dVar;
            b1Var.F().post(new n0(b1Var, i16, i17, i18));
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void w6(String instanceName, int i16, String result) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(result, "result");
        o23.d dVar = (o23.d) this.f308372h.get(instanceName);
        if (dVar != null) {
            AppBrandJsBridgeBinding appBrandJsBridgeBinding = ((b1) dVar).f332566q;
            if (appBrandJsBridgeBinding != null) {
                appBrandJsBridgeBinding.invokeCallbackHandler(i16, result, se.b(null));
            } else {
                kotlin.jvm.internal.o.o("jsBridge");
                throw null;
            }
        }
    }
}
