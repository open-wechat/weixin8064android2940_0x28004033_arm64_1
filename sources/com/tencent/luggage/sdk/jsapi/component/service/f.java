package com.tencent.luggage.sdk.jsapi.component.service;

import android.content.res.AssetFileDescriptor;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseIntArray;
import android.webkit.JavascriptInterface;
import com.tencent.mm.appbrand.commonjni.AppBrandCommonBindingJni;
import com.tencent.mm.plugin.appbrand.appcache.a4;
import com.tencent.mm.plugin.appbrand.appcache.f6;
import com.tencent.mm.plugin.appbrand.appcache.u9;
import com.tencent.mm.plugin.appbrand.appcache.x3;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.ff;
import com.tencent.mm.plugin.appbrand.jsapi.ue;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import com.tencent.mm.plugin.appbrand.utils.d3;
import com.tencent.mm.plugin.appbrand.utils.e3;
import com.tencent.mm.plugin.appbrand.utils.i3;
import com.tencent.mm.plugin.appbrand.utils.w2;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.pointers.PLong;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.chromium.base.BaseSwitches;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class f implements com.tencent.luggage.sdk.jsapi.component.o {

    /* renamed from: d */
    public final x f28918d;

    /* renamed from: e */
    public final com.tencent.mm.plugin.appbrand.jsruntime.j0 f28919e;

    /* renamed from: f */
    public final d1 f28920f;

    /* renamed from: g */
    public final SparseIntArray f28921g = new SparseIntArray();

    public f(x env, com.tencent.mm.plugin.appbrand.jsruntime.j0 contextManager) {
        this.f28918d = env;
        this.f28919e = contextManager;
        oh5.g gVar = g1.f28936a;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(contextManager, "contextManager");
        this.f28920f = ((Boolean) ((oh5.n) g1.f28936a).getValue()).booleanValue() ? new j1(env, contextManager) : new e1(contextManager);
    }

    public void A(String str) {
    }

    public com.tencent.mm.plugin.appbrand.jsruntime.r a() {
        com.tencent.mm.plugin.appbrand.jsruntime.r rVarF0 = ((com.tencent.mm.plugin.appbrand.jsruntime.b) this.f28919e).F0();
        i(rVarF0);
        l(rVarF0, null);
        return rVarF0;
    }

    @JavascriptInterface
    public final int alloc() {
        int iAllocEmpty = allocEmpty();
        if (iAllocEmpty <= 0) {
            return iAllocEmpty;
        }
        com.tencent.mm.plugin.appbrand.jsruntime.r rVarJ0 = ((com.tencent.mm.plugin.appbrand.jsruntime.b) this.f28919e).J0(iAllocEmpty);
        x xVar = this.f28918d;
        ICommLibReader iCommLibReaderZ = xVar.z();
        if (iCommLibReaderZ == null) {
            m2.e("MicroMsg.AppBrandJSContextInterface[multicontext]", "alloc get NULL LibReader, id[%d], appId[%s]", Integer.valueOf(iAllocEmpty), xVar.getAppId());
            return 0;
        }
        x(iAllocEmpty, g());
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        try {
            try {
                try {
                    Pair pairJ = j(rVarJ0, g(), iCommLibReaderZ);
                    linkedList.add((Boolean) pairJ.first);
                    linkedList2.add((fk.k1) pairJ.second);
                    w(iAllocEmpty, g(), linkedList, linkedList2);
                    return rVarJ0.o();
                } catch (f6 unused) {
                    A(g());
                    w(iAllocEmpty, g(), linkedList, linkedList2);
                    return 0;
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.AppBrandJSContextInterface[multicontext]", e16, "alloc::injectSdkScript::" + g(), new Object[0]);
                throw new RuntimeException(e16);
            }
        } catch (Throwable th6) {
            w(iAllocEmpty, g(), linkedList, linkedList2);
            throw th6;
        }
    }

    @JavascriptInterface
    public final int allocEmpty() throws Throwable {
        boolean z16 = false;
        try {
            p();
            com.tencent.mm.plugin.appbrand.jsruntime.r rVarA = a();
            x xVar = this.f28918d;
            if (rVarA == null) {
                m2.e("MicroMsg.AppBrandJSContextInterface[multicontext]", "alloc with appID(%s), allocJsContext failed", xVar.getAppId());
                o(false);
                return -2;
            }
            m2.j("MicroMsg.AppBrandJSContextInterface[multicontext]", "hy: created context id is %d", Integer.valueOf(rVarA.o()));
            rVarA.setJsExceptionHandler(new g(this, rVarA));
            this.f28920f.a(rVarA);
            ((com.tencent.mm.plugin.appbrand.jsruntime.n) rVarA).evaluateJavascript(String.format(Locale.US, "var __wxConfig = %s;", xVar.j0().toString()), null);
            try {
                int iO = rVarA.o();
                o(true);
                return iO;
            } catch (Throwable th6) {
                th = th6;
                z16 = true;
                o(z16);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    @JavascriptInterface
    public int allocFromSnapshot(final String str, int i16) throws Throwable {
        boolean z16 = false;
        try {
            r(str, i16);
            m2.j("MicroMsg.AppBrandJSContextInterface[multicontext]", "allocFromSnapshot, contextName: %s, snapshotContextIndex: %d", str, Integer.valueOf(i16));
            final com.tencent.mm.plugin.appbrand.jsruntime.r rVarB = b(str, i16);
            x xVar = this.f28918d;
            if (rVarB == null) {
                m2.e("MicroMsg.AppBrandJSContextInterface[multicontext]", "alloc with appID(%s), allocJsContext failed", xVar.getAppId());
                q(str, i16, false);
                return -2;
            }
            m2.j("MicroMsg.AppBrandJSContextInterface[multicontext]", "hy: created context id is %d", Integer.valueOf(rVarB.o()));
            rVarB.setJsExceptionHandler(new com.tencent.mm.plugin.appbrand.jsruntime.s() { // from class: com.tencent.luggage.sdk.jsapi.component.service.f$$a
                @Override // com.tencent.mm.plugin.appbrand.jsruntime.s
                public final void a(String str2, String str3) {
                    f fVar = this.f28922a;
                    fVar.getClass();
                    m2.e("MicroMsg.AppBrandJSContextInterface[multicontext]", "hy: on exception! message: %s, stacktrace %s", str2, str3);
                    ue.a(rVarB, "onError", String.format("{'message':'%s', 'stack': '%s'}", w2.a(str2), w2.a(str3)), 0);
                    List list = (List) ((HashMap) fc1.b.f227708a.f227709a).get(KSProcessWeAppLaunch.NAME);
                    if (list != null && list.size() > 0) {
                        s.e.a(list.get(0));
                        throw null;
                    }
                    fVar.v(str, str2, str3);
                }
            });
            this.f28920f.a(rVarB);
            t(str, i16);
            ((com.tencent.mm.plugin.appbrand.jsruntime.n) rVarB).evaluateJavascript(String.format(Locale.US, ";globalThis.__wxConfig=%s;WeixinSnapshot.snapshotContextReady();", xVar.j0()), null);
            s(str, i16);
            try {
                int iO = rVarB.o();
                q(str, i16, true);
                return iO;
            } catch (Throwable th6) {
                th = th6;
                z16 = true;
                q(str, i16, z16);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public com.tencent.mm.plugin.appbrand.jsruntime.r b(String str, int i16) {
        Object objM = m(i16);
        com.tencent.mm.plugin.appbrand.jsruntime.p pVar = ((com.tencent.mm.plugin.appbrand.jsruntime.b) this.f28919e).f79055h;
        int iIncrementAndGet = pVar.f79110b.incrementAndGet();
        fk.a aVar = (fk.a) ((com.tencent.mm.plugin.appbrand.jsruntime.d) pVar.f79109a).f79068a.f79053f;
        fk.q0 q0Var = new fk.q0(aVar, aVar.b(), new fk.g(aVar, iIncrementAndGet, i16));
        com.tencent.mm.plugin.appbrand.jsruntime.q qVar = new com.tencent.mm.plugin.appbrand.jsruntime.q(q0Var, iIncrementAndGet);
        if (q0Var.e() == null) {
            qVar = null;
        } else {
            synchronized (pVar.f79111c) {
                pVar.f79111c.put(iIncrementAndGet, qVar);
            }
            m2.j("MicroMsg.AppBrandJ2V8ContextMgr", "allocJsContextFromSnapshot id:%d, index: %d", Integer.valueOf(iIncrementAndGet), Integer.valueOf(i16));
        }
        if (qVar == null) {
            return null;
        }
        i(qVar);
        n(i16, objM);
        l(qVar, str);
        return qVar;
    }

    public void c(String str, boolean z16, com.tencent.luggage.sdk.jsapi.component.n[] nVarArr, boolean[] zArr, Object[] objArr, long j16, long j17) {
    }

    @JavascriptInterface
    public final int create(String str) throws Exception {
        x xVar = this.f28918d;
        m2.j("MicroMsg.AppBrandJSContextInterface[multicontext]", "create with appID(%s) appScriptPath(%s)", xVar.getAppId(), str);
        if (x8.K0(str)) {
            m2.e("MicroMsg.AppBrandJSContextInterface[multicontext]", "create with appID(%s), nil appScriptPath", xVar.getAppId());
            return -1;
        }
        int iAlloc = alloc();
        if (iAlloc <= 0) {
            return iAlloc;
        }
        com.tencent.mm.plugin.appbrand.jsruntime.r rVarJ0 = ((com.tencent.mm.plugin.appbrand.jsruntime.b) this.f28919e).J0(iAlloc);
        jc1.l.e(xVar.getAppId(), "public:inject", "\u4ee3\u7801\u6ce8\u5165-" + str);
        int iEvaluateScriptFile = evaluateScriptFile(iAlloc, str);
        jc1.l.g(xVar.getAppId());
        if (iEvaluateScriptFile != 1) {
            m2.e("MicroMsg.AppBrandJSContextInterface[multicontext]", "create with appID(%s), appScriptPath(%s), eval ret = %d", xVar.getAppId(), str, Integer.valueOf(iEvaluateScriptFile));
            return -1;
        }
        m2.j("MicroMsg.AppBrandJSContextInterface[multicontext]", "create with appID(%s) appScriptPath(%s), success with contextId(%d)", xVar.getAppId(), str, Integer.valueOf(rVarJ0.o()));
        return rVarJ0.o();
    }

    public void d(x xVar, com.tencent.mm.plugin.appbrand.jsruntime.r rVar) {
        m2.j("MicroMsg.AppBrandJSContextInterface[multicontext]", "beforeEvaluateScriptFile appId:%s, contextId:%d", xVar.getAppId(), Integer.valueOf(rVar.o()));
    }

    @JavascriptInterface
    public final void destroy(int i16) {
        com.tencent.mm.plugin.appbrand.jsruntime.n nVar;
        com.tencent.mm.plugin.appbrand.jsruntime.p pVar = ((com.tencent.mm.plugin.appbrand.jsruntime.b) this.f28919e).f79055h;
        pVar.getClass();
        m2.j("MicroMsg.AppBrandJ2V8ContextMgr", "destroyJsContext id:%d", Integer.valueOf(i16));
        synchronized (pVar.f79111c) {
            nVar = (com.tencent.mm.plugin.appbrand.jsruntime.n) pVar.f79111c.get(i16);
            pVar.f79111c.delete(i16);
        }
        if (nVar != null) {
            nVar.destroy();
        }
    }

    public int e() {
        return 1;
    }

    @JavascriptInterface
    public final int evaluateScriptFile(int i16, String str) throws Exception {
        x xVar = this.f28918d;
        m2.j("MicroMsg.AppBrandJSContextInterface[multicontext]", "evaluateScriptFile with appID(%s) contextId(%d) appScriptPath(%s)", xVar.getAppId(), Integer.valueOf(i16), str);
        nh5.a.g(null, i16 > 1);
        com.tencent.mm.plugin.appbrand.jsruntime.r rVarJ0 = ((com.tencent.mm.plugin.appbrand.jsruntime.b) this.f28919e).J0(i16);
        if (rVarJ0 == null) {
            m2.e("MicroMsg.AppBrandJSContextInterface[multicontext]", "evaluateScriptFile with appID(%s) contextId(%d), appScriptPath(%s), get null context", xVar.getAppId(), Integer.valueOf(i16), str);
            return -1;
        }
        if (rVarJ0.l()) {
            m2.e("MicroMsg.AppBrandJSContextInterface[multicontext]", "evaluateScriptFile with appID(%s) scriptPath(%s), but want to inject main-context", xVar.getAppId(), str);
            return -1;
        }
        SparseIntArray sparseIntArray = this.f28921g;
        if (sparseIntArray.get(i16, 0) <= 0) {
            d(xVar, rVarJ0);
            sparseIntArray.put(i16, 1);
        }
        if (xVar.getF139120e().r0(com.tencent.mm.plugin.appbrand.jsruntime.l0.class) != null) {
            try {
                return k(rVarJ0, str) > 0 ? 1 : 0;
            } catch (Exception e16) {
                m2.n("MicroMsg.AppBrandJSContextInterface[multicontext]", e16, "evaluateScriptFile::injectWxaScript::" + str, new Object[0]);
                throw e16;
            }
        }
        m2.j("MicroMsg.AppBrandJSContextInterface[multicontext]", "evaluateScriptFile without v8, appID(%s) contextId(%s) scriptPath(%s)", xVar.getAppId(), Integer.valueOf(i16), str);
        try {
            try {
                h(rVarJ0, str, f(xVar, str));
                return 1;
            } catch (Exception e17) {
                m2.n("MicroMsg.AppBrandJSContextInterface[multicontext]", e17, "evaluateScriptFile::injectAppScript::" + str, new Object[0]);
                throw e17;
            }
        } catch (f6 e18) {
            m2.e("MicroMsg.AppBrandJSContextInterface[multicontext]", "evaluateScriptFile without v8, with appID(%s) contextId(%d), appScriptPath(%s), %s", xVar.getAppId(), Integer.valueOf(i16), str, e18.getMessage());
            return 0;
        } catch (Exception e19) {
            m2.n("MicroMsg.AppBrandJSContextInterface[multicontext]", e19, "getSubContextAppScript", new Object[0]);
            throw e19;
        }
    }

    public String f(x xVar, String str) throws f6 {
        String strP = u9.p(xVar.I0(), str);
        if (TextUtils.isEmpty(strP)) {
            throw new f6(str);
        }
        return strP;
    }

    public abstract String g();

    public final void h(com.tencent.mm.plugin.appbrand.jsruntime.r rVar, String str, String str2) {
        String str3 = str2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        PBool pBool = new PBool();
        zc1.e0 e0Var = new zc1.e0();
        jc1.l.e(this.f28918d.hashCode() + "", "public:inject", "\u4ee3\u7801\u6ce8\u5165-" + str);
        ge.n nVarI0 = this.f28918d.I0();
        String str4 = str.replace('/', '_') + "_" + this.f28918d.getAppId();
        String str5 = this.f28918d.I0().i0().f258277r.f71012md5;
        i3 i3Var = i3.USR;
        j jVar = new j(this, e0Var, pBool);
        if (nVarI0 == null || nVarI0.g0() == null) {
            m2.j("MicroMsg.JsValidationInjectorWC", "hy: runtime or service is null!", null);
        } else {
            String strA = ff.a(nVarI0, str, e3.g(nVarI0.g0(), i3Var));
            if (!x8.K0(strA)) {
                d3.b(rVar, null, strA, null);
            }
            e3.h(nVarI0.g0(), rVar, str, str4, str5, 0, str2, i3Var, jVar);
        }
        m2.j("MicroMsg.AppBrandJSContextInterface[multicontext]", "injectAppScript with appID(%s), contextId(%d), appScriptPath(%s), succeed(%b)", this.f28918d.getAppId(), Integer.valueOf(rVar.o()), str, Boolean.valueOf(pBool.value));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        jc1.l.g(this.f28918d.hashCode() + "");
        com.tencent.luggage.sdk.jsapi.component.n nVar = new com.tencent.luggage.sdk.jsapi.component.n();
        nVar.f28882i = str;
        nVar.f28883j = str3;
        boolean z16 = x8.f182599a;
        if (str3 == null) {
            str3 = "";
        }
        nVar.f28884k = str3.length();
        z(nVar, pBool.value, jCurrentTimeMillis, jCurrentTimeMillis2, e0Var.f443487a);
    }

    public void i(com.tencent.mm.plugin.appbrand.jsruntime.r rVar) {
        if (fk.q0.f230070k != null) {
            return;
        }
        com.tencent.mm.plugin.appbrand.jsruntime.w wVar = (com.tencent.mm.plugin.appbrand.jsruntime.w) rVar.r0(com.tencent.mm.plugin.appbrand.jsruntime.w.class);
        if (wVar == null || ((com.tencent.mm.plugin.appbrand.jsruntime.n) wVar).x0().f230079i) {
            com.tencent.mm.plugin.appbrand.jsruntime.l0 l0Var = (com.tencent.mm.plugin.appbrand.jsruntime.l0) rVar.r0(com.tencent.mm.plugin.appbrand.jsruntime.l0.class);
            x xVar = this.f28918d;
            e eVarN = xVar instanceof x ? xVar.L.N() : null;
            if (l0Var == null || eVarN == null) {
                return;
            }
            eVarN.f28912a.notifyBindConsoleTo(l0Var.Q(), l0Var.L(), l0Var.B());
        }
    }

    public final Pair j(final com.tencent.mm.plugin.appbrand.jsruntime.r rVar, final String str, final ICommLibReader iCommLibReader) {
        PLong pLong;
        zc1.e0 e0Var;
        PBool pBool;
        String str2;
        String str3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        jc1.l.e(this.f28918d.hashCode() + "", "public:inject", "\u4ee3\u7801\u6ce8\u5165-" + str);
        final PBool pBool2 = new PBool();
        final zc1.e0 e0Var2 = new zc1.e0();
        final PLong pLong2 = new PLong();
        Callable callable = new Callable() { // from class: com.tencent.luggage.sdk.jsapi.component.service.f$$b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str4 = str;
                com.tencent.mm.plugin.appbrand.jsruntime.r rVar2 = rVar;
                f fVar = this.f28925d;
                fVar.getClass();
                String strD = zc1.h.d(iCommLibReader.a(str4));
                if (TextUtils.isEmpty(strD)) {
                    throw new f6(str4);
                }
                pLong2.value = strD.length();
                e3.h(fVar.f28918d, rVar2, str4, str4, BaseSwitches.V + fVar.f28918d.z().getF85410d().pkgVersion(), fVar.e(), strD, i3.LIB, new l(fVar, e0Var2, pBool2));
                return null;
            }
        };
        AssetFileDescriptor assetFileDescriptorK0 = y() ? iCommLibReader.K0(str) : null;
        if (assetFileDescriptorK0 == null) {
            callable.call();
            pLong = pLong2;
            e0Var = e0Var2;
            pBool = pBool2;
            str2 = "";
            str3 = str;
        } else {
            PString pString = new PString();
            pLong2.value = assetFileDescriptorK0.getLength();
            m2.j("MicroMsg.AppBrandJSContextInterface[multicontext]", "injectSdkScript-injectWithFd, contextId:%d, path:%s", Integer.valueOf(rVar.o()), str);
            pLong = pLong2;
            e0Var = e0Var2;
            pBool = pBool2;
            str2 = "";
            str3 = str;
            e3.j(this.f28918d, rVar, str, str, BaseSwitches.V + this.f28918d.z().getF85410d().pkgVersion(), e(), assetFileDescriptorK0, i3.LIB, new m(this, e0Var2, pBool2, rVar, str, pString));
            if (!pBool.value && "Abort for empty source".equals(pString.value)) {
                callable.call();
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        jc1.l.g(this.f28918d.hashCode() + str2);
        com.tencent.luggage.sdk.jsapi.component.n nVar = new com.tencent.luggage.sdk.jsapi.component.n();
        nVar.f28882i = str3;
        nVar.f28883j = null;
        nVar.f28884k = pLong.value;
        z(nVar, pBool.value, jCurrentTimeMillis, jCurrentTimeMillis2, e0Var.f443487a);
        return new Pair(Boolean.valueOf(pBool.value), (fk.k1) e0Var.f443487a);
    }

    public int k(com.tencent.mm.plugin.appbrand.jsruntime.r rVar, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        jc1.l.e(this.f28918d.hashCode() + "", "public:inject", "\u4ee3\u7801\u6ce8\u5165-" + str);
        PBool pBool = new PBool();
        PInt pInt = new PInt();
        a4 a4VarO = u9.o(this.f28918d.I0(), false);
        if (a4VarO == null) {
            m2.e("MicroMsg.AppBrandJSContextInterface[multicontext]", "injectWxaScript pkgListReader is null, err, appId(%s) scriptPath(%s)", this.f28918d.getAppId(), str);
            return 0;
        }
        x3 x3VarOpenReadPartialInfo = a4VarO.openReadPartialInfo(str);
        if (x3VarOpenReadPartialInfo == null) {
            m2.e("MicroMsg.AppBrandJSContextInterface[multicontext]", "injectWxaScript, scriptFileInfo is null, appId(%s) scriptPath(%s)", this.f28918d.getAppId(), str);
            return 0;
        }
        zc1.e0 e0Var = new zc1.e0();
        e3.b(this.f28918d, rVar, str, new String[]{str}, new k(this, pBool, e0Var, pInt));
        m2.j("MicroMsg.AppBrandJSContextInterface[multicontext]", "injectWxaScript with appID(%s), contextId(%d), appScriptPath(%s), succeed(%b), entry(%s)", this.f28918d.getAppId(), Integer.valueOf(rVar.o()), str, Boolean.valueOf(pBool.value), String.format(Locale.ENGLISH, "FileEntry{providerId:%s, appVersion:%d, appVersionStr:%s, fileName:%s, fileOffset:%d, fileLength:%d}", x3VarOpenReadPartialInfo.f71636a, Integer.valueOf(x3VarOpenReadPartialInfo.f71637b), x3VarOpenReadPartialInfo.f71638c, x3VarOpenReadPartialInfo.f71641f, Integer.valueOf(x3VarOpenReadPartialInfo.f71642g), Integer.valueOf(x3VarOpenReadPartialInfo.f71643h)));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        jc1.l.g(this.f28918d.hashCode() + "");
        com.tencent.luggage.sdk.jsapi.component.n nVar = new com.tencent.luggage.sdk.jsapi.component.n();
        nVar.f28882i = str;
        nVar.f28883j = null;
        nVar.f28884k = pInt.value;
        nVar.f71636a = x3VarOpenReadPartialInfo.f71636a;
        nVar.f71637b = x3VarOpenReadPartialInfo.f71637b;
        z(nVar, pBool.value, jCurrentTimeMillis, jCurrentTimeMillis2, e0Var.f443487a);
        return pInt.value;
    }

    public final void l(com.tencent.mm.plugin.appbrand.jsruntime.r rVar, String str) {
        if (rVar == null) {
            return;
        }
        z zVar = this.f28918d.L;
        if (zVar.W()) {
            com.tencent.mm.plugin.appbrand.jsruntime.l0 l0Var = (com.tencent.mm.plugin.appbrand.jsruntime.l0) rVar.r0(com.tencent.mm.plugin.appbrand.jsruntime.l0.class);
            if (l0Var == null) {
                m2.e("MicroMsg.AppBrandJSContextInterface[multicontext]", "notifySubContextCreated, contextV8 is null", null);
                return;
            }
            e eVarN = zVar.N();
            if (eVarN == null) {
                return;
            }
            AppBrandCommonBindingJni appBrandCommonBindingJni = eVarN.f28912a;
            if (TextUtils.isEmpty(str)) {
                str = "SubContext-" + rVar.o();
            }
            String str2 = str;
            m2.j("MicroMsg.AppBrandJSContextInterface[multicontext]", "notifySubContextCreated, contextName: %s", str2);
            appBrandCommonBindingJni.notifyContextCreated(l0Var.Q(), l0Var.L(), str2);
        }
    }

    @JavascriptInterface
    public void loadJsFilesWithOptions(int i16, String str, String str2) {
        JSONArray jSONArray;
        String str3;
        x xVar;
        char c16;
        char c17;
        Object[] objArr;
        x xVar2 = this.f28918d;
        m2.j("MicroMsg.AppBrandJSContextInterface[multicontext]", "loadJsFiles appId[%s] contextId[%d] paths[%s] options[%s]", xVar2.getAppId(), Integer.valueOf(i16), str, str2);
        nh5.a.g(null, i16 > 1);
        com.tencent.mm.plugin.appbrand.jsruntime.r rVarJ0 = ((com.tencent.mm.plugin.appbrand.jsruntime.b) this.f28919e).J0(i16);
        if (rVarJ0 == null) {
            m2.e("MicroMsg.AppBrandJSContextInterface[multicontext]", "loadJsFiles appId[%s] contextId[%d] get NULL context", xVar2.getAppId(), Integer.valueOf(i16));
            return;
        }
        SparseIntArray sparseIntArray = this.f28921g;
        if (sparseIntArray.get(i16, 0) <= 0) {
            d(xVar2, rVarJ0);
            sparseIntArray.put(i16, 1);
        }
        try {
            JSONArray jSONArray2 = new JSONArray(str);
            if (jSONArray2.length() <= 0) {
                m2.e("MicroMsg.AppBrandJSContextInterface[multicontext]", "loadJsFiles get EMPTY paths appId[%s] context[%d] e=%s", xVar2.getAppId(), Integer.valueOf(i16));
                return;
            }
            try {
            } catch (JSONException e16) {
                m2.e("MicroMsg.AppBrandJSContextInterface[multicontext]", "loadJsFiles parse options appId[%s] contextId[%d] options[%s] e=%s", xVar2.getAppId(), Integer.valueOf(i16), str2, e16);
            }
            JSONObject jSONObject = !TextUtils.isEmpty(str2) ? new JSONObject(str2) : null;
            String strOptString = jSONObject != null ? jSONObject.optString("key") : null;
            if (TextUtils.isEmpty(strOptString)) {
                if (jSONArray2.length() == 1) {
                    strOptString = jSONArray2.optString(0);
                } else {
                    char[] cArr = z2.f182641a;
                    strOptString = z2.b(str.getBytes());
                }
            }
            String str4 = strOptString;
            boolean z16 = jSONObject != null && jSONObject.optBoolean("initialScript", false);
            long jOptLong = z16 ? jSONObject.optLong("initialScriptStartTime", -1L) : -1L;
            if (rVarJ0.r0(com.tencent.mm.plugin.appbrand.jsruntime.l0.class) == null) {
                boolean z17 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    com.tencent.mm.plugin.appbrand.jsapi.file.r0.f76338g.a(xVar2.I0(), jSONArray2, rVarJ0, xVar2.d0(), str4, new i(this, i16, str, str2, z16, jOptLong, jc1.l.f(xVar2.hashCode() + "", "public:inject", "\u4ee3\u7801\u6ce8\u5165-" + str)));
                    return;
                } catch (Throwable th6) {
                    try {
                        m2.e("MicroMsg.AppBrandJSContextInterface[multicontext]", "loadJsFileWithOptions appId[%s] contextId[%d] paths[%s] options[%s], get exception %s", xVar2.getAppId(), Integer.valueOf(i16), str, str2, th6);
                        return;
                    } finally {
                        m2.j("MicroMsg.AppBrandJSContextInterface[multicontext]", "loadJsFiles, appId[%s] contextId[%d], paths.size[%d], cost[%d]", xVar2.getAppId(), Integer.valueOf(i16), Integer.valueOf(jSONArray2.length()), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                    }
                }
            }
            LinkedList linkedList = new LinkedList();
            for (int i17 = 0; i17 < jSONArray2.length(); i17++) {
                String strOptString2 = jSONArray2.optString(i17);
                if (!TextUtils.isEmpty(strOptString2)) {
                    linkedList.add(strOptString2);
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iF = jc1.l.f(xVar2.hashCode() + "", "public:inject", "\u4ee3\u7801\u6ce8\u5165-" + str);
            try {
                objArr = new Object[3];
                try {
                    objArr[0] = xVar2.getAppId();
                } catch (Throwable th7) {
                    th = th7;
                    jSONArray = jSONArray2;
                    str3 = "MicroMsg.AppBrandJSContextInterface[multicontext]";
                    c17 = 0;
                    xVar = xVar2;
                    c16 = 1;
                }
            } catch (Throwable th8) {
                th = th8;
                jSONArray = jSONArray2;
                str3 = "MicroMsg.AppBrandJSContextInterface[multicontext]";
                xVar = xVar2;
                c16 = 1;
            }
            try {
                objArr[1] = Integer.valueOf(i16);
                objArr[2] = Integer.valueOf(linkedList.size());
                m2.j("MicroMsg.AppBrandJSContextInterface[multicontext]", "start invoke batchInjectUsrJsFiles for appId[%s] contextId[%d] paths.size[%d]", objArr);
                try {
                    jSONArray = jSONArray2;
                    c16 = 1;
                    c17 = 0;
                    str3 = "MicroMsg.AppBrandJSContextInterface[multicontext]";
                    xVar = xVar2;
                } catch (Throwable th9) {
                    th = th9;
                    jSONArray = jSONArray2;
                    str3 = "MicroMsg.AppBrandJSContextInterface[multicontext]";
                    c16 = 1;
                    c17 = 0;
                    xVar = xVar2;
                }
                try {
                    e3.b(xVar, rVarJ0, str4, (String[]) linkedList.toArray(new String[0]), new h(this, str4, z16, jOptLong, jCurrentTimeMillis, iF));
                } catch (Throwable th10) {
                    th = th10;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[c17] = xVar.getAppId();
                        objArr2[c16] = Integer.valueOf(i16);
                        objArr2[2] = Integer.valueOf(jSONArray.length());
                        objArr2[3] = th;
                        m2.j(str3, "loadJsFiles, by batch eval appId[%s] contextId[%d], paths.size[%d], exception[%s]", objArr2);
                        throw th;
                    } finally {
                        m2.j(str3, "loadJsFiles, by batch eval appId[%s] contextId[%d], paths.size[%d], cost[%d]", xVar.getAppId(), Integer.valueOf(i16), Integer.valueOf(jSONArray.length()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    }
                }
            } catch (Throwable th11) {
                th = th11;
                jSONArray = jSONArray2;
                str3 = "MicroMsg.AppBrandJSContextInterface[multicontext]";
                c16 = 1;
                xVar = xVar2;
                c17 = 0;
                Object[] objArr22 = new Object[4];
                objArr22[c17] = xVar.getAppId();
                objArr22[c16] = Integer.valueOf(i16);
                objArr22[2] = Integer.valueOf(jSONArray.length());
                objArr22[3] = th;
                m2.j(str3, "loadJsFiles, by batch eval appId[%s] contextId[%d], paths.size[%d], exception[%s]", objArr22);
                throw th;
            }
        } catch (JSONException e17) {
            m2.e("MicroMsg.AppBrandJSContextInterface[multicontext]", "loadJsFiles parse json appId[%s] context[%d] e=%s", xVar2.getAppId(), Integer.valueOf(i16), e17);
        }
    }

    @JavascriptInterface
    public void loadLibFiles(int i16, String str) throws Throwable {
        List list;
        List list2;
        ArrayList arrayList;
        x xVar = this.f28918d;
        boolean z16 = false;
        try {
            x(i16, str);
            jc1.l.e(xVar.hashCode() + "", "public:inject", "\u4ee3\u7801\u6ce8\u5165-" + str);
            int i17 = 3;
            m2.j("MicroMsg.AppBrandJSContextInterface[multicontext]", "loadLibFiles appId:%s, contextId:%d, paths:%s", xVar.getAppId(), Integer.valueOf(i16), str);
            nh5.a.g(null, i16 >= 1);
            com.tencent.mm.plugin.appbrand.jsruntime.r rVarJ0 = ((com.tencent.mm.plugin.appbrand.jsruntime.b) this.f28919e).J0(i16);
            if (rVarJ0 == null) {
                m2.e("MicroMsg.AppBrandJSContextInterface[multicontext]", "loadLibFiles get NULL context by id[%d], appId[%s]", Integer.valueOf(i16), xVar.getAppId());
                jc1.l.g(xVar.hashCode() + "");
                w(i16, str, null, null);
                return;
            }
            try {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    ICommLibReader iCommLibReaderZ = xVar.z();
                    if (iCommLibReaderZ == null) {
                        m2.e("MicroMsg.AppBrandJSContextInterface[multicontext]", "loadLibFiles get NULL LibReader, id[%d], appId[%s]", Integer.valueOf(i16), xVar.getAppId());
                        jc1.l.g(xVar.hashCode() + "");
                        w(i16, str, null, null);
                        return;
                    }
                    int length = jSONArray.length();
                    arrayList = new ArrayList(length);
                    try {
                        ArrayList arrayList2 = new ArrayList(length);
                        int i18 = 0;
                        while (i18 < length) {
                            try {
                                arrayList.add(z16);
                                arrayList2.add(z16);
                                String strOptString = jSONArray.optString(i18);
                                if (TextUtils.isEmpty(strOptString)) {
                                    Object[] objArr = new Object[i17];
                                    objArr[0] = Integer.valueOf(i18);
                                    objArr[1] = Integer.valueOf(i16);
                                    objArr[2] = xVar.getAppId();
                                    m2.e("MicroMsg.AppBrandJSContextInterface[multicontext]", "loadLibFiles get EMPTY name by index[%d] id[%d] appId[%s]", objArr);
                                } else {
                                    try {
                                        try {
                                            Objects.requireNonNull(strOptString);
                                            Pair pairJ = j(rVarJ0, strOptString, iCommLibReaderZ);
                                            arrayList.set(i18, (Boolean) pairJ.first);
                                            arrayList2.set(i18, (fk.k1) pairJ.second);
                                        } catch (Exception e16) {
                                            m2.n("MicroMsg.AppBrandJSContextInterface[multicontext]", e16, "loadLibFiles::injectSdkScript::" + strOptString, new Object[0]);
                                            throw new RuntimeException(e16);
                                        }
                                    } catch (f6 unused) {
                                        m2.e("MicroMsg.AppBrandJSContextInterface[multicontext]", "loadLibFiles get EMPTY script by name[%s] index[%d] id[%d] appId[%s]", strOptString, Integer.valueOf(i18), Integer.valueOf(i16), xVar.getAppId());
                                    }
                                }
                                i18++;
                                z16 = false;
                                i17 = 3;
                            } catch (Throwable th6) {
                                th = th6;
                                list = arrayList2;
                                list2 = arrayList;
                                jc1.l.g(xVar.hashCode() + "");
                                w(i16, str, list2, list);
                                throw th;
                            }
                        }
                        jc1.l.g(xVar.hashCode() + "");
                        w(i16, str, arrayList, arrayList2);
                    } catch (Throwable th7) {
                        th = th7;
                        list2 = arrayList;
                        list = null;
                        jc1.l.g(xVar.hashCode() + "");
                        w(i16, str, list2, list);
                        throw th;
                    }
                } catch (JSONException e17) {
                    try {
                        m2.e("MicroMsg.AppBrandJSContextInterface[multicontext]", "loadLibFiles parse paths failed, id[%d] appId[%s] e=%s", Integer.valueOf(i16), xVar.getAppId(), e17);
                        jc1.l.g(xVar.hashCode() + "");
                        w(i16, str, null, null);
                    } catch (Throwable th8) {
                        th = th8;
                        list = null;
                        list2 = list;
                        jc1.l.g(xVar.hashCode() + "");
                        w(i16, str, list2, list);
                        throw th;
                    }
                }
            } catch (Throwable th9) {
                th = th9;
                arrayList = null;
            }
        } catch (Throwable th10) {
            th = th10;
            list = null;
        }
    }

    public Object m(int i16) {
        return null;
    }

    public void n(int i16, Object obj) {
    }

    public void o(boolean z16) {
    }

    public void p() {
    }

    public void q(String str, int i16, boolean z16) {
    }

    public void r(String str, int i16) {
    }

    public void s(String str, int i16) {
    }

    public void t(String str, int i16) {
    }

    public void u() {
        this.f28920f.b();
    }

    public void v(String str, String str2, String str3) {
    }

    public void w(int i16, String str, List list, List list2) {
    }

    public void x(int i16, String str) {
    }

    public boolean y() {
        return true;
    }

    public void z(com.tencent.luggage.sdk.jsapi.component.n nVar, boolean z16, long j16, long j17, Object obj) {
    }
}
