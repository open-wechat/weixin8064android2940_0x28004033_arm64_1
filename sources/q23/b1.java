package q23;

import android.content.Context;
import android.os.SystemClock;
import android.view.Surface;
import android.webkit.ValueCallback;
import com.eclipsesource.mmv8.V8ScriptEvaluateRequest;
import com.eclipsesource.mmv8.V8ScriptFileDescriptor;
import com.eclipsesource.mmv8.V8ScriptWxaFileDescriptor;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.magicbrush.biz.MBBizManager;
import com.tencent.magicbrush.handler.JsTouchEventHandler;
import com.tencent.magicbrush.ui.MagicBrushView;
import com.tencent.mm.appbrand.commonjni.AppBrandCommonBindingJni;
import com.tencent.mm.appbrand.commonjni.AppBrandJsBridgeBinding;
import com.tencent.mm.appbrand.commonjni.BatchRequestWxaFileDescriptorsResponse;
import com.tencent.mm.appbrand.commonjni.buffer.BufferURLManager;
import com.tencent.mm.libwxaudio.WxAudioNative;
import com.tencent.mm.plugin.appbrand.jsapi.se;
import com.tencent.mm.plugin.magicbrush.MBAppBrandAdaptor;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.base.MBJsEventBase;
import com.tencent.mm.plugin.magicbrush.k5;
import com.tencent.mm.plugin.magicbrush.p4;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$TimeCostScene;
import com.tencent.mm.plugin.magicbrush.w3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.wemedia.WeMediaBinding;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import fk.q0$$a;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import vj.y6;
import vj.z6;
import yr.n3;

/* loaded from: classes8.dex */
public class b1 extends l23.h0 implements o23.d, b43.m, fg.b0 {
    public static final oh5.g M;
    public final String A;
    public final oh5.g B;
    public final oh5.g C;
    public int D;
    public final oh5.g E;
    public final oh5.g F;
    public boolean G;
    public final oh5.g H;
    public final oh5.g I;

    /* renamed from: J */
    public final Map f332555J;
    public final oh5.g K;
    public final String L;

    /* renamed from: d */
    public final Context f332556d;

    /* renamed from: e */
    public final String f332557e;

    /* renamed from: f */
    public final MBBizManager f332558f;

    /* renamed from: g */
    public final o23.a f332559g;

    /* renamed from: h */
    public final m23.c f332560h;

    /* renamed from: i */
    public MBBuildConfig f332561i;

    /* renamed from: m */
    public j23.j f332562m;

    /* renamed from: n */
    public final oh5.g f332563n;

    /* renamed from: o */
    public s23.a f332564o;

    /* renamed from: p */
    public j23.t f332565p;

    /* renamed from: q */
    public AppBrandJsBridgeBinding f332566q;

    /* renamed from: r */
    public MagicBrush f332567r;

    /* renamed from: s */
    public final ConcurrentHashMap f332568s;

    /* renamed from: t */
    public final AppBrandCommonBindingJni f332569t;

    /* renamed from: u */
    public final oh5.g f332570u;

    /* renamed from: v */
    public WxAudioNative f332571v;

    /* renamed from: w */
    public WeMediaBinding f332572w;

    /* renamed from: x */
    public final JsTouchEventHandler f332573x;

    /* renamed from: y */
    public List f332574y;

    /* renamed from: z */
    public di5.l f332575z;

    static {
        new b(null);
        ((xr.k) ((n3) bv4.n0.c(n3.class))).getClass();
        com.tencent.mm.plugin.appbrand.jsruntime.n0.b();
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        b43.g0.f11874a.a();
        y33.i.H9(y33.j.f429387e, "", "magicbrush", IMagicBrushMonitor$TimeCostScene.LOAD_SO, SystemClock.elapsedRealtime() - jElapsedRealtime, null, 1.0E-5f, 16, null);
        b43.a0 a0Var = new b43.a0();
        hg.i.f261300a = a0Var;
        w7.g.f389486a = new hg.h(a0Var);
        M = oh5.h.a(a.f332551d);
    }

    public b1(Context context, String instanceName, MBBizManager bizManager, o23.a client) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(bizManager, "bizManager");
        kotlin.jvm.internal.o.g(client, "client");
        this.f332556d = context;
        this.f332557e = instanceName;
        this.f332558f = bizManager;
        this.f332559g = client;
        this.f332560h = new m23.c(instanceName);
        this.f332563n = oh5.h.a(new c0(this));
        this.f332568s = new ConcurrentHashMap();
        this.f332569t = new AppBrandCommonBindingJni(this);
        this.f332570u = oh5.h.a(e.f332585d);
        this.f332573x = new JsTouchEventHandler();
        String strO0 = wk5.n0.o0(instanceName, "-", instanceName);
        this.A = strO0;
        this.B = oh5.h.a(a0.f332552d);
        this.C = oh5.h.a(b0.f332554d);
        this.D = 1;
        this.E = oh5.h.a(new r(this));
        this.F = oh5.h.a(new t(this));
        this.H = oh5.h.a(a1.f332553d);
        this.I = oh5.h.a(new d(this));
        k5 k5Var = (k5) ((w3) bv4.n0.c(w3.class));
        k5Var.getClass();
        List listAa = (kotlin.jvm.internal.o.b(strO0, "MagicEmojiCocos") || kotlin.jvm.internal.o.b(strO0, "MagicAdPlayable")) ? k5Var.aa() : (kotlin.jvm.internal.o.b(strO0, "MagicAdBrandService") || kotlin.jvm.internal.o.b(strO0, "MagicAdLandPage")) ? ph5.n0.r0(ph5.n0.r0(ph5.n0.r0(k5Var.aa(), k5Var.fa()), k5Var.sa()), ph5.b0.c(new w23.b(z23.a.class))) : (kotlin.jvm.internal.o.b(strO0, "MagicBrandService") || kotlin.jvm.internal.o.b(strO0, "MagicReward")) ? ph5.n0.r0(ph5.n0.r0(ph5.n0.r0(k5Var.aa(), k5Var.sa()), k5Var.ga()), k5Var.da()) : kotlin.jvm.internal.o.b(strO0, "MagicWeAppMagicBrushFrame") ? ph5.n0.r0(k5Var.aa(), k5Var.da()) : ph5.n0.r0(ph5.n0.r0(ph5.n0.r0(ph5.n0.r0(ph5.n0.r0(ph5.n0.r0(k5Var.aa(), k5Var.fa()), k5Var.sa()), k5Var.ga()), k5Var.da()), ph5.b0.c(new w23.b(z23.a.class))), ph5.b0.c(new a33.g()));
        int iC = ph5.b1.c(ph5.d0.q(listAa, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC < 16 ? 16 : iC);
        for (Object obj : listAa) {
            linkedHashMap.put(((l23.c0) obj).f(), obj);
        }
        this.f332555J = linkedHashMap;
        this.K = oh5.h.a(new c(this));
        StringBuilder sb6 = new StringBuilder("MBBizServer_");
        String instanceName2 = this.f332557e;
        kotlin.jvm.internal.o.g(instanceName2, "instanceName");
        sb6.append(wk5.n0.o0(instanceName2, "-", instanceName2).concat(wk5.p0.z0(wk5.n0.l0(instanceName2, "-", ""), 5)));
        this.L = sb6.toString();
    }

    @Override // fg.b0
    public void A(MagicBrushView view) {
        kotlin.jvm.internal.o.g(view, "view");
        n23.a aVar = (n23.a) this.f332568s.remove(Integer.valueOf(view.getVirtualElementId()));
        if (aVar != null) {
            m2.j("MicroMsg.MBRendererView", "destroy", null);
            Surface surface = aVar.f308336e;
            if (surface == null) {
                m2.s("MicroMsg.MBRendererView", "destroyService: try to destroy an empty surface", null);
            } else {
                aVar.f308336e = null;
                ng.t tVar = aVar.f308335d;
                if (tVar != null) {
                    tVar.a(surface, false);
                }
            }
            aVar.f308335d = null;
        }
        this.f332559g.c(view.getVirtualElementId());
    }

    @Override // l23.h0
    public void C(MBJsEventBase event) {
        kotlin.jvm.internal.o.g(event, "event");
        M(event.f139165d, event.f139166e);
    }

    @Override // l23.h0
    public void D(String script, ValueCallback valueCallback) {
        kotlin.jvm.internal.o.g(script, "script");
        if (this.D >= 2) {
            F().evaluateJavascript(script, valueCallback);
        } else {
            m2.e(this.L, "evaluate discard, script is ".concat(wk5.p0.y0(script, 100)), null);
        }
    }

    public final boolean E() {
        return ((Boolean) ((oh5.n) this.F).getValue()).booleanValue();
    }

    public final s23.a F() {
        s23.a aVar = this.f332564o;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.o.o("jsRuntime");
        throw null;
    }

    public final m23.a G() {
        return (m23.a) ((oh5.n) this.f332563n).getValue();
    }

    public final boolean H() {
        return ((Boolean) ((oh5.n) this.B).getValue()).booleanValue();
    }

    public final V8ScriptEvaluateRequest I(l23.g0 g0Var) {
        String str;
        if (g0Var instanceof l23.j0) {
            V8ScriptEvaluateRequest v8ScriptEvaluateRequest = new V8ScriptEvaluateRequest();
            v8ScriptEvaluateRequest.scriptType = 3;
            v8ScriptEvaluateRequest.scriptText = ((l23.j0) g0Var).f295336a;
            return v8ScriptEvaluateRequest;
        }
        if (g0Var instanceof l23.d) {
            V8ScriptEvaluateRequest v8ScriptEvaluateRequest2 = new V8ScriptEvaluateRequest();
            v8ScriptEvaluateRequest2.scriptType = 1;
            V8ScriptFileDescriptor v8ScriptFileDescriptor = new V8ScriptFileDescriptor();
            v8ScriptEvaluateRequest2.scriptFd = v8ScriptFileDescriptor;
            l23.d dVar = (l23.d) g0Var;
            v8ScriptFileDescriptor.f25624fd = dVar.f295326a.getParcelFileDescriptor().detachFd();
            v8ScriptEvaluateRequest2.scriptFd.startOffset = dVar.f295326a.getStartOffset();
            v8ScriptEvaluateRequest2.scriptFd.length = dVar.f295326a.getLength();
            return v8ScriptEvaluateRequest2;
        }
        if (!(g0Var instanceof l23.k0)) {
            throw new oh5.j();
        }
        V8ScriptEvaluateRequest v8ScriptEvaluateRequest3 = new V8ScriptEvaluateRequest();
        v8ScriptEvaluateRequest3.scriptType = 2;
        V8ScriptWxaFileDescriptor v8ScriptWxaFileDescriptor = new V8ScriptWxaFileDescriptor();
        v8ScriptEvaluateRequest3.scriptWxaFd = v8ScriptWxaFileDescriptor;
        l23.k0 k0Var = (l23.k0) g0Var;
        v8ScriptWxaFileDescriptor.wxaPkgPath = k0Var.f295338a;
        String str2 = k0Var.f295339b;
        v8ScriptWxaFileDescriptor.wxaFileName = str2;
        b43.g0.f11874a.getClass();
        kotlin.jvm.internal.o.g(str2, "str");
        if (wk5.i0.w(str2, "/", false)) {
            str2 = str2.substring(1);
            kotlin.jvm.internal.o.f(str2, "substring(...)");
        }
        v8ScriptEvaluateRequest3.scriptName = "https://mm.tencent.com/".concat(str2);
        j23.t tVar = this.f332565p;
        if (tVar == null) {
            kotlin.jvm.internal.o.o("pkgManagement");
            throw null;
        }
        String strD = tVar.d();
        if (strD.length() > 0) {
            str = strD + '_' + str2;
        } else {
            str = "";
        }
        v8ScriptEvaluateRequest3.cacheKey = str;
        v8ScriptEvaluateRequest3.cacheCategory = this.A;
        v8ScriptEvaluateRequest3.cacheType = 0;
        return v8ScriptEvaluateRequest3;
    }

    public void J(String msg, String stack, String source) throws JSONException {
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(stack, "stack");
        kotlin.jvm.internal.o.g(source, "source");
        m2.e(this.L, source + ": " + msg + '\n' + stack, null);
        String str = stack.length() == 0 ? msg : stack;
        if (this.G && wk5.n0.y(str, "illegal access", false)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(oa.b.SOURCE, source);
        jSONObject.put(StateEvent.Name.MESSAGE, msg);
        jSONObject.put("stack", stack);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        M("onJsError", string);
        this.f332559g.e("", str);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(oa.b.SOURCE, source);
        w33.e eVar = (w33.e) ((x33.i) bv4.n0.c(x33.i.class));
        String str2 = this.A;
        jSONObject2.put(str2, eVar.Ia(str2));
        Iterator it = G().f302066b.values().iterator();
        while (it.hasNext()) {
            String appid = ((m23.b) it.next()).f302068b;
            kotlin.jvm.internal.o.g(appid, "appid");
            if (kotlin.jvm.internal.o.b(appid, "wxe208ce76dfa39515")) {
                appid = "MagicLiveCard";
            } else if (kotlin.jvm.internal.o.b(appid, "wx2f3fb5db9f226462")) {
                appid = "MagicSclPublicService";
            }
            jSONObject2.put(appid, ((w33.e) ((x33.i) bv4.n0.c(x33.i.class))).Ia(appid));
        }
        y33.j jVar = y33.j.f429387e;
        String str3 = this.A;
        String string2 = jSONObject2.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        jVar.m5(str3, "js-exception", str, string2, 1.0f);
    }

    public void K() {
        m2.j(this.L, "onStarted", null);
        this.D = 4;
        this.f332569t.notifyResume();
        MagicBrush magicBrush = this.f332567r;
        if (magicBrush != null) {
            magicBrush.f();
        }
        this.f332559g.b();
        if (E()) {
            ((es1.k) ((z6) bv4.n0.c(z6.class))).da((y6) ((oh5.n) this.E).getValue());
        }
    }

    public void L() {
        if (b43.h0.a(this.D, 4)) {
            return;
        }
        ((s23.g) F()).post(new j0(this));
        ((s23.g) F()).E(10);
        com.tencent.mm.plugin.appbrand.jsruntime.b bVar = ((s23.g) F()).f351500d;
        if (bVar == null) {
            kotlin.jvm.internal.o.o("rt");
            throw null;
        }
        bVar.pause();
        ((s23.g) F()).m(new i0(this));
        this.D = 8;
    }

    public void M(String event, String data) {
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(data, "data");
        if (this.D < 2) {
            m2.e(this.L, "event " + event + " discard, data = " + wk5.p0.y0(data, 100), null);
            return;
        }
        AppBrandJsBridgeBinding appBrandJsBridgeBinding = this.f332566q;
        if (appBrandJsBridgeBinding == null) {
            kotlin.jvm.internal.o.o("jsBridge");
            throw null;
        }
        b43.g0.f11874a.getClass();
        appBrandJsBridgeBinding.subscribeHandler(event, data, 0, "{\"nativeTime\": " + System.currentTimeMillis() + '}');
    }

    public final void N() throws SecurityException, IllegalArgumentException {
        ((s23.g) F()).m(new o0(this));
        ((s23.g) F()).E(-8);
        com.tencent.mm.plugin.appbrand.jsruntime.b bVar = ((s23.g) F()).f351500d;
        if (bVar != null) {
            bVar.resume();
        } else {
            kotlin.jvm.internal.o.o("rt");
            throw null;
        }
    }

    public void O() {
        if (b43.h0.a(this.D, 8)) {
            return;
        }
        N();
        ((s23.g) F()).post(new p0(this));
        this.D = 4;
    }

    public void P(final di5.a r16) {
        kotlin.jvm.internal.o.g(r16, "r");
        F().post(new Runnable(r16) { // from class: q23.q0

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.a f332640d;

            {
                kotlin.jvm.internal.o.g(r16, "function");
                this.f332640d = r16;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f332640d.invoke();
            }
        });
    }

    public void Q(MBBuildConfig config) {
        kotlin.jvm.internal.o.g(config, "config");
        m2.j(this.L, "setupConfig", null);
        this.f332561i = config;
        p4 p4Var = p4.f139357a;
        String instanceName = this.f332557e;
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        Set set = p4.f139361e;
        synchronized (set) {
            set.add(instanceName);
            p4.f139360d = p4Var.a(set);
        }
        b43.g0.f11874a.b(this.f332557e, new w0(this, config));
    }

    public boolean R(int i16) {
        return i16 == 1;
    }

    public void S() {
        oh5.f0 f0Var;
        m2.j(this.L, "start", null);
        z0 z0Var = new z0(this);
        if (!H()) {
            j23.t tVar = this.f332565p;
            if (tVar != null) {
                tVar.f(z0Var);
                return;
            } else {
                kotlin.jvm.internal.o.o("pkgManagement");
                throw null;
            }
        }
        synchronized (this) {
            List list = this.f332574y;
            if (list != null) {
                z0Var.invoke(list);
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.j(this.L, "hy: parallel reading not ready. pending wait", null);
                this.f332575z = z0Var;
            }
            this.f332574y = null;
        }
    }

    @Override // ek.a
    public void a() {
        ((s23.g) F()).a();
    }

    @Override // ek.a
    public boolean d() {
        return ((s23.g) F()).d();
    }

    @Override // ek.a
    public String g(int i16, long j16, long j17, long j18) {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // ek.a
    public ByteBuffer h(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        return null;
    }

    @Override // ek.a
    public boolean j(String moduleName, String paramsJson) {
        kotlin.jvm.internal.o.g(moduleName, "moduleName");
        kotlin.jvm.internal.o.g(paramsJson, "paramsJson");
        m2.j(this.L, "lazy load module ".concat(moduleName), null);
        int iHashCode = moduleName.hashCode();
        if (iHashCode != -1809564299) {
            if (iHashCode != -1425794666) {
                if (iHashCode == -937619447 && moduleName.equals("Profiler")) {
                    if (this.f332567r != null) {
                        return true;
                    }
                    P(new n(this));
                    kotlin.jvm.internal.o.d(this.f332567r);
                    return true;
                }
            } else if (moduleName.equals("WeMedia")) {
                synchronized (b43.g0.f11874a) {
                    if (!b43.g0.f11878e) {
                        m2.j("MBServerUtil", "start load wemedia so", null);
                        hg.d.b("c++_shared");
                        hg.d.b("voipVideoCodec");
                        hg.d.b("xffmpeg");
                        hg.d.b("mmmedia");
                        hg.d.b("wemedia");
                        m2.j("MBServerUtil", "load wemedia so done", null);
                        b43.g0.f11878e = true;
                    }
                }
                String str = this.L;
                m2.j(str, "initWeMedia", null);
                if (this.f332572w != null) {
                    return true;
                }
                ha5.c.f260380b = new v();
                ha5.g.f260381a = new w();
                String str2 = w6.i(q7.b("magicPath"), true) + "/wemedia/";
                WeMediaBinding weMediaBinding = new WeMediaBinding(this.f332556d);
                weMediaBinding.init(((s23.g) F()).Q(), ((s23.g) F()).L(), ((s23.g) F()).B(), str2, new x(this));
                this.f332572w = weMediaBinding;
                m2.j(str, "initWeMedia done", null);
                return true;
            }
        } else if (moduleName.equals("WXAUDIO")) {
            synchronized (b43.g0.f11874a) {
                if (!b43.g0.f11877d) {
                    m2.j("MBServerUtil", "start load web audio so", null);
                    hg.d.b("c++_shared");
                    hg.d.b("xffmpeg");
                    hg.d.b("wxaudio");
                    m2.j("MBServerUtil", "load web audio so done", null);
                    WxAudioNative.initAndroidAssetMgr(a3.f181960a.getAssets());
                    b43.g0.f11877d = true;
                }
            }
            WxAudioNative wxAudioNative = new WxAudioNative(((s23.g) F()).Q(), ((s23.g) F()).L(), ((s23.g) F()).B());
            wxAudioNative.InitCallBack(new z(this));
            this.f332571v = wxAudioNative;
            return true;
        }
        return false;
    }

    @Override // ek.a
    public BatchRequestWxaFileDescriptorsResponse k(String[] strArr, Map map) {
        boolean z16 = true;
        if (strArr != null) {
            if (!(strArr.length == 0)) {
                z16 = false;
            }
        }
        if (z16) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            j23.t tVar = this.f332565p;
            if (tVar == null) {
                kotlin.jvm.internal.o.o("pkgManagement");
                throw null;
            }
            l23.k0 k0VarC = tVar.c(str, map);
            if (k0VarC != null) {
                arrayList.add(k0VarC);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        BatchRequestWxaFileDescriptorsResponse batchRequestWxaFileDescriptorsResponse = new BatchRequestWxaFileDescriptorsResponse();
        batchRequestWxaFileDescriptorsResponse.keyPath = (String) ((oh5.n) this.H).getValue();
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            l23.k0 k0Var = (l23.k0) it.next();
            com.tencent.mm.appbrand.commonjni.V8ScriptWxaFileDescriptor v8ScriptWxaFileDescriptor = new com.tencent.mm.appbrand.commonjni.V8ScriptWxaFileDescriptor();
            v8ScriptWxaFileDescriptor.wxaFileName = k0Var.f295339b;
            v8ScriptWxaFileDescriptor.wxaPkgPath = k0Var.f295338a;
            arrayList2.add(v8ScriptWxaFileDescriptor);
        }
        batchRequestWxaFileDescriptorsResponse.fds = (com.tencent.mm.appbrand.commonjni.V8ScriptWxaFileDescriptor[]) arrayList2.toArray(new com.tencent.mm.appbrand.commonjni.V8ScriptWxaFileDescriptor[0]);
        return batchRequestWxaFileDescriptorsResponse;
    }

    @Override // o23.d
    public void l(int i16) {
        m2.j(this.L, "destroy with " + i16 + " localStatus:" + this.D, null);
        O();
        if (E()) {
            ((es1.k) ((z6) bv4.n0.c(z6.class))).fa((y6) ((oh5.n) this.E).getValue());
        }
        if (this.D >= 2) {
            s23.a aVarF = F();
            final s sVar = new s(this, i16);
            s23.g gVar = (s23.g) aVarF;
            if (kotlin.jvm.internal.o.b(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ia("clicfg_magicbrush_enable_before_destroy", ""), "")) {
                com.tencent.mm.plugin.appbrand.jsruntime.b bVar = gVar.f351500d;
                if (bVar == null) {
                    kotlin.jvm.internal.o.o("rt");
                    throw null;
                }
                bVar.r(new com.tencent.mm.plugin.appbrand.jsruntime.x(sVar) { // from class: s23.e

                    /* renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ di5.a f351498d;

                    {
                        o.g(sVar, "function");
                        this.f351498d = sVar;
                    }

                    @Override // com.tencent.mm.plugin.appbrand.jsruntime.x
                    public final /* synthetic */ void onDestroy() {
                        this.f351498d.invoke();
                    }
                });
            } else {
                com.tencent.mm.plugin.appbrand.jsruntime.b bVar2 = gVar.f351500d;
                if (bVar2 == null) {
                    kotlin.jvm.internal.o.o("rt");
                    throw null;
                }
                bVar2.j0(new com.tencent.mm.plugin.appbrand.jsruntime.x(sVar) { // from class: s23.e

                    /* renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ di5.a f351498d;

                    {
                        o.g(sVar, "function");
                        this.f351498d = sVar;
                    }

                    @Override // com.tencent.mm.plugin.appbrand.jsruntime.x
                    public final /* synthetic */ void onDestroy() {
                        this.f351498d.invoke();
                    }
                });
            }
            s23.g gVar2 = (s23.g) F();
            com.tencent.mm.plugin.appbrand.jsruntime.b bVar3 = gVar2.f351500d;
            if (bVar3 == null) {
                kotlin.jvm.internal.o.o("rt");
                throw null;
            }
            bVar3.resume();
            com.tencent.mm.plugin.appbrand.jsruntime.b bVar4 = gVar2.f351500d;
            if (bVar4 != null) {
                bVar4.j(new s23.d(gVar2), false);
            } else {
                kotlin.jvm.internal.o.o("rt");
                throw null;
            }
        }
    }

    @Override // fg.b0
    public void m(MagicBrushView view, float[] left, float[] top, float[] width, float[] height) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(left, "left");
        kotlin.jvm.internal.o.g(top, "top");
        kotlin.jvm.internal.o.g(width, "width");
        kotlin.jvm.internal.o.g(height, "height");
        m2.j(this.L, "onSetTouchableRectList: count = " + left.length, null);
        this.f332559g.l(view.getVirtualElementId(), left, top, width, height);
    }

    @Override // ek.a
    public String[] n() {
        return (String[]) ((oh5.n) this.K).getValue();
    }

    @Override // ek.a
    public void o(int i16) {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    public void onCreated() {
        com.tencent.mm.plugin.appbrand.jsruntime.w wVar;
        m2.j(this.L, "onCreated", null);
        AppBrandJsBridgeBinding appBrandJsBridgeBinding = this.f332566q;
        if (appBrandJsBridgeBinding == null) {
            kotlin.jvm.internal.o.o("jsBridge");
            throw null;
        }
        appBrandJsBridgeBinding.createRuntime(((s23.g) F()).Q(), ((s23.g) F()).L(), "JSBridge", true);
        AppBrandJsBridgeBinding appBrandJsBridgeBinding2 = this.f332566q;
        if (appBrandJsBridgeBinding2 == null) {
            kotlin.jvm.internal.o.o("jsBridge");
            throw null;
        }
        appBrandJsBridgeBinding2.setJsExceptionCallback(new f0(this));
        this.D = 2;
        com.tencent.mm.plugin.appbrand.jsruntime.b bVar = ((s23.g) F()).f351500d;
        if (bVar == null) {
            kotlin.jvm.internal.o.o("rt");
            throw null;
        }
        bVar.evaluateJavascript("\n        JSBridge.on(\"onJsError\", function(res) {\n            if (res.stack == '') {\n                console.error(res.message);\n            } else {\n                console.error(res.stack);\n            }\n        });\n        JSBridge.on('devtools:receive', function(msg) {\n            const devtools = global.DevtoolsMessage;\n            if (devtools && devtools.onreceive) {\n                devtools.onreceive.call(devtools, msg);\n            }\n        });\n    ", null);
        if (E() && (wVar = (com.tencent.mm.plugin.appbrand.jsruntime.w) ((s23.g) F()).r0(com.tencent.mm.plugin.appbrand.jsruntime.w.class)) != null) {
            fk.q0 q0VarX0 = ((com.tencent.mm.plugin.appbrand.jsruntime.n) wVar).x0();
            q0VarX0.getClass();
            ((fk.a) q0VarX0.f230072b).h(new q0$$a(q0VarX0, "_console"), false);
        }
        com.tencent.mm.plugin.appbrand.jsruntime.b bVar2 = ((s23.g) F()).f351500d;
        if (bVar2 == null) {
            kotlin.jvm.internal.o.o("rt");
            throw null;
        }
        bVar2.pause();
        this.f332559g.onCreated();
    }

    public void onDestroy(int i16) {
        m2.j(this.L, "onDestroy, reason " + i16, null);
        this.D = 1;
        if (R(i16)) {
            this.f332559g.onDestroy();
        }
        j23.t tVar = this.f332565p;
        if (tVar == null) {
            kotlin.jvm.internal.o.o("pkgManagement");
            throw null;
        }
        tVar.release();
        this.f332558f.c();
        AppBrandJsBridgeBinding appBrandJsBridgeBinding = this.f332566q;
        if (appBrandJsBridgeBinding == null) {
            kotlin.jvm.internal.o.o("jsBridge");
            throw null;
        }
        appBrandJsBridgeBinding.destroyRuntime();
        ((BufferURLManager) ((oh5.n) this.f332570u).getValue()).b();
        synchronized (this) {
            MagicBrush magicBrush = this.f332567r;
            if (magicBrush != null) {
                magicBrush.r();
            }
        }
        this.f332569t.notifyDestroy();
        WxAudioNative wxAudioNative = this.f332571v;
        if (wxAudioNative != null) {
            wxAudioNative.destroyWebAudioContext();
        }
        WeMediaBinding weMediaBinding = this.f332572w;
        if (weMediaBinding != null) {
            weMediaBinding.uint();
        }
        p4 p4Var = p4.f139357a;
        String instanceName = this.f332557e;
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        Set set = p4.f139361e;
        synchronized (set) {
            set.remove(instanceName);
            p4.f139360d = p4Var.a(set);
        }
    }

    @Override // fg.b0
    public MagicBrushView q() {
        MagicBrush magicBrush = this.f332567r;
        kotlin.jvm.internal.o.d(magicBrush);
        n23.a aVar = new n23.a(this.f332556d, magicBrush);
        ConcurrentHashMap concurrentHashMap = this.f332568s;
        MagicBrushView magicBrushView = aVar.f308337f;
        concurrentHashMap.put(Integer.valueOf(magicBrushView.getVirtualElementId()), aVar);
        return magicBrushView;
    }

    @Override // fg.b0
    public void r(MagicBrushView view, int i16, int i17, int i18, int i19, int i26) {
        kotlin.jvm.internal.o.g(view, "view");
        this.f332559g.h(view.getVirtualElementId(), i16, i17, i18, i19, i26);
    }

    @Override // o23.d
    public void setMute(boolean z16) {
        ((s23.g) F()).m(new r0(this, z16));
    }

    @Override // ek.a
    public String u(String api, String data, String privateData, int i16, boolean z16, int i17, int i18) {
        Object next;
        kotlin.jvm.internal.o.g(api, "api");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(privateData, "privateData");
        String str = this.L;
        if (this.D == 1) {
            m2.e(str, "invoke jsapi " + api + " after destroy with data: " + data, null);
            AppBrandJsBridgeBinding appBrandJsBridgeBinding = this.f332566q;
            if (appBrandJsBridgeBinding != null) {
                appBrandJsBridgeBinding.invokeCallbackHandler(i16, "{\"errMsg\":\"Not handled\", \"errCode\": -1}", se.b(null));
                return "";
            }
            kotlin.jvm.internal.o.o("jsBridge");
            throw null;
        }
        Map map = (Map) ((oh5.n) this.I).getValue();
        if (map != null && ((String) map.get(api)) != null) {
            m2.e(this.L, "invoke jsapi " + api + " have not permission", null);
            AppBrandJsBridgeBinding appBrandJsBridgeBinding2 = this.f332566q;
            if (appBrandJsBridgeBinding2 != null) {
                appBrandJsBridgeBinding2.invokeCallbackHandler(i16, "{\"errMsg\":\"no permission\", \"errCode\": -5}", se.b(null));
                return "";
            }
            kotlin.jvm.internal.o.o("jsBridge");
            throw null;
        }
        try {
            l23.c0 c0Var = (l23.c0) ((LinkedHashMap) this.f332555J).get(api);
            if (c0Var != null) {
                if (c0Var instanceof l23.b0) {
                    l23.b0 b0VarQ = ((l23.b0) c0Var).q();
                    b0VarQ.f295323a = this;
                    b0VarQ.o(this.f332560h);
                    b0VarQ.f295320d = new d0(this, i16);
                    b0VarQ.s(new l23.a0(data));
                    return "";
                }
                if (!(c0Var instanceof l23.d0)) {
                    throw new IllegalAccessError("Illegal jsapi");
                }
                c0Var.f295323a = this;
                c0Var.o(this.f332560h);
                String strA = ((l23.d0) c0Var).q(new l23.a0(data)).a();
                c0Var.f295323a = null;
                AppBrandJsBridgeBinding appBrandJsBridgeBinding3 = this.f332566q;
                if (appBrandJsBridgeBinding3 != null) {
                    appBrandJsBridgeBinding3.invokeCallbackHandler(i16, strA, se.b(null));
                    return "";
                }
                kotlin.jvm.internal.o.o("jsBridge");
                throw null;
            }
            MBBuildConfig mBBuildConfig = this.f332561i;
            if (mBBuildConfig == null) {
                kotlin.jvm.internal.o.o("config");
                throw null;
            }
            Iterator it = mBBuildConfig.f139127d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.o.b(((oh5.l) next).f319907d, api)) {
                    break;
                }
            }
            oh5.l lVar = (oh5.l) next;
            if (lVar == null) {
                j23.j jVar = this.f332562m;
                if (jVar != null) {
                    ((MBAppBrandAdaptor) jVar).f(api, data, privateData, i16);
                    return "";
                }
                kotlin.jvm.internal.o.o("mbAdaptor");
                throw null;
            }
            if (!((Boolean) lVar.f319908e).booleanValue()) {
                this.f332559g.d(api, data, privateData, i16);
                return "";
            }
            AppBrandJsBridgeBinding appBrandJsBridgeBinding4 = this.f332566q;
            if (appBrandJsBridgeBinding4 != null) {
                appBrandJsBridgeBinding4.invokeCallbackHandler(i16, this.f332559g.k(api, data, privateData), se.b(null));
                return "";
            }
            kotlin.jvm.internal.o.o("jsBridge");
            throw null;
        } catch (Exception e16) {
            m2.n(this.L, e16, "Catch jsapi exception " + api + ", data = " + data, new Object[0]);
            ((rd5.t0) rd5.t0.f344539d).B(new e0(e16));
            return "{\"errMsg\":\"jsapi exception\", \"errCode\": -4}";
        }
    }

    @Override // ek.a
    public ByteBuffer w(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        b43.g0 g0Var = b43.g0.f11874a;
        j23.t tVar = this.f332565p;
        if (tVar != null) {
            return g0Var.c(tVar, path);
        }
        kotlin.jvm.internal.o.o("pkgManagement");
        throw null;
    }

    @Override // ek.a
    public String x(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        j23.t tVar = this.f332565p;
        if (tVar != null) {
            return tVar.a(str);
        }
        kotlin.jvm.internal.o.o("pkgManagement");
        throw null;
    }

    @Override // fg.b0
    public void y(MagicBrushView view, int i16, int i17, int i18, int i19, int i26) {
        kotlin.jvm.internal.o.g(view, "view");
        this.f332559g.f(view.getVirtualElementId(), i16, i17, i18, i19, i26);
    }

    @Override // ek.a
    public void z(int i16, String msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        if (E()) {
            ((es1.k) ((z6) bv4.n0.c(z6.class))).ga((y6) ((oh5.n) this.E).getValue(), msg);
        }
    }
}
