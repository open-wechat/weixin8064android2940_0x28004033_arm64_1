package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.os.Looper;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.oe;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class l extends com.tencent.mm.plugin.appbrand.utils.e1 implements o, h {
    public l(String str) {
        String str2;
        StringBuilder sb6 = new StringBuilder("MicroMsg.AppBrandAuthJsApiQueue");
        if (TextUtils.isEmpty(str)) {
            str2 = "|DUMMY";
        } else {
            str2 = "|" + str;
        }
        sb6.append(str2);
        super(sb6.toString(), Looper.getMainLooper());
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.o
    public void a() {
        k(2);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.h
    public void l(n0 n0Var, oe oeVar) throws JSONException {
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = oeVar.f77595b;
        JSONObject jSONObject = oeVar.f77596c;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthJsApiQueue", "execute name[%s], callbackId[%d], appId[%s]", n0Var.k(), Integer.valueOf(oeVar.f77598e), lVar.getAppId());
        try {
            jSONObject.put("queueLength", ((LinkedList) this.f85179m).size());
        } catch (JSONException unused) {
        }
        i iVar = new i(this, lVar, n0Var, this, oeVar);
        synchronized (this.f85179m) {
            ((LinkedList) this.f85179m).offer(iVar);
        }
        k(1);
    }
}
