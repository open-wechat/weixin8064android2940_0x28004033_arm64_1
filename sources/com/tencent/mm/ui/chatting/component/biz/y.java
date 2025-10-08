package com.tencent.mm.ui.chatting.component.biz;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.o6;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.pluginsdk.ui.chat.p4;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class y implements p4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f187133a;

    public y(a aVar) {
        this.f187133a = aVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.p4
    public boolean a(boolean z16) {
        vj.n nVarK0;
        vj.h hVarC;
        List list;
        a aVar = this.f187133a;
        vj.o oVar = aVar.f187068h;
        if (oVar != null && (nVarK0 = oVar.K0(false)) != null && (hVarC = nVarK0.c()) != null && (list = hVarC.f383079b) != null && !list.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(((bu0.g0) hVarC.f383079b.get(0)).f17831e);
                AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
                appBrandStatObject.f82713f = o6.CTRL_INDEX;
                appBrandStatObject.f82714g = aVar.f187068h.field_username;
                ((oc) ((b5) n0.c(b5.class))).Ba(a3.f181960a, jSONObject.optString("userName"), null, 0, 0, jSONObject.optString("pagePath"), appBrandStatObject, aVar.f187068h.field_appId);
                return true;
            } catch (JSONException unused) {
            }
        }
        return false;
    }
}
