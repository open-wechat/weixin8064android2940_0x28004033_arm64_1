package com.tencent.mm.plugin.appbrand.game.preload;

import android.text.TextUtils;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.u9;
import com.tencent.mm.plugin.appbrand.appstorage.f2;
import com.tencent.mm.plugin.appbrand.appstorage.i1;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.launching.ga;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import da1.h0;
import da1.n;
import da1.p;
import da1.q;
import h21.r;
import ia1.x0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public k6 f73769a;

    /* renamed from: b, reason: collision with root package name */
    public x0 f73770b;

    /* renamed from: c, reason: collision with root package name */
    public ia1.a f73771c;

    /* renamed from: d, reason: collision with root package name */
    public t1 f73772d;

    /* renamed from: e, reason: collision with root package name */
    public f f73773e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f73774f;

    /* renamed from: g, reason: collision with root package name */
    public final CopyOnWriteArrayList f73775g = new CopyOnWriteArrayList();

    /* renamed from: h, reason: collision with root package name */
    public boolean f73776h;

    /* renamed from: i, reason: collision with root package name */
    public AtomicInteger f73777i;

    /* renamed from: j, reason: collision with root package name */
    public AtomicInteger f73778j;

    /* renamed from: k, reason: collision with root package name */
    public AtomicInteger f73779k;

    /* renamed from: l, reason: collision with root package name */
    public AtomicInteger f73780l;

    static {
        int i16 = ga.f79755a;
        m2.j("MicroMsg.AppBrand.ModularizingPkgRetrieverContract", "<clinit>", null);
    }

    public i(k6 k6Var) {
        this.f73774f = false;
        this.f73776h = false;
        this.f73769a = k6Var;
        f fVar = new f(k6Var);
        this.f73773e = fVar;
        this.f73774f = true;
        this.f73776h = true;
        this.f73770b = new x0(fVar, true);
        this.f73777i = new AtomicInteger(0);
        this.f73778j = new AtomicInteger(0);
        this.f73779k = new AtomicInteger(0);
        this.f73780l = new AtomicInteger(0);
    }

    public static i e(l lVar) {
        if (!(lVar instanceof y)) {
            return null;
        }
        AppBrandRuntime runtime = ((y) lVar).getRuntime();
        if (runtime instanceof k6) {
            return ((k6) runtime).i2();
        }
        return null;
    }

    public final void a() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f73775g;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() != 0) {
            return;
        }
        k6 k6Var = this.f73769a;
        if (k6Var == null || k6Var.P() == null) {
            m2.e("MicroMsg.WAGamePreloadManager", "hy: unexpected null app config", null);
            return;
        }
        r rVarP = this.f73769a.P();
        String str = this.f73769a.f70470m;
        ArrayList arrayList = rVarP.f258360v;
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(arrayList == null ? 0 : arrayList.size());
        m2.j("MicroMsg.WAGamePreloadManager", "predownload subPackage size:%d", objArr);
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String pathOrModule = (String) it.next();
                m2.j("MicroMsg.WAGamePreloadManager", "predownload subPackage name:%s", pathOrModule);
                k6 k6Var2 = this.f73769a;
                if (k6Var2 == null || k6Var2.i0() == null) {
                    Object[] objArr2 = new Object[1];
                    objArr2[0] = k6Var2 == null ? "" : k6Var2.f70470m;
                    m2.e("MicroMsg.WAGamePreloadManager", "runtime(%s) or sysConfig null", objArr2);
                } else if (k6Var2.R || k6Var2.q0()) {
                    m2.e("MicroMsg.WAGamePreloadManager", "runtime(%s) finishing", k6Var2.f70470m);
                } else {
                    u9.o(k6Var2, false).j();
                    LinkedList linkedList = k6Var2.i0().f258277r.f71039g;
                    o.g(linkedList, "<this>");
                    o.g(pathOrModule, "pathOrModule");
                    ModulePkgInfo modulePkgInfo = (ModulePkgInfo) h0.b(linkedList, pathOrModule, null, false, 6, null);
                    if (modulePkgInfo == null || TextUtils.isEmpty(modulePkgInfo.f71012md5)) {
                        m2.e("MicroMsg.WAGamePreloadManager", "downloadSubPackage with appId:%s, moduleName:%s, get invalid module obj", k6Var2.f70470m, pathOrModule);
                    } else if (p.f209401a == null) {
                        m2.e("MicroMsg.WAGamePreloadManager", "downloadSubPackage fail!", null);
                    } else {
                        q qVarB = p.f209401a.b(k6Var2, k6Var2.i0().f258277r.e(k6Var2.f70470m, modulePkgInfo.name), null);
                        qVarB.a(new g(this, pathOrModule));
                        qVarB.b(n.f209399b);
                    }
                }
            }
        }
    }

    public void b() {
        x0 x0Var = this.f73770b;
        if (x0Var != null) {
            synchronized (x0Var.f268883j) {
                Iterator it = x0Var.f268883j.iterator();
                while (it.hasNext()) {
                    ((ja1.f) it.next()).f278796g = false;
                }
                x0Var.f268883j.clear();
            }
            synchronized (x0Var.f268884k) {
                Iterator it5 = x0Var.f268884k.iterator();
                while (it5.hasNext()) {
                    ((ja1.f) it5.next()).f278796g = false;
                }
                x0Var.f268884k.clear();
            }
            synchronized (x0Var.f268882i) {
                ((HashMap) x0Var.f268882i).clear();
            }
            this.f73770b = null;
            this.f73773e = null;
            this.f73771c = null;
            this.f73772d = null;
            this.f73769a = null;
        }
        this.f73774f = false;
    }

    public final void c(JSONObject jSONObject, String str, String str2) {
        h hVar = new h(this, str, str2);
        if (this.f73771c.f268703p <= 0) {
            m2.j("MicroMsg.WAGamePreloadManager", "maxDownloadConcurrent <= 0 ", null);
            return;
        }
        HashMap map = new HashMap();
        int i16 = this.f73771c.f268713z;
        x0 x0Var = this.f73770b;
        StringBuilder sb6 = new StringBuilder();
        AtomicInteger atomicInteger = ia1.i.f268752b;
        ia1.h.f268749a.getClass();
        sb6.append(ia1.i.f268752b.incrementAndGet());
        sb6.append("");
        x0Var.b(jSONObject, CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL, map, null, i16, hVar, sb6.toString(), "test");
    }

    public void d() throws JSONException {
        if (this.f73776h) {
            if (!this.f73774f) {
                m2.e("MicroMsg.WAGamePreloadManager", "hasn't init!", null);
                return;
            }
            k6 k6Var = this.f73769a;
            if (k6Var == null) {
                return;
            }
            if (k6Var.P() == null) {
                m2.e("MicroMsg.WAGamePreloadManager", "downloadPreloadFiles getAppConfig null!", null);
                return;
            }
            JSONArray jSONArray = this.f73769a.P().f258359u;
            if (jSONArray != null) {
                j.a().b(3000, jSONArray.length());
                for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                    try {
                        JSONObject jSONObject = jSONArray.getJSONObject(i16);
                        if (jSONObject != null) {
                            String strOptString = jSONObject.optString("url");
                            String strOptString2 = jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
                            if (!x8.K0(strOptString) && !x8.K0(strOptString2)) {
                                if (((f2) this.f73772d).access(strOptString2) == i1.OK) {
                                    m2.j("MicroMsg.WAGamePreloadManager", "predownload path %s has exists!", strOptString2);
                                } else {
                                    this.f73775g.add(strOptString);
                                    c(jSONObject, strOptString, strOptString2);
                                }
                            }
                        }
                    } catch (JSONException e16) {
                        m2.n("MicroMsg.WAGamePreloadManager", e16, "", new Object[0]);
                    }
                }
            }
            r rVarP = this.f73769a.P();
            if (rVarP == null) {
                m2.e("MicroMsg.WAGamePreloadManager", "downloadPreloadFiles config null\uff01", null);
                return;
            }
            String str = this.f73769a.f70470m;
            ArrayList arrayList = rVarP.f258360v;
            if (arrayList != null) {
                j.a().b(4000, arrayList.size());
            }
            a();
        }
    }
}
