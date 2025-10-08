package pk0;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.matrix.lifecycle.owners.ProcessUIResumedStateOwner;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.base.MBJsEventBase;
import com.tencent.mm.plugin.magicbrush.g4;
import com.tencent.mm.plugin.magicbrush.g5;
import com.tencent.mm.plugin.magicbrush.j4;
import com.tencent.mm.plugin.magicbrush.n5;
import com.tencent.mm.plugin.magicbrush.o4;
import com.tencent.mm.plugin.magicbrush.t4;
import com.tencent.mm.plugin.magicbrush.w4;
import com.tencent.mm.plugin.magicbrush.x3;
import com.tencent.mm.plugin.magicbrush.x4;
import com.tencent.mm.plugin.magicbrush.y4;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p23.p0;
import p23.r0;
import s65.a1;

/* loaded from: classes8.dex */
public abstract class j0 extends l23.s implements j23.d0, j23.q {

    /* renamed from: w */
    public static final List f327885w = ph5.b0.c("surface:frameSet:scroll");

    /* renamed from: f */
    public final m0 f327886f;

    /* renamed from: g */
    public j23.e0 f327887g;

    /* renamed from: h */
    public final CopyOnWriteArrayList f327888h;

    /* renamed from: i */
    public boolean f327889i;

    /* renamed from: m */
    public final l0 f327890m;

    /* renamed from: n */
    public final HashMap f327891n;

    /* renamed from: o */
    public final HashMap f327892o;

    /* renamed from: p */
    public final ConcurrentHashMap f327893p;

    /* renamed from: q */
    public g f327894q;

    /* renamed from: r */
    public f f327895r;

    /* renamed from: s */
    public k23.f f327896s;

    /* renamed from: t */
    public boolean f327897t;

    /* renamed from: u */
    public final tk0.i0 f327898u;

    /* renamed from: v */
    public final h0 f327899v;

    public j0(m0 eventHandler, int i16, kotlin.jvm.internal.i iVar) {
        eventHandler = (i16 & 1) != 0 ? new m0() : eventHandler;
        kotlin.jvm.internal.o.g(eventHandler, "eventHandler");
        this.f327886f = eventHandler;
        this.f327888h = new CopyOnWriteArrayList();
        this.f327890m = new l0();
        this.f327891n = new HashMap();
        this.f327892o = new HashMap();
        this.f327893p = new ConcurrentHashMap();
        this.f327898u = new tk0.i0();
        this.f327899v = new h0(this);
    }

    public static /* synthetic */ f0 H(j0 j0Var, Object obj, Context context, String str, String str2, String str3, boolean z16, int i16, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createFrameSetRoot");
        }
        if ((i16 & 32) != 0) {
            z16 = false;
        }
        return j0Var.G(obj, context, str, str2, str3, z16);
    }

    public final void F(int i16) {
        oh5.f0 f0Var;
        k0 k0VarA;
        nk0.x xVarM = M(i16);
        if (xVarM == null || (k0VarA = this.f327890m.a(i16)) == null) {
            f0Var = null;
        } else {
            View view = k0VarA.f327910g;
            if (view != null) {
                if (view.getParent() == null) {
                    MagicSclViewContainer magicSclViewContainer = xVarM.f312505l;
                    if (magicSclViewContainer != null) {
                        magicSclViewContainer.addView(view);
                    }
                    MagicSclViewContainer magicSclViewContainer2 = xVarM.f312505l;
                    if (magicSclViewContainer2 != null) {
                        magicSclViewContainer2.bringChildToFront(magicSclViewContainer2 != null ? magicSclViewContainer2.getCoverViewRoot() : null);
                    }
                    m2.j(O(), "notifyCanvasAndFrameSet " + xVarM + " addView", null);
                }
                k0VarA.a();
            }
            if (k0VarA.f327913j) {
                m2.j(O(), "found pendingRedraw, do it", null);
                xVarM.f();
                k0VarA.f327913j = false;
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            m2.e(O(), "hy: try insert no " + i16 + " found", null);
        }
    }

    public void F3(String envId, String msg) {
        kotlin.jvm.internal.o.g(envId, "envId");
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.e(O(), "onJSException envId:" + envId + ", msg:" + msg, null);
    }

    public final f0 G(Object target, Context context, String appId, String path, String query, boolean z16) {
        kotlin.jvm.internal.o.g(target, "target");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(query, "query");
        return Q(target, context, appId, path, query, z16, false);
    }

    public void I() {
        m2.j(O(), "cleanup", null);
        for (Map.Entry entry : this.f327893p.entrySet()) {
            kotlin.jvm.internal.o.d(entry);
            ((f0) entry.getValue()).c();
        }
        this.f327888h.clear();
        j23.e0 e0Var = this.f327887g;
        if (e0Var != null) {
            ((r0) e0Var).n();
        }
        this.f327897t = false;
        j23.e0 e0Var2 = this.f327887g;
        if (e0Var2 != null) {
            synchronized (e0Var2) {
                this.f327889i = false;
            }
            ((n5) ((x3) bv4.n0.c(x3.class))).ga(((r0) e0Var2).f323881b, o4.f139342d);
        }
        this.f327887g = null;
        this.f327890m.f327920a.clear();
        this.f327891n.clear();
        this.f327892o.clear();
        this.f327893p.clear();
        tk0.i0 i0Var = this.f327898u;
        i0Var.getClass();
        i0Var.a(new tk0.h0(i0Var));
    }

    public void J(MBJsEventBase event) {
        kotlin.jvm.internal.o.g(event, "event");
        if (!this.f327889i) {
            O();
            return;
        }
        List list = f327885w;
        String str = event.f139165d;
        if (!list.contains(str)) {
            m2.j(O(), "dispatch event: " + event, null);
        }
        d0(str, event.f139166e);
    }

    @Override // j23.c0
    public void J2(int i16, View view, int i17, int i18, int i19, int i26) {
        kotlin.jvm.internal.o.g(view, "view");
        m2.j(O(), "onCanvasViewLayout canvasId:" + i16 + " left:" + i17 + ",top:" + i18 + ",width:" + i19 + ",height:" + i26, null);
        k0 k0VarA = this.f327890m.a(i16);
        if (k0VarA != null) {
            k0VarA.f327906c = i17;
            k0VarA.f327907d = i18;
            k0VarA.f327908e = i19;
            k0VarA.f327909f = i26;
            k0VarA.a();
        }
    }

    public void K(String event, String data) {
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(data, "data");
        if (!f327885w.contains(event)) {
            m2.j(O(), "dispatch event: ".concat(event), null);
        }
        d0(event, data);
    }

    public abstract String L();

    public final nk0.x M(int i16) {
        String str;
        k0 k0Var = (k0) this.f327890m.f327920a.get(Integer.valueOf(i16));
        if (k0Var == null || (str = k0Var.f327905b) == null) {
            str = "";
        }
        return N(str);
    }

    public final nk0.x N(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        return (nk0.x) this.f327891n.get(id6);
    }

    public final String O() {
        return "MicroMsg.MagicSclBaseBiz." + L() + ".SCL";
    }

    public void P() {
        m2.j(O(), APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        this.f327887g = ((g5) ((g4) bv4.n0.c(g4.class))).aa(L());
        bv4.m mVarC = bv4.n0.c(k23.e.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        j23.e0 e0Var = this.f327887g;
        kotlin.jvm.internal.o.d(e0Var);
        this.f327896s = new x4((y4) ((k23.e) mVarC), 10000L, e0Var);
        this.f327888h.clear();
        this.f327886f.f327923a = new i0(this);
    }

    public final f0 Q(Object target, Context context, String appId, String path, String query, boolean z16, boolean z17) throws JSONException {
        kotlin.jvm.internal.o.g(target, "target");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(query, "query");
        String strB = bl0.b.b(target, path);
        m2.j(O(), "invoke createFrameSetRoot,target:" + target + ", path" + path + ", id:" + strB, null);
        WeakReference weakReference = new WeakReference(context);
        HashMap map = this.f327892o;
        nk0.r rVar = (nk0.r) map.get(appId);
        if (rVar == null) {
            rVar = new nk0.r(appId);
            m2.j(O(), "create AppContext#" + rVar.f312481b + ": " + appId, null);
            map.put(appId, rVar);
            U(rVar);
        }
        f0 f0Var = new f0(this, appId, rVar.f312481b, path, query, strB, weakReference, z17);
        f0Var.f327878g = z16;
        m2.j(O(), "create FrameSetRoot#" + strB + ": " + appId, null);
        V(f0Var);
        this.f327893p.put(f0Var.f327876e, f0Var);
        return f0Var;
    }

    public boolean R() {
        Activity activityB = B();
        if (activityB == null) {
            activityB = a0();
        }
        return activityB != null;
    }

    @Override // j23.q
    public void R0() {
        m2.j(O(), "onServiceReady", null);
    }

    public final void S() {
        if (this.f327897t || R()) {
            k23.f fVar = this.f327896s;
            if (fVar != null) {
                a1.f(new w4((x4) fVar));
                return;
            } else {
                kotlin.jvm.internal.o.o("autoPauseExt");
                throw null;
            }
        }
        k23.f fVar2 = this.f327896s;
        if (fVar2 != null) {
            a1.f(new t4((x4) fVar2));
        } else {
            kotlin.jvm.internal.o.o("autoPauseExt");
            throw null;
        }
    }

    public void S7() {
        m2.e(O(), "onConnException", null);
        ProcessUIResumedStateOwner.INSTANCE.removeLifecycleCallback(this.f327899v);
    }

    public void T(f0 root, nk0.x frameSet, String info) throws JSONException {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(frameSet, "frameSet");
        kotlin.jvm.internal.o.g(info, "info");
        m0 m0Var = this.f327886f;
        m0Var.getClass();
        wk0.m mVar = (wk0.m) ((wk0.i) bv4.n0.c(wk0.i.class));
        String str = frameSet.f312497d;
        boolean zFa = mVar.fa(str);
        boolean z16 = false;
        String str2 = frameSet.f312495b;
        boolean zDa = zFa ? ((wk0.m) ((wk0.i) bv4.n0.c(wk0.i.class))).da(str, str2) : false;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appId", root.f327872a);
        jSONObject.put("frameSetRootId", root.f327876e);
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("frameSetId", str2);
        jSONObject2.put("viewId", frameSet.f312509p);
        jSONObject2.put("frameSetName", frameSet.f312494a);
        jSONObject2.put("width", frameSet.f312499f);
        jSONObject2.put("height", frameSet.f312500g);
        jSONObject2.put("info", info);
        if (zFa && !zDa) {
            z16 = true;
        }
        jSONObject2.put("needSnapShotImage", z16);
        if (zFa) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("bizName", str);
            jSONObject3.put("frameSetId", str2);
            jSONObject2.put("needSnapShotImageExtInfo", jSONObject3);
        }
        jSONArray.put(jSONObject2);
        jSONObject.put("frameSets", jSONArray);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        m0Var.a("surface:frameSet:available", string);
    }

    public void U(nk0.r appContext) throws JSONException {
        kotlin.jvm.internal.o.g(appContext, "appContext");
        m0 m0Var = this.f327886f;
        m0Var.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appId", appContext.f312480a);
        jSONObject.put("appContextId", appContext.f312481b);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        m0Var.a("surface:appContext:available", string);
    }

    public void V(f0 root) throws JSONException {
        kotlin.jvm.internal.o.g(root, "root");
        m0 m0Var = this.f327886f;
        m0Var.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appId", root.f327872a);
        jSONObject.put("appContextId", root.f327873b);
        jSONObject.put("frameSetRootId", root.f327876e);
        jSONObject.put("useClientClick", root.f327878g);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(ConstantsKinda.INTENT_LITEAPP_PATH, root.f327874c);
        jSONObject2.put("query", root.f327875d);
        jSONObject.put("launchInfo", jSONObject2);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        m0Var.a("surface:frameSetRoot:available", string);
    }

    public void W(f0 root) throws JSONException {
        kotlin.jvm.internal.o.g(root, "root");
        m0 m0Var = this.f327886f;
        m0Var.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appId", root.f327872a);
        jSONObject.put("frameSetRootId", root.f327876e);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        m0Var.a("surface:frameSetRoot:destroyed", string);
    }

    public void X(f0 root, nk0.x frameSet) throws JSONException {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(frameSet, "frameSet");
        m0 m0Var = this.f327886f;
        m0Var.getClass();
        wk0.m mVar = (wk0.m) ((wk0.i) bv4.n0.c(wk0.i.class));
        String str = frameSet.f312497d;
        boolean zFa = mVar.fa(str);
        boolean z16 = false;
        String str2 = frameSet.f312495b;
        boolean zDa = zFa ? ((wk0.m) ((wk0.i) bv4.n0.c(wk0.i.class))).da(str, str2) : false;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appId", root.f327872a);
        jSONObject.put("frameSetRootId", root.f327876e);
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("frameSetId", str2);
        jSONObject2.put("viewId", frameSet.f312509p);
        jSONObject2.put("frameSetName", frameSet.f312494a);
        jSONObject2.put("width", frameSet.f312499f);
        jSONObject2.put("height", frameSet.f312500g);
        if (zFa && !zDa) {
            z16 = true;
        }
        jSONObject2.put("needSnapShotImage", z16);
        if (zFa) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("bizName", str);
            jSONObject3.put("frameSetId", str2);
            jSONObject2.put("needSnapShotImageExtInfo", jSONObject3);
        }
        jSONArray.put(jSONObject2);
        jSONObject.put("frameSets", jSONArray);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        m0Var.a("surface:frameSet:init", string);
    }

    public void Y(f0 root) throws JSONException {
        kotlin.jvm.internal.o.g(root, "root");
        m0 m0Var = this.f327886f;
        m0Var.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appId", root.f327872a);
        jSONObject.put("frameSetRootId", root.f327876e);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        m0Var.a("surface:frameSetRoot:pause", string);
    }

    public void Z(f0 root) throws JSONException {
        kotlin.jvm.internal.o.g(root, "root");
        m0 m0Var = this.f327886f;
        m0Var.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appId", root.f327872a);
        jSONObject.put("frameSetRootId", root.f327876e);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        m0Var.a("surface:frameSetRoot:resume", string);
    }

    public final Activity a0() {
        Collection collectionValues = this.f327893p.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (true) {
            if (!it.hasNext()) {
                return null;
            }
            Collection<nk0.x> collectionValues2 = ((f0) it.next()).f327877f.values();
            kotlin.jvm.internal.o.f(collectionValues2, "<get-values>(...)");
            for (nk0.x xVar : collectionValues2) {
                MagicSclViewContainer magicSclViewContainer = xVar.f312505l;
                if ((magicSclViewContainer != null ? magicSclViewContainer.getContext() : null) instanceof Activity) {
                    MagicSclViewContainer magicSclViewContainer2 = xVar.f312505l;
                    Context context = magicSclViewContainer2 != null ? magicSclViewContainer2.getContext() : null;
                    kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
                    return (Activity) context;
                }
            }
        }
    }

    public void b() {
        m2.j(O(), "onMainScriptInjected", null);
        S();
        j23.e0 e0Var = this.f327887g;
        if (e0Var != null) {
            synchronized (e0Var) {
                for (g0 g0Var : this.f327888h) {
                    ((r0) e0Var).o(g0Var.f327881a, g0Var.f327882b);
                    int i16 = 200;
                    if (kotlin.jvm.internal.o.b(g0Var.f327881a, "surface:frameSetRoot:dataChange")) {
                        O();
                        String str = g0Var.f327882b;
                        int length = str.length();
                        if (length <= 200) {
                            i16 = length;
                        }
                        kotlin.jvm.internal.o.f(str.substring(0, i16), "substring(...)");
                    } else if (!f327885w.contains(g0Var.f327881a)) {
                        String strO = O();
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append("sendEvent pending:");
                        sb6.append(g0Var.f327881a);
                        sb6.append(" value:");
                        String str2 = g0Var.f327882b;
                        int length2 = str2.length();
                        if (length2 <= 200) {
                            i16 = length2;
                        }
                        String strSubstring = str2.substring(0, i16);
                        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                        sb6.append(strSubstring);
                        m2.j(strO, sb6.toString(), null);
                    }
                }
                this.f327888h.clear();
                this.f327889i = true;
            }
        }
    }

    public final j23.t b0() {
        j23.e0 e0Var = this.f327887g;
        if (e0Var == null) {
            return null;
        }
        bv4.m mVarC = bv4.n0.c(j4.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        return j4.R8((j4) mVarC, ((r0) e0Var).f323881b, null, 2, null);
    }

    public final void c0(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        m2.j(O(), "removeFrameSetRoot id:".concat(id6), null);
        ConcurrentHashMap concurrentHashMap = this.f327893p;
        f0 f0Var = (f0) concurrentHashMap.get(id6);
        if (f0Var != null) {
            f0Var.c();
        }
        concurrentHashMap.remove(id6);
    }

    public void d0(String key, String value) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(value, "value");
        S();
        j23.e0 e0Var = this.f327887g;
        if (e0Var != null) {
            synchronized (e0Var) {
                int i16 = 500;
                if (this.f327889i) {
                    ((r0) e0Var).o(key, value);
                    if (!f327885w.contains(key)) {
                        String strO = O();
                        StringBuilder sb6 = new StringBuilder("sendEvent event:");
                        sb6.append(key);
                        sb6.append(" value:");
                        int length = value.length();
                        if (length <= 500) {
                            i16 = length;
                        }
                        String strSubstring = value.substring(0, i16);
                        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                        sb6.append(strSubstring);
                        m2.j(strO, sb6.toString(), null);
                    }
                } else {
                    this.f327888h.add(new g0(key, value));
                    if (!f327885w.contains(key)) {
                        String strO2 = O();
                        StringBuilder sb7 = new StringBuilder("sendEvent add PendingEvent key:");
                        sb7.append(key);
                        sb7.append(" value:");
                        int length2 = value.length();
                        if (length2 <= 500) {
                            i16 = length2;
                        }
                        String strSubstring2 = value.substring(0, i16);
                        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
                        sb7.append(strSubstring2);
                        m2.j(strO2, sb7.toString(), null);
                    }
                }
            }
        }
    }

    public final void e0(boolean z16) {
        this.f327897t = z16;
        m2.j(O(), "setActive isActive: " + this.f327897t, null);
        S();
    }

    public void f0(MBBuildConfig buildConfig) {
        kotlin.jvm.internal.o.g(buildConfig, "buildConfig");
        buildConfig.f139136p = this;
        buildConfig.f139137q = this.f327894q;
        buildConfig.f139138r = this.f327895r;
        buildConfig.f139132i = false;
        j23.e0 e0Var = this.f327887g;
        if (e0Var != null) {
            r0 r0Var = (r0) e0Var;
            r0Var.u(this);
            r0Var.A(buildConfig);
            m2.j(O(), "MagicBrush setup " + L(), null);
        }
    }

    public void g0() {
        m2.j(O(), "start", null);
        j23.e0 e0Var = this.f327887g;
        if (e0Var != null) {
            r0 r0Var = (r0) e0Var;
            r0Var.w(new p0(r0Var));
        }
    }

    @Override // j23.c0
    public void j7(int i16, View view) {
        String str;
        nk0.x xVarN;
        kotlin.jvm.internal.o.g(view, "view");
        m2.j(O(), "onCanvasViewDestroy canvasId:" + i16, null);
        l0 l0Var = this.f327890m;
        k0 k0Var = (k0) l0Var.f327920a.get(Integer.valueOf(i16));
        if (k0Var == null || (str = k0Var.f327905b) == null) {
            str = "";
        }
        if (!kotlin.jvm.internal.o.b(str, "") && (xVarN = N(str)) != null) {
            MagicSclViewContainer magicSclViewContainer = xVarN.f312505l;
            if (magicSclViewContainer != null) {
                magicSclViewContainer.removeView(view);
            }
            m2.j(O(), "onCanvasViewDestroy frameSetId:" + str + " remove canvasId:" + i16, null);
        }
    }

    public void onCreated() {
        m2.j(O(), "onCreated", null);
        ProcessUIResumedStateOwner.INSTANCE.addLifecycleCallback(this.f327899v);
    }

    public void onDestroy(int i16) {
        m2.j(O(), "onDestroy reason:" + i16, null);
        ProcessUIResumedStateOwner.INSTANCE.removeLifecycleCallback(this.f327899v);
    }

    public void onPause() {
        m2.j(O(), "onPause", null);
    }

    public void onResume() {
        m2.j(O(), "onResume", null);
    }

    public void p(int i16, boolean z16) {
        oh5.f0 f0Var;
        nk0.x xVarM = M(i16);
        if (xVarM != null) {
            String bizName = L();
            tk0.i0 i0Var = this.f327898u;
            i0Var.getClass();
            kotlin.jvm.internal.o.g(bizName, "bizName");
            i0Var.a(new tk0.f0(i0Var, xVarM, bizName));
        }
        k0 k0VarA = this.f327890m.a(i16);
        if (k0VarA != null) {
            k0VarA.f327915l = true;
            if (!z16 && k0VarA.f327916m) {
                m2.j(O(), "draw on off screen and surfaceAvailable! redraw now " + i16 + ' ' + xVarM, null);
                if (xVarM != null) {
                    xVarM.f();
                    f0Var = oh5.f0.f319900a;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    k0VarA.f327913j = true;
                }
            }
        }
        String strO = O();
        StringBuilder sb6 = new StringBuilder("onCanvasViewFirstFrameRendered canvasId:");
        sb6.append(i16);
        sb6.append(" frameSetName:");
        sb6.append(xVarM != null ? xVarM.f312494a : null);
        sb6.append(" surfaceReady:");
        sb6.append(z16);
        m2.j(strO, sb6.toString(), null);
    }

    @Override // j23.c0
    public void z6(int i16, View view) {
        kotlin.jvm.internal.o.g(view, "view");
        m2.j(O(), "onCanvasViewCreated canvasId:" + i16, null);
        this.f327890m.b(i16, null, view, null);
        F(i16);
    }
}
