package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage;

import android.text.TextUtils;
import com.tencent.luggage.sdk.config.LaunchWxaAppInfoParcelized;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.appstorage.i1;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.m2;
import com.tencent.mm.plugin.appbrand.permission.AppRuntimeApiPermissionBundle;
import com.tencent.mm.plugin.appbrand.utils.b4;
import com.tencent.mm.sdk.platformtools.z9;
import ib1.b1;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class p implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ q f80764a;

    public p(q qVar) {
        this.f80764a = qVar;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException {
        AppBrandLaunchReferrer appBrandLaunchReferrer;
        t tVar = this.f80764a.f80765b;
        int i16 = t.Z2;
        tVar.getClass();
        AppBrandSysConfigWC appBrandSysConfigWC = (AppBrandSysConfigWC) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new IPCString(tVar.f70470m), v.class);
        int i17 = 1;
        if (appBrandSysConfigWC != null) {
            appBrandSysConfigWC.f258277r = new WxaPkgWrappingInfo();
            appBrandSysConfigWC.f258277r.f71036d = tVar.a0().f72851g;
            appBrandSysConfigWC.f258277r.pkgVersion = tVar.a0().L;
            appBrandSysConfigWC.f258277r.f71038f = true;
            appBrandSysConfigWC.A = new LaunchWxaAppInfoParcelized(AppRuntimeApiPermissionBundle.f82295g, null, null, false, false, null, false, 0, 224, null);
        } else {
            appBrandSysConfigWC = null;
        }
        int i18 = 0;
        if (appBrandSysConfigWC == null) {
            tVar.O();
        } else {
            ((m2) tVar.D).add(appBrandSysConfigWC);
            String str = tVar.f70470m;
            String str2 = tVar.f70470m;
            ue.z zVar = ue.y.f372556b;
            h21.r rVarH = h21.r.h(str, "{}", "{}", false, zVar != null ? zVar.i(str2) : false);
            rVarH.I = tVar.a0().f72853i;
            tVar.j1(rVarH);
            tVar.O1 = new ib1.g(new b1(tVar), -1, true);
            tVar.p0(true);
            tVar.I2();
        }
        t tVar2 = this.f80764a.f80765b;
        AppBrandInitConfigWC appBrandInitConfigWCA0 = tVar2.a0();
        if (appBrandInitConfigWCA0 == null || (appBrandLaunchReferrer = appBrandInitConfigWCA0.D) == null || appBrandLaunchReferrer.f72894d != 7) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenSdkJsApiProcessor", "initConfig is null or lanunchScene is err, return", null);
        } else {
            try {
                JSONObject jSONObject = new JSONObject(!TextUtils.isEmpty(appBrandInitConfigWCA0.S) ? appBrandInitConfigWCA0.S : appBrandInitConfigWCA0.D.f72904q);
                JSONObject jSONObject2 = new JSONObject(jSONObject.getString("args"));
                zc1.e0 e0Var = new zc1.e0();
                if (tVar2.Z().getTempDirectory(e0Var) == i1.OK) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Object obj2 = jSONObject2.get(next);
                        if (obj2 instanceof String) {
                            String str3 = (String) obj2;
                            if (((str3 == null || !str3.startsWith("content://")) ? i18 : i17) != 0) {
                                jSONObject2.put(next, b4.a(tVar2, (String) e0Var.f443487a, (String) obj2));
                            }
                        }
                        if (obj2 instanceof JSONArray) {
                            JSONArray jSONArray = (JSONArray) obj2;
                            for (int i19 = i18; i19 < jSONArray.length(); i19++) {
                                Object obj3 = jSONArray.get(i19);
                                if (obj3 instanceof String) {
                                    String str4 = (String) obj3;
                                    if (str4 != null && str4.startsWith("content://")) {
                                        jSONArray.put(b4.a(tVar2, (String) e0Var.f443487a, (String) obj3));
                                    }
                                }
                            }
                            jSONObject2.put(next, jSONArray);
                            i17 = 1;
                            i18 = 0;
                        }
                    }
                    jSONObject.put("args", jSONObject2.toString());
                    String string = jSONObject.toString();
                    if (TextUtils.isEmpty(appBrandInitConfigWCA0.S)) {
                        appBrandInitConfigWCA0.D.f72904q = string;
                    } else {
                        appBrandInitConfigWCA0.S = string;
                    }
                }
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.OpenSdkJsApiProcessor", "", e16);
            }
        }
        return null;
    }
}
