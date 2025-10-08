package n03;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import bv4.n0;
import com.tencent.mm.app.x;
import com.tencent.mm.plugin.appbrand.jsapi.nfc.hce.HCEService;
import com.tencent.mm.plugin.appbrand.jsapi.nfc.hce.api.ext.HceServiceBase$CheckIsSupportHCETask;
import com.tencent.mm.sdk.platformtools.m2;
import i40.g0;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class t {

    /* renamed from: r, reason: collision with root package name */
    public static final l f307946r;

    /* renamed from: s, reason: collision with root package name */
    public static t f307947s;

    /* renamed from: e, reason: collision with root package name */
    public i f307952e;

    /* renamed from: f, reason: collision with root package name */
    public z51.a f307953f;

    /* renamed from: i, reason: collision with root package name */
    public f f307956i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f307957j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f307958k;

    /* renamed from: m, reason: collision with root package name */
    public final z51.b f307960m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f307961n;

    /* renamed from: o, reason: collision with root package name */
    public JSONObject f307962o;

    /* renamed from: p, reason: collision with root package name */
    public final g0 f307963p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f307964q;

    /* renamed from: a, reason: collision with root package name */
    public String f307948a = "";

    /* renamed from: b, reason: collision with root package name */
    public v f307949b = v.f307966f;

    /* renamed from: c, reason: collision with root package name */
    public v f307950c = v.f307968h;

    /* renamed from: d, reason: collision with root package name */
    public String f307951d = "";

    /* renamed from: g, reason: collision with root package name */
    public String f307954g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f307955h = "";

    /* renamed from: l, reason: collision with root package name */
    public String f307959l = "";

    static {
        l lVar = new l(null);
        f307946r = lVar;
        try {
            lVar.a().h(new JSONObject(), false, null);
            m2.j("LiteAppNFCServiceMgr", "init in companion invoke registerProxyService", null);
        } catch (Exception e16) {
            m2.e("LiteAppNFCServiceMgr", "init failed", e16);
        }
    }

    public t() {
        c cVar = d.f307915b;
        d dVar = d.f307916c;
        if (dVar == null) {
            synchronized (cVar) {
                dVar = d.f307916c;
                if (dVar == null) {
                    dVar = new d(null);
                    d.f307916c = dVar;
                }
            }
        }
        this.f307960m = dVar.f307917a;
        this.f307962o = new JSONObject();
        this.f307963p = (g0) n0.c(g0.class);
    }

    public static final void a(t tVar) {
        tVar.f307956i = null;
        tVar.f307951d = "";
        tVar.f307948a = "";
        tVar.f307954g = "";
        tVar.f307955h = "";
        tVar.f307959l = "";
        tVar.f307957j = false;
        tVar.f307958k = false;
        tVar.f307961n = false;
        tVar.f307962o = new JSONObject();
        m2.j("LiteAppNFCServiceMgr", "reset cache finish", null);
    }

    public final boolean b() {
        if (!kotlin.jvm.internal.o.b(this.f307954g, "") && !kotlin.jvm.internal.o.b(this.f307955h, "")) {
            return true;
        }
        m2.e("LiteAppNFCServiceMgr", "checkAndlaunchLiteApp failed, appId or storeActionName is empty, appId=" + this.f307954g + ", storeActionName=" + this.f307955h, null);
        return false;
    }

    public final void c(JSONObject jSONObject) {
        try {
            m2.j("LiteAppNFCServiceMgr", "dispatchStoreCommand", null);
            ((com.tencent.mm.feature.lite.i) this.f307963p).lb(this.f307954g, this.f307955h, jSONObject);
        } catch (Exception e16) {
            m2.e("LiteAppNFCServiceMgr", "dispatchStore=%s", e16.toString());
        }
    }

    public final void d() {
        if (kotlin.jvm.internal.o.b(this.f307954g, "") || kotlin.jvm.internal.o.b(this.f307955h, "")) {
            f fVar = this.f307956i;
            if (fVar == null) {
                m2.e("LiteAppNFCServiceMgr", "ensureNfcRegistionKvInfo failed registerData is null", null);
                return;
            }
            kotlin.jvm.internal.o.d(fVar);
            String str = fVar.f307923f;
            kotlin.jvm.internal.o.f(str, "<get-appId>(...)");
            this.f307954g = str;
            f fVar2 = this.f307956i;
            kotlin.jvm.internal.o.d(fVar2);
            String str2 = fVar2.f307920c;
            kotlin.jvm.internal.o.f(str2, "<get-storeActionName>(...)");
            this.f307955h = str2;
            f fVar3 = this.f307956i;
            kotlin.jvm.internal.o.d(fVar3);
            String str3 = fVar3.f307924g;
            kotlin.jvm.internal.o.f(str3, "<get-payHomePage>(...)");
            this.f307959l = str3;
            m2.j("LiteAppNFCServiceMgr", "registerData appId=" + this.f307954g + ", storeActionName=" + this.f307955h + ", payHomePage=" + this.f307959l, null);
        }
    }

    public final Context e() {
        WeakReference weakReferenceK = x.k();
        if (weakReferenceK != null) {
            return (Activity) weakReferenceK.get();
        }
        return null;
    }

    public final void f(JSONObject option) {
        kotlin.jvm.internal.o.g(option, "option");
        this.f307964q = true;
        if (this.f307962o.length() == 0) {
            m2.j("LiteAppNFCServiceMgr", "firstMessageMap is empty, ignored", null);
            return;
        }
        c(this.f307962o);
        this.f307962o = new JSONObject();
        m2.j("LiteAppNFCServiceMgr", "onStoreReady finish", null);
    }

    public final void g(JSONObject option) throws JSONException {
        kotlin.jvm.internal.o.g(option, "option");
        z51.b bVar = this.f307960m;
        Context contextE = e();
        p pVar = new p();
        ((z51.c) bVar).getClass();
        if (a61.f.f1387d == null) {
            a61.f.f1387d = new a61.f();
        }
        a61.f fVar = a61.f.f1387d;
        if (fVar != null) {
            JSONArray jSONArray = option.getJSONArray("aidList");
            kotlin.jvm.internal.o.d(contextE);
            List listA = fVar.a(contextE, pVar);
            Set linkedHashSet = new LinkedHashSet();
            kotlin.jvm.internal.o.d(jSONArray);
            ys4.c.d(jSONArray, new a61.e(linkedHashSet));
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                linkedHashSet2.add((String) it.next());
            }
            linkedHashSet.removeAll(linkedHashSet2);
            if (linkedHashSet.isEmpty()) {
                pVar.b(fVar.d("need to register is empty"));
                return;
            }
            linkedHashSet.addAll(linkedHashSet2);
            if (linkedHashSet.isEmpty()) {
                pVar.b(fVar.d("mergedAid to register is empty"));
            } else {
                fVar.g(contextE, linkedHashSet, pVar);
            }
        }
    }

    public final void h(JSONObject option, boolean z16, i iVar) throws JSONException {
        kotlin.jvm.internal.o.g(option, "option");
        m2.j("LiteAppNFCServiceMgr", "registerProxyService nfcModuleCallback=" + this.f307952e + ", proxyServiceCallback=" + this.f307953f, null);
        if (iVar != null) {
            this.f307952e = iVar;
        }
        if (this.f307953f == null) {
            this.f307953f = new q(this);
        }
        z51.b bVar = this.f307960m;
        Context contextE = e();
        z51.a aVar = this.f307953f;
        kotlin.jvm.internal.o.d(aVar);
        ((z51.c) bVar).getClass();
        m2.j("NFCHceProxyService", "registerHCE data=%s", option.toString());
        a61.f.f1386c = aVar;
        if (z16) {
            a61.h hVar = new a61.h();
            option.put("liteAppId", "liteAppId");
            if (contextE == null) {
                m2.e("HceRegisterService", "context is null, retry with a delay", null);
                ((q) aVar).b(hVar.c(13009, "context is null, retry with a delay"));
            } else {
                hVar.f1391c = contextE;
                hVar.f1392d = aVar;
                hVar.f1393e = option;
                hVar.f1394a = new a61.g(hVar);
                new HceServiceBase$CheckIsSupportHCETask(hVar, false).d();
            }
        }
    }

    public final void i(JSONObject option, ic.d moduleCallback) {
        kotlin.jvm.internal.o.g(option, "option");
        kotlin.jvm.internal.o.g(moduleCallback, "moduleCallback");
        z51.b bVar = this.f307960m;
        Context contextE = e();
        kotlin.jvm.internal.o.d(contextE);
        r rVar = new r(moduleCallback);
        ((z51.c) bVar).getClass();
        String strOptString = option.optString("permission", "");
        a61.o oVar = new a61.o();
        if (strOptString != null) {
            int iHashCode = strOptString.hashCode();
            if (iHashCode != -1018707417) {
                if (iHashCode != 108971) {
                    if (iHashCode == 633465929 && strOptString.equals("paymentSettings")) {
                        Intent intent = new Intent("android.settings.NFC_PAYMENT_SETTINGS");
                        if (intent.resolveActivity(contextE.getPackageManager()) != null) {
                            ue.h.a(contextE).j(intent, a61.n.f1396a);
                            rVar.b(a61.k.e(oVar, null, 1, null));
                            return;
                        } else {
                            m2.e("HceStateService", "cannot resolveActivity with intent", null);
                            rVar.b(oVar.c(14000, "cannot resolveActivity with intent"));
                            return;
                        }
                    }
                } else if (strOptString.equals("nfc")) {
                    Intent intent2 = new Intent("android.settings.NFC_SETTINGS");
                    PackageManager packageManager = contextE.getPackageManager();
                    kotlin.jvm.internal.o.f(packageManager, "getPackageManager(...)");
                    List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent2, 65536);
                    kotlin.jvm.internal.o.f(listQueryIntentActivities, "queryIntentActivities(...)");
                    int i16 = 0;
                    if (listQueryIntentActivities.size() > 0) {
                        m2.j("HceStateService", "NFC activity not null, activities size: " + listQueryIntentActivities.size(), null);
                        int size = listQueryIntentActivities.size();
                        while (i16 < size) {
                            ResolveInfo resolveInfo = listQueryIntentActivities.get(i16);
                            kotlin.jvm.internal.o.e(resolveInfo, "null cannot be cast to non-null type android.content.pm.ResolveInfo");
                            m2.j("HceStateService", "NFC activity: %s", resolveInfo.activityInfo.name);
                            i16++;
                        }
                        i16 = 1;
                    } else {
                        m2.e("HceStateService", "Cannot jump to NFC setting", null);
                    }
                    if (i16 == 0) {
                        rVar.b(oVar.b("cannot jump nfc setting"));
                        return;
                    }
                    ue.h.a(contextE).j(new Intent("android.settings.NFC_SETTINGS"), new a61.l(oVar));
                    rVar.b(a61.k.e(oVar, null, 1, null));
                    return;
                }
            } else if (strOptString.equals("defaultWalletApp")) {
                Intent intent3 = new Intent("android.nfc.cardemulation.action.ACTION_CHANGE_DEFAULT");
                intent3.putExtra("category", "payment");
                intent3.putExtra("component", new ComponentName(contextE, (Class<?>) HCEService.class));
                if (intent3.resolveActivity(contextE.getPackageManager()) != null) {
                    ue.h.a(contextE).j(intent3, a61.m.f1395a);
                    rVar.b(a61.k.e(oVar, null, 1, null));
                    return;
                } else {
                    m2.e("HceStateService", "cannot resolveActivity with intent", null);
                    rVar.b(oVar.c(14000, "cannot resolveActivity with intent"));
                    return;
                }
            }
        }
        m2.j("NFCHceProxyService", "unsupport request permission type, action=" + strOptString, null);
        rVar.b(oVar.b("unsupport request permission type"));
    }

    public final void j(JSONObject option, i moduleCallback) {
        kotlin.jvm.internal.o.g(option, "option");
        kotlin.jvm.internal.o.g(moduleCallback, "moduleCallback");
        z51.b bVar = this.f307960m;
        Context contextE = e();
        kotlin.jvm.internal.o.d(contextE);
        s sVar = new s(this, moduleCallback);
        ((z51.c) bVar).getClass();
        if (a61.f.f1387d == null) {
            a61.f.f1387d = new a61.f();
        }
        a61.f fVar = a61.f.f1387d;
        if (fVar != null) {
            fVar.f1394a = new a61.d(option, fVar, contextE, sVar);
            new HceServiceBase$CheckIsSupportHCETask(fVar, false).d();
        }
    }
}
