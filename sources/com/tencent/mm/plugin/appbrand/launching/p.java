package com.tencent.mm.plugin.appbrand.launching;

import android.os.SystemClock;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import java.util.LinkedList;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.f20;
import wq4.g20;
import wq4.p70;
import wq4.un0;

/* loaded from: classes8.dex */
public final class p implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f79994d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f79995e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int[] f79996f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f79997g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ICommLibReader f79998h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f79999i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f80000m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f80001n;

    public p(String str, int i16, int[] iArr, String str2, ICommLibReader iCommLibReader, int i17, long j16, String str3) {
        this.f79994d = str;
        this.f79995e = i16;
        this.f79996f = iArr;
        this.f79997g = str2;
        this.f79998h = iCommLibReader;
        this.f79999i = i17;
        this.f80000m = j16;
        this.f80001n = str3;
    }

    @Override // java.util.concurrent.Callable
    public Object call() throws JSONException {
        String str;
        g20 g20Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        f20 f20Var = new f20();
        f20Var.f398713e = this.f79994d;
        int i16 = this.f79995e;
        f20Var.f398712d = i16;
        boolean z16 = true;
        f20Var.f398717i = 1;
        int[] iArr = this.f79996f;
        kotlin.jvm.internal.o.d(iArr);
        int length = iArr.length;
        int i17 = 0;
        while (true) {
            str = this.f79997g;
            if (i17 >= length) {
                break;
            }
            int i18 = iArr[i17];
            LinkedList linkedList = f20Var.f398716h;
            un0 un0Var = new un0();
            un0Var.f411793d = i18;
            ICommLibReader iCommLibReader = this.f79998h;
            int[] iArr2 = iArr;
            int i19 = this.f79999i;
            if (i18 == 1) {
                int iO = com.tencent.mm.sdk.platformtools.x8.O(iCommLibReader != null ? iCommLibReader.Uc("privacyApiVersion") : null, 0);
                if (iCommLibReader != null) {
                    iCommLibReader.Z0();
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("popup_type", 2);
                jSONObject.put("version_type", i16);
                jSONObject.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, iO);
                jSONObject.put("use_privacy_check", true);
                jSONObject.put("app_version", i19);
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                un0Var.f411794e = string;
            } else if (i18 == 2) {
                int iA = h21.m2.f258245a.a(str);
                if (iA != 0) {
                    un0Var.f411794e = new JSONObject().put("ext_flag", iA).toString();
                }
            } else if (i18 == 4) {
                String strZ0 = iCommLibReader != null ? iCommLibReader.Z0() : null;
                if (strZ0 == null) {
                    strZ0 = "";
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("lib_version", strZ0);
                jSONObject2.put("app_version", i19);
                String string2 = jSONObject2.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                un0Var.f411794e = string2;
            }
            linkedList.add(un0Var);
            i17++;
            iArr = iArr2;
        }
        lVar.f66574a = f20Var;
        lVar.f66575b = new g20();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxabusiness/coldstartfetchdata";
        lVar.f66577d = 4024;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.f fVarB = com.tencent.mm.modelbase.o3.b(lVar.a(), 10000L);
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f80000m;
        LinkedList<p70> linkedList2 = (fVarB == null || (g20Var = (g20) fVarB.f66523d) == null) ? null : g20Var.f399572e;
        if (linkedList2 != null && !linkedList2.isEmpty()) {
            z16 = false;
        }
        String str2 = this.f80001n;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCgiPrefetchBeforeLaunch", "batchPrefetch for instanceId:" + str2 + ", appId:" + str + ", get empty resp, cost:" + jElapsedRealtime + "ms", null);
        } else {
            for (p70 p70Var : linkedList2) {
                StringBuilder sb6 = new StringBuilder("batchPrefetch for instanceId:");
                sb6.append(str2);
                sb6.append(", appId:");
                sb6.append(str);
                sb6.append(", get resp:");
                kotlin.jvm.internal.o.d(p70Var);
                sb6.append("{errcode:" + p70Var.f407161f + ", fetch_type:" + p70Var.f407159d + ", resp_data:" + p70Var.f407160e + '}');
                sb6.append(", cost:");
                sb6.append(jElapsedRealtime);
                sb6.append("ms");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCgiPrefetchBeforeLaunch", sb6.toString(), null);
            }
        }
        return fVarB;
    }
}
