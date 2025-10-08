package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import com.tencent.mm.plugin.appbrand.jsapi.m$$a;
import com.tencent.mm.plugin.appbrand.jsapi.m$$c;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.Future;
import java.util.function.UnaryOperator;
import org.json.JSONObject;
import v55.k$$b;

/* loaded from: classes8.dex */
public abstract class m implements l {

    /* renamed from: f */
    public xd5.a f76745f;

    /* renamed from: h */
    public volatile k f76747h;

    /* renamed from: q */
    public boolean f76753q;

    /* renamed from: d */
    public final com.tencent.mm.plugin.appbrand.jsruntime.t[] f76743d = {null};

    /* renamed from: g */
    public final v55.f f76746g = new v55.f();

    /* renamed from: i */
    public final v55.n0 f76748i = new v55.n0(new m$$b());

    /* renamed from: m */
    public final ConcurrentLinkedDeque f76749m = new ConcurrentLinkedDeque();

    /* renamed from: p */
    public final re f76752p = new re();

    /* renamed from: r */
    public final SparseArray f76754r = new SparseArray(5);

    /* renamed from: s */
    public i f76755s = new r(this);

    /* renamed from: t */
    public boolean f76756t = false;

    /* renamed from: u */
    public final ConcurrentHashMap f76757u = new ConcurrentHashMap();

    /* renamed from: n */
    public final LinkedHashSet f76750n = new LinkedHashSet();

    /* renamed from: e */
    public h0 f76744e = H();

    /* renamed from: o */
    public final wg0.e f76751o = new wg0.e();

    public m() {
        n nVar = new n(this);
        wc.c cVar = wc.e.f390418a;
        if (cVar != null) {
            cVar.a(nVar);
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        this.f76753q = false;
    }

    public static JSONObject D(m mVar, String str) {
        mVar.getClass();
        if (TextUtils.isEmpty(str)) {
            return new JSONObject();
        }
        try {
            return new JSONObject(str);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandComponentImpl", e16.getMessage(), null);
            return null;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public uc.b B(Class cls) {
        if (cls == null) {
            return null;
        }
        uc.b bVarA = (uc.b) this.f76751o.b(cls);
        if (bVarA != null || (bVarA = uc.f.a(cls)) == null || cls.isAssignableFrom(bVarA.getClass())) {
            return bVarA;
        }
        return null;
    }

    public abstract String C();

    public void E(int i16, String str, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var) {
        com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var2;
        if (c0Var == null) {
            synchronized (this.f76754r) {
                int iIndexOfKey = this.f76754r.indexOfKey(i16);
                if (iIndexOfKey >= 0) {
                    c0Var2 = (com.tencent.mm.plugin.appbrand.jsruntime.c0) this.f76754r.valueAt(iIndexOfKey);
                    this.f76754r.removeAt(iIndexOfKey);
                } else {
                    c0Var2 = null;
                }
            }
            c0Var = c0Var2 != null ? c0Var2 : getF139120e();
        }
        if (c0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandComponentImpl", "callback but get NULL JsRuntime, callbackId:%d", Integer.valueOf(i16));
            return;
        }
        if (!c(null, c0Var)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandComponentImpl", "callback but destroyed, callbackId %d", Integer.valueOf(i16));
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            str = "{}";
        }
        if (this.f76757u.containsKey(Integer.valueOf(i16))) {
            k kVar = this.f76747h;
            if (kVar == null) {
                return;
            }
            kVar.d(i16, str);
            return;
        }
        com.tencent.mm.plugin.appbrand.jsruntime.b0 b0Var = c0Var instanceof com.tencent.mm.plugin.appbrand.jsruntime.t ? (com.tencent.mm.plugin.appbrand.jsruntime.b0) ((com.tencent.mm.plugin.appbrand.jsruntime.t) c0Var).r0(com.tencent.mm.plugin.appbrand.jsruntime.b0.class) : null;
        if (b0Var != null) {
            com.tencent.mm.plugin.appbrand.jsruntime.n nVar = (com.tencent.mm.plugin.appbrand.jsruntime.n) b0Var;
            ((fk.a) nVar.h0()).h(new com.tencent.mm.plugin.appbrand.jsruntime.l(nVar, i16, str, se.b(null)), false);
        } else {
            c0Var.evaluateJavascript(String.format(Locale.US, "typeof %s !== 'undefined' && %s.invokeCallbackHandler(%d, %s, %s)", "WeixinJSCoreAndroid", "WeixinJSCoreAndroid", Integer.valueOf(i16), str, se.b(null)), null);
        }
        k kVar2 = this.f76747h;
        if (kVar2 == null) {
            return;
        }
        kVar2.d(i16, str);
    }

    public void F() {
        com.tencent.mm.plugin.appbrand.jsruntime.t tVar;
        xd5.a aVar = this.f76745f;
        if (aVar != null) {
            aVar.removeCallbacksAndMessages(null);
            this.f76745f.getLooper().quit();
        }
        try {
            h0 h0Var = this.f76744e;
            if (h0Var != null) {
                h0Var.f76480a = null;
            }
            this.f76744e = null;
            v55.f fVar = this.f76746g;
            m$$a m__a = new m$$a(this);
            fVar.f378917c.set(true);
            final v55.k kVar = (v55.k) fVar.f378916b;
            Object andUpdate = kVar.f378927b.getAndUpdate(new UnaryOperator() { // from class: v55.k$$a
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    kVar.f378926a.set(false);
                    return null;
                }
            });
            if (andUpdate != null) {
                G((Map) andUpdate);
            } else {
                fVar.f378918d = m__a;
            }
            this.f76747h = ne.f77517a;
            this.f76755s = l1.f76568a;
            synchronized (this.f76743d) {
                com.tencent.mm.plugin.appbrand.jsruntime.t[] tVarArr = this.f76743d;
                tVar = tVarArr[0];
                tVarArr[0] = null;
            }
            if (tVar != null) {
                tVar.destroy();
            }
        } catch (Throwable th6) {
            this.f76744e = null;
            throw th6;
        }
    }

    public void G(Map map) {
        map.clear();
    }

    public h0 H() {
        return new h0(this);
    }

    public abstract Map I();

    public boolean J() {
        return false;
    }

    public abstract com.tencent.mm.plugin.appbrand.jsruntime.t K();

    public final xd5.a L() {
        if (this.f76745f == null) {
            int i16 = wd5.i.f391268b;
            HandlerThread handlerThreadA = wd5.f.a("AppBrandAsyncJSThread", 5);
            handlerThreadA.start();
            this.f76745f = new com.tencent.mm.sdk.platformtools.q3(handlerThreadA.getLooper());
        }
        return this.f76745f;
    }

    public final void M() {
        final m$$c m__c = new m$$c(this);
        if (J()) {
            final v55.f fVar = this.f76746g;
            if (((v55.k) fVar.f378916b).f378926a.get()) {
                return;
            }
            Future[] futureArr = fVar.f378915a;
            if (futureArr[0] == null) {
                synchronized (futureArr) {
                    Future[] futureArr2 = fVar.f378915a;
                    if (futureArr2[0] == null) {
                        futureArr2[0] = ((rd5.t0) rd5.t0.f344539d).c(new Callable() { // from class: v55.f$$a
                            @Override // java.util.concurrent.Callable
                            public final Object call() throws Exception {
                                ConcurrentHashMap concurrentHashMap;
                                f fVar2 = fVar;
                                h hVar = m__c;
                                fVar2.getClass();
                                try {
                                    if (fVar2.f378917c.get()) {
                                        return null;
                                    }
                                    com.tencent.mm.plugin.appbrand.jsapi.m mVar = ((m$$c) hVar).f76759a;
                                    mVar.getClass();
                                    try {
                                        concurrentHashMap = new ConcurrentHashMap(mVar.I());
                                    } catch (NullPointerException unused) {
                                        m2.e("MicroMsg.AppBrandComponentImpl", "!! get NULL jsApiPool when createJsApiPool() called, make sure your logic !!", null);
                                        concurrentHashMap = null;
                                    }
                                    if (!fVar2.f378917c.get()) {
                                        k kVar = (k) fVar2.f378916b;
                                        kVar.f378927b.getAndUpdate(new k$$b(kVar, concurrentHashMap));
                                        return concurrentHashMap;
                                    }
                                    if (concurrentHashMap == null || fVar2.f378918d == null) {
                                        return null;
                                    }
                                    ((m$$a) fVar2.f378918d).f76758a.G(concurrentHashMap);
                                    return null;
                                } catch (Exception e16) {
                                    if ((e16 instanceof CancellationException) || (e16 instanceof InterruptedException)) {
                                        return null;
                                    }
                                    throw e16;
                                }
                            }
                        });
                    }
                }
                return;
            }
            return;
        }
        v55.f fVar2 = this.f76746g;
        if (((v55.k) fVar2.f378916b).f378926a.get()) {
            return;
        }
        Future[] futureArr3 = fVar2.f378915a;
        ConcurrentHashMap concurrentHashMap = null;
        if (futureArr3[0] != null) {
            synchronized (futureArr3) {
                Future future = fVar2.f378915a[0];
                if (future != null) {
                    future.cancel(true);
                    fVar2.f378915a[0] = null;
                }
            }
        }
        v55.j jVar = fVar2.f378916b;
        try {
            concurrentHashMap = new ConcurrentHashMap(I());
        } catch (NullPointerException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandComponentImpl", "!! get NULL jsApiPool when createJsApiPool() called, make sure your logic !!", null);
        }
        v55.k kVar = (v55.k) jVar;
        kVar.f378927b.getAndUpdate(new k$$b(kVar, concurrentHashMap));
    }

    public final void N() {
        synchronized (this.f76743d) {
            com.tencent.mm.plugin.appbrand.jsruntime.t[] tVarArr = this.f76743d;
            if (tVarArr[0] == null) {
                tVarArr[0] = K();
                this.f76743d[0].addJavascriptInterface(this.f76744e, "WeixinJSCore");
                if (!TextUtils.isEmpty("(function (global) {\n        if (!Object.assign) {\n            Object.defineProperty(Object, \"assign\", {\n                enumerable: false,\n                configurable: true,\n                writable: true,\n                value: function (target, firstSource) {\n                    \"use strict\";\n                    if (target === undefined || target === null)\n                        throw new TypeError(\"Cannot convert first argument to object\");\n                    var to = Object(target);\n                    for (var i = 1; i < arguments.length; i++) {\n                        var nextSource = arguments[i];\n                        if (nextSource === undefined || nextSource === null) continue;\n                        var keysArray = Object.keys(Object(nextSource));\n                        for (var nextIndex = 0, len = keysArray.length; nextIndex < len; nextIndex++) {\n                            var nextKey = keysArray[nextIndex];\n                            var desc = Object.getOwnPropertyDescriptor(nextSource, nextKey);\n                            if (desc !== undefined && desc.enumerable) to[nextKey] = nextSource[nextKey];\n                        }\n                    }\n                    return to;\n                }\n            });\n        }\n})(this);")) {
                    this.f76743d[0].evaluateJavascript("(function (global) {\n        if (!Object.assign) {\n            Object.defineProperty(Object, \"assign\", {\n                enumerable: false,\n                configurable: true,\n                writable: true,\n                value: function (target, firstSource) {\n                    \"use strict\";\n                    if (target === undefined || target === null)\n                        throw new TypeError(\"Cannot convert first argument to object\");\n                    var to = Object(target);\n                    for (var i = 1; i < arguments.length; i++) {\n                        var nextSource = arguments[i];\n                        if (nextSource === undefined || nextSource === null) continue;\n                        var keysArray = Object.keys(Object(nextSource));\n                        for (var nextIndex = 0, len = keysArray.length; nextIndex < len; nextIndex++) {\n                            var nextKey = keysArray[nextIndex];\n                            var desc = Object.getOwnPropertyDescriptor(nextSource, nextKey);\n                            if (desc !== undefined && desc.enumerable) to[nextKey] = nextSource[nextKey];\n                        }\n                    }\n                    return to;\n                }\n            });\n        }\n})(this);", null);
                }
                V();
            }
        }
    }

    public final String O(j0 j0Var, String str, String str2, int i16, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var, Looper looper) {
        if (!c(j0Var.k(), c0Var)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandComponentImpl", "invoke log[%s] api[%s], callbackId[%d], component not running", C(), j0Var.k(), Integer.valueOf(i16));
            return S(j0Var.k(), "fail:interrupted");
        }
        q qVar = new q(this, str, j0Var, str2, i16, c0Var, looper);
        k kVar = this.f76747h;
        if (!(kVar != null && kVar.c(j0Var, str, str2, i16, qVar))) {
            qVar.a();
        }
        return !TextUtils.isEmpty(qVar.f78553a) ? qVar.f78553a : "";
    }

    public final String P(String str, String str2, String str3, int i16) {
        return Q(str, str2, str3, i16, false, null, -1);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String Q(java.lang.String r16, java.lang.String r17, java.lang.String r18, int r19, boolean r20, com.tencent.mm.plugin.appbrand.jsruntime.c0 r21, int r22) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.m.Q(java.lang.String, java.lang.String, java.lang.String, int, boolean, com.tencent.mm.plugin.appbrand.jsruntime.c0, int):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String R(j0 j0Var, JSONObject jSONObject, JSONObject jSONObject2, int i16, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var) {
        try {
            if (j0Var instanceof z0) {
                return j0Var.m() ? ((z0) j0Var).A(this, jSONObject, c0Var) : ((z0) j0Var).z(this, jSONObject);
            }
            if (!(j0Var instanceof f)) {
                return "";
            }
            String strU = U(j0Var, jSONObject);
            if (strU == null) {
                if (j0Var instanceof g) {
                    ((g) j0Var).i(new oe(c0Var, this, jSONObject, jSONObject2, i16));
                } else if (j0Var.m()) {
                    ((f) j0Var).B(this, jSONObject, i16, c0Var);
                } else {
                    ((f) j0Var).A(this, jSONObject, i16);
                }
            }
            return strU;
        } catch (ClassCastException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandComponentImpl", e16, e16.getMessage(), new Object[0]);
            return j0Var.o("fail:internal error invalid js component");
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandComponentImpl", "invokeTheJsApi with name[%s], get exception %s", j0Var, th6);
            throw th6;
        }
    }

    public String S(String str, String str2) {
        HashMap map = new HashMap();
        map.put("errMsg", str + ":" + str2);
        return new JSONObject(map).toString();
    }

    public abstract f0 T(Class cls);

    public final String U(j0 j0Var, JSONObject jSONObject) {
        if (com.tencent.mm.plugin.appbrand.utils.u3.c(getF139120e(), j0Var, jSONObject, (com.tencent.mm.plugin.appbrand.utils.s3) b(com.tencent.mm.plugin.appbrand.utils.s3.class)) == com.tencent.mm.plugin.appbrand.utils.t3.FAIL_SIZE_EXCEED_LIMIT) {
            return j0Var.o("fail:convert native buffer parameter fail. native buffer exceed size limit.");
        }
        return null;
    }

    public void V() {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void a(int i16, String str) {
        E(i16, str, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public f0 b(Class cls) {
        f0 f0VarT;
        ConcurrentLinkedDeque concurrentLinkedDeque = this.f76749m;
        Iterator itDescendingIterator = concurrentLinkedDeque.descendingIterator();
        while (true) {
            if (!itDescendingIterator.hasNext()) {
                f0VarT = null;
                break;
            }
            f0VarT = (f0) itDescendingIterator.next();
            if (cls.isInstance(f0VarT)) {
                break;
            }
        }
        if (f0VarT == null && (f0VarT = T(cls)) != null) {
            concurrentLinkedDeque.add(f0VarT);
        }
        if (f0VarT != null) {
            return f0VarT;
        }
        try {
            f0 f0Var = (f0) new hn5.b(cls, cls).c().f263458b;
            if (f0Var != null) {
                try {
                    concurrentLinkedDeque.add(f0Var);
                } catch (Exception unused) {
                    f0VarT = f0Var;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandComponentImpl", "Make sure %s has default constructor", cls.getName());
                    return f0VarT;
                }
            }
            return f0Var;
        } catch (Exception unused2) {
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public final boolean c(String str, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var) {
        if (c0Var == null) {
            c0Var = getF139120e();
        }
        i iVar = this.f76755s;
        if (iVar != null) {
            return iVar.c(str, c0Var);
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public final void g(String str, String str2) {
        e(str, str2, 0);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public final xd5.a getAsyncHandler() {
        return L();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public k getInterceptor() {
        return this.f76747h;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public re getInvokeCostManager() {
        return this.f76752p;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    /* renamed from: getJsRuntime */
    public final com.tencent.mm.plugin.appbrand.jsruntime.t getF139120e() {
        com.tencent.mm.plugin.appbrand.jsruntime.t tVar;
        com.tencent.mm.plugin.appbrand.jsruntime.t[] tVarArr = this.f76743d;
        com.tencent.mm.plugin.appbrand.jsruntime.t tVar2 = tVarArr[0];
        if (tVar2 != null) {
            return tVar2;
        }
        synchronized (tVarArr) {
            tVar = this.f76743d[0];
        }
        return tVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void j(m5 m5Var, int[] iArr) {
        d(m5Var.k(), m5Var.o(), iArr);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public final j0 t(String str) {
        Map map = (Map) this.f76746g.a();
        if (map != null) {
            return (j0) map.get(str);
        }
        if (this.f76753q && isRunning()) {
            throw null;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public final void w(m5 m5Var) {
        m5Var.p(this).m();
    }
}
