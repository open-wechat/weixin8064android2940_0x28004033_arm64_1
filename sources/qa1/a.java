package qa1;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appstorage.f2;
import com.tencent.mm.plugin.appbrand.appstorage.i3;
import com.tencent.mm.plugin.appbrand.appstorage.m1;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.appbrand.c9;
import com.tencent.mm.plugin.appbrand.d9;
import com.tencent.mm.plugin.appbrand.e9;
import com.tencent.mm.plugin.appbrand.jsruntime.f0;
import com.tencent.mm.plugin.appbrand.permission.AppRuntimeApiPermissionBundle;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.utils.s3;
import com.tencent.mm.sdk.platformtools.m2;
import ge.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import ma1.i;
import na1.h;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class a extends h {

    /* renamed from: d */
    public d9 f334045d;

    /* renamed from: e */
    public final AtomicBoolean f334046e;

    public a(na1.g gVar, t8 t8Var) {
        super(gVar, t8Var);
        this.f334046e = new AtomicBoolean(false);
    }

    @Override // na1.h
    public void a() {
        e9 e9Var = c9.f72617a;
        t8 t8Var = this.f309532a;
        d9 d9Var = this.f334045d;
        e9Var.getClass();
        int iHashCode = t8Var.hashCode();
        m2.j("MicroMsg.AppBrandServiceOnRuntimeReadyListenerMgr", "removeListener service:%d, listener:%d", Integer.valueOf(iHashCode), Integer.valueOf(d9Var.hashCode()));
        synchronized (e9Var) {
            List list = (List) e9Var.f73584a.get(iHashCode);
            if (list == null) {
                return;
            }
            list.remove(d9Var);
            if (list.isEmpty()) {
                e9Var.f73584a.remove(iHashCode);
            }
        }
    }

    @Override // na1.h
    public void b() {
        a$$a a__a = new a$$a(this);
        this.f334045d = a__a;
        e9 e9Var = c9.f72617a;
        t8 t8Var = this.f309532a;
        e9Var.getClass();
        int iHashCode = t8Var.hashCode();
        m2.j("MicroMsg.AppBrandServiceOnRuntimeReadyListenerMgr", "addListener service:%d, listener:%d", Integer.valueOf(iHashCode), Integer.valueOf(a__a.hashCode()));
        synchronized (e9Var) {
            List arrayList = (List) e9Var.f73584a.get(iHashCode);
            if (arrayList == null) {
                arrayList = new ArrayList();
                e9Var.f73584a.put(iHashCode, arrayList);
            }
            arrayList.add(a__a);
            e9Var.a(iHashCode, arrayList);
        }
    }

    public void d() {
        if (this.f334046e.get()) {
            return;
        }
        String appId = this.f309532a.getAppId();
        i iVar = (i) this.f309533b;
        m2.j("MicroMsg.ProxyAppBrandServiceOnRuntimeReadyListener", "AppBrandRuntimeProfile| onRuntimeReady %s, %s", appId, iVar.f303680c);
        f0 f0Var = (f0) iVar.f303679b.r0(f0.class);
        Runnable runnable = new Runnable() { // from class: qa1.a$$b
            @Override // java.lang.Runnable
            public final void run() {
                AppRuntimeApiPermissionBundle appRuntimeApiPermissionBundle;
                a aVar;
                HashMap map;
                JSONObject jSONObject;
                a aVar2;
                HashMap map2;
                boolean z16;
                JSONObject jSONObject2;
                a aVar3 = this.f334048d;
                AppBrandRuntime runtime = aVar3.f309532a.getRuntime();
                if (runtime == null || runtime.q0()) {
                    return;
                }
                boolean z17 = true;
                if (aVar3.f334046e.getAndSet(true)) {
                    return;
                }
                m2.j("MicroMsg.ProxyAppBrandServiceOnRuntimeReadyListener", "AppBrandRuntimeProfile| start prepareDataForNode %s, %s", aVar3.f309532a.getAppId(), ((i) aVar3.f309533b).f303680c);
                HashMap map3 = new HashMap();
                ib1.g gVar = ((n) runtime).O1;
                ib1.h hVar = null;
                if (gVar == null) {
                    m2.s("MicroMsg.ProxyAppBrandServiceOnRuntimeReadyListener", "fillPermissionBytes controller null", null);
                } else {
                    synchronized (gVar.f269103e) {
                        appRuntimeApiPermissionBundle = gVar.f269104f;
                    }
                    if (appRuntimeApiPermissionBundle != null) {
                        byte[] bArr = appRuntimeApiPermissionBundle.f82296d;
                        byte[] bArr2 = appRuntimeApiPermissionBundle.f82297e;
                        map3.put("fg", bArr);
                        map3.put("bg", bArr2);
                    }
                    synchronized (gVar.f269105g) {
                        HashMap map4 = gVar.f269106h;
                        if (map4 != null && !map4.isEmpty()) {
                            hVar = new ib1.h(gVar);
                        }
                    }
                    e.d(map3, hVar);
                }
                map3.put("state", 0);
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("appId", runtime.f70470m);
                    jSONObject3.put("appversion", runtime.i0() == null ? 0 : runtime.i0().f258277r.pkgVersion);
                    jSONObject3.put("appstate", runtime.i0() == null ? 0 : runtime.i0().f258277r.f71036d + 1);
                } catch (JSONException e16) {
                    m2.e("MicroMsg.PrepareDataForNodeHelper", "prepareCommonData e:%s", e16);
                }
                ia1.a aVar4 = (ia1.a) runtime.b(ia1.a.class);
                if (aVar4 != null) {
                    JSONObject jSONObject4 = new JSONObject();
                    try {
                        jSONObject4.put("maxWebsocketConcurrent", aVar4.f268701n);
                        jSONObject4.put("socketDomains", ue.f.b(aVar4.f268705r));
                        jSONObject4.put("websocketSkipPortCheck", aVar4.A);
                        jSONObject4.put("websocketTimeoutMS", aVar4.f268697g);
                        jSONObject4.put("headerFilterMode", aVar4.E);
                        jSONObject4.put("blacklistHeaders", ue.f.b(aVar4.f268710w));
                        jSONObject4.put("whitelistHeaders", ue.f.b(aVar4.f268711x));
                        jSONObject4.put("referer", aVar4.D);
                        jSONObject4.put("canSkipCheckDomainsByArg", aVar4.f268694d);
                        jSONObject4.put("shouldCheckDomains", aVar4.f268695e);
                        jSONObject4.put("userAgentString", aVar4.B);
                        jSONObject3.put("networkConfig", jSONObject4);
                    } catch (JSONException e17) {
                        m2.e("MicroMsg.PrepareDataForNodeHelper", "prepareNetworkConfigData e:%s", e17);
                    }
                }
                s3 s3Var = (s3) runtime.b(s3.class);
                if (s3Var != null) {
                    JSONObject jSONObject5 = new JSONObject();
                    try {
                        jSONObject5.put("nativeBufferSizeLimitByte", s3Var.f85309h);
                        jSONObject5.put("itemBase64", s3Var.f85308g);
                        jSONObject5.put("itemID", s3Var.f85307f);
                        jSONObject5.put("itemKey", s3Var.f85306e);
                        jSONObject5.put("outKey", s3Var.f85305d);
                        jSONObject3.put("nativeBufferConfig", jSONObject5);
                    } catch (JSONException e18) {
                        m2.e("MicroMsg.PrepareDataForNodeHelper", "prepareNativeBufferConfigData e:%s", e18);
                    }
                }
                t1 t1VarZ = runtime.Z();
                if (t1VarZ == null) {
                    aVar = aVar3;
                    map = map3;
                } else {
                    if (!(t1VarZ instanceof f2)) {
                        throw new IllegalStateException("getFileSystem not LuggageFileSystemRegistry");
                    }
                    JSONObject jSONObject6 = new JSONObject();
                    LinkedList<t1> linkedList = ((f2) t1VarZ).f71782d;
                    int i16 = 0;
                    while (i16 < linkedList.size()) {
                        t1 t1Var = (t1) linkedList.get(i16);
                        if (t1Var instanceof i3) {
                            i3 i3Var = (i3) t1Var;
                            String str = i3Var.f71817d;
                            String str2 = i3Var.f71818e;
                            long j16 = i3Var.f71819f;
                            aVar2 = aVar3;
                            map2 = map3;
                            m2.j("MicroMsg.PrepareDataForNodeHelper", "prepareFSData rootPath:%s pathPrefix:%s quota:%d", str, str2, Long.valueOf(j16));
                            try {
                                jSONObject2 = new JSONObject();
                                z16 = true;
                            } catch (JSONException e19) {
                                e = e19;
                                z16 = true;
                            }
                            try {
                                jSONObject2.put("type", 1);
                                jSONObject2.put("rootPath", str);
                                jSONObject2.put("quota", j16);
                                jSONObject6.put(str2, jSONObject2);
                            } catch (JSONException e26) {
                                e = e26;
                                m2.e("MicroMsg.PrepareDataForNodeHelper", "prepareFSData e:%s", e);
                                i16++;
                                z17 = z16;
                                aVar3 = aVar2;
                                map3 = map2;
                            }
                        } else {
                            aVar2 = aVar3;
                            map2 = map3;
                            z16 = z17;
                        }
                        i16++;
                        z17 = z16;
                        aVar3 = aVar2;
                        map3 = map2;
                    }
                    aVar = aVar3;
                    map = map3;
                    for (t1 t1Var2 : linkedList) {
                        if (t1Var2 instanceof m1) {
                            m1 m1Var = (m1) t1Var2;
                            String str3 = m1Var.f71865e;
                            String str4 = m1Var.f71866f;
                            try {
                                jSONObject = new JSONObject();
                            } catch (JSONException e27) {
                                e = e27;
                            }
                            try {
                                jSONObject.put("type", 0);
                                jSONObject.put("rootPath", str3);
                                jSONObject6.put(str4, jSONObject);
                            } catch (JSONException e28) {
                                e = e28;
                                m2.e("MicroMsg.PrepareDataForNodeHelper", "prepareFSData e:%s", e);
                            }
                        }
                    }
                    try {
                        jSONObject3.put("fsData", jSONObject6);
                    } catch (JSONException e29) {
                        m2.e("MicroMsg.PrepareDataForNodeHelper", "prepareFSData e:%s", e29);
                    }
                }
                oa1.d dVar = oa1.e.f317498a;
                if (dVar != null) {
                    dVar.a(runtime, jSONObject3);
                }
                jSONObject3.toString();
                HashMap map5 = map;
                map5.put("wxaData", jSONObject3);
                h hVar2 = aVar;
                map5.put("envType", ((i) hVar2.f309533b).f303680c.toString());
                hVar2.c(map5);
            }
        };
        if (f0Var.h()) {
            runnable.run();
        } else {
            f0Var.post(runnable);
        }
    }
}
