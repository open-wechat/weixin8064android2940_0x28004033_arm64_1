package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/pay/w0;", "Lcom/tencent/mm/ipcinvoker/k0;", "Landroid/os/Bundle;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class w0 implements com.tencent.mm.ipcinvoker.k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle data = (Bundle) obj;
        kotlin.jvm.internal.o.g(data, "data");
        com.tencent.mm.sdk.platformtools.m2.j("JsApiRequestContactDisplayInfo", "start handle IPCGetContactInfoTask", null);
        String[] stringArray = data.getStringArray("hashItemList");
        if (stringArray == null) {
            return new Bundle();
        }
        ArrayList arrayList = new ArrayList();
        for (String str : stringArray) {
            d3 d3VarAa = ((vx2.q) ((wx2.e) bv4.n0.c(wx2.e.class))).aa(str, 2);
            if (d3VarAa != null && ((int) d3VarAa.f61774x2) > 0) {
                String strF0 = d3VarAa.F0();
                if (x8.K0(strF0)) {
                    strF0 = d3VarAa.k2();
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                kotlin.jvm.internal.o.d(str);
                linkedHashMap.put("userHash", str);
                kotlin.jvm.internal.o.d(strF0);
                linkedHashMap.put("nickname", strF0);
                ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                com.tencent.mm.modelavatar.q0 q0VarQ0 = com.tencent.mm.modelavatar.b1.ma().q0(d3VarAa.h1());
                if (q0VarQ0 != null) {
                    String strD = q0VarQ0.d();
                    kotlin.jvm.internal.o.f(strD, "getSmallUrl(...)");
                    linkedHashMap.put("headUrl", strD);
                } else {
                    linkedHashMap.put("headUrl", "");
                }
                String string = new JSONObject(linkedHashMap).toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                arrayList.add(string);
            }
        }
        Bundle bundle = new Bundle();
        if (arrayList.size() <= 0) {
            return bundle;
        }
        com.tencent.mm.sdk.platformtools.m2.j("JsApiRequestContactDisplayInfo", "IPCGetContactInfoTask end get data succ", null);
        bundle.putStringArray("retInfoList", (String[]) arrayList.toArray(new String[0]));
        return bundle;
    }
}
