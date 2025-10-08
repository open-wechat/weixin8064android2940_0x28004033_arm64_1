package com.tencent.mm.plugin.appbrand.screenshot;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.utils.j1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class j0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "returnTakeScreenshot";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        t8 t8Var = (t8) lVar;
        if (t8Var == null) {
            return;
        }
        String enterPath = j1.a(jSONObject != null ? jSONObject.optString("url") : null, "");
        AppBrandRuntime runtime = t8Var.getRuntime();
        if (runtime != null) {
            w wVar = (w) runtime.Y(w.class);
            if (wVar == null) {
                wVar = new w();
                runtime.l(wVar);
            }
            kotlin.jvm.internal.o.g(enterPath, "enterPath");
            CopyOnWriteArraySet copyOnWriteArraySet = wVar.f83432d;
            ArrayList arrayList = new ArrayList(copyOnWriteArraySet);
            copyOnWriteArraySet.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                x xVar = (x) it.next();
                xVar.getClass();
                xVar.a(j1.a(enterPath, xVar.f83438b));
            }
        }
        String str = TextUtils.isEmpty(null) ? "ok" : null;
        String str2 = str != null ? str : "";
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 0);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        t8Var.a(i16, u(str2, jSONObject2));
    }
}
