package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.oe;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class k4 extends n0 {
    public static final int CTRL_INDEX = 79;
    public static final String NAME = "operateWXData";

    /* renamed from: g, reason: collision with root package name */
    public static Boolean f75158g;

    public k4() {
        new u4();
    }

    public static void J(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String[] strArrB = JsApiOperateWXData$OperateWXDataTask.f74911q1.b();
            if (strArrB == null) {
                return;
            }
            for (String str2 : strArrB) {
                if (!TextUtils.isEmpty(str2) && str2.startsWith(str)) {
                    JsApiOperateWXData$OperateWXDataTask.f74911q1.remove(str2);
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiOperateWXData", "clear(%s) e=%s", str, th6);
        }
    }

    public static int K(String str) {
        int valueActualSize;
        int i16 = 0;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            String[] strArrB = JsApiOperateWXData$OperateWXDataTask.f74911q1.b();
            if (strArrB == null) {
                return 0;
            }
            int length = strArrB.length;
            int i17 = 0;
            while (i16 < length) {
                try {
                    String str2 = strArrB[i16];
                    if (!TextUtils.isEmpty(str2) && str2.startsWith(str)) {
                        com.tencent.mm.sdk.platformtools.r4 r4Var = JsApiOperateWXData$OperateWXDataTask.f74911q1;
                        if (r4Var.P()) {
                            ReentrantReadWriteLock.ReadLock readLock = r4Var.f182471g;
                            readLock.lock();
                            r4Var.c(r4Var.f182469e);
                            valueActualSize = r4Var.f182468d.getValueActualSize(str2);
                            readLock.unlock();
                        } else {
                            valueActualSize = r4Var.f182468d.getValueActualSize(str2);
                        }
                        i17 += valueActualSize;
                    }
                    i16++;
                } catch (Throwable th6) {
                    th = th6;
                    i16 = i17;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiOperateWXData", "clear(%s) e=%s", str, th);
                    return i16;
                }
            }
            return i17;
        } catch (Throwable th7) {
            th = th7;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.n0
    public void C(oe oeVar, o oVar) throws JSONException {
        boolean zX0;
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) oeVar.f77595b;
        JSONObject jSONObject = oeVar.f77596c;
        int i16 = oeVar.f77598e;
        try {
            boolean z16 = x8.f182599a;
            jSONObject.put("wxdataDequeueTimestamp", System.currentTimeMillis());
            String string = jSONObject.getString("data");
            ha1.c cVarA = ha1.c.a(jSONObject);
            JsApiOperateWXData$OperateWXDataTask jsApiOperateWXData$OperateWXDataTask = new JsApiOperateWXData$OperateWXDataTask();
            jsApiOperateWXData$OperateWXDataTask.f74933y = yVar.getAppId();
            jsApiOperateWXData$OperateWXDataTask.f74918m = "operateWXData";
            h21.o0 o0VarI0 = yVar.getRuntime().i0();
            if (o0VarI0 != null) {
                jsApiOperateWXData$OperateWXDataTask.f74924q = o0VarI0.f258277r.f71036d;
            }
            try {
                zX0 = yVar.getRuntime().x0(new JSONObject(string).optString("api_name"));
            } catch (JSONException unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiOperateWXData", "illegal arguments", null);
                zX0 = false;
            }
            jsApiOperateWXData$OperateWXDataTask.U = zX0;
            jsApiOperateWXData$OperateWXDataTask.f74913f = this;
            jsApiOperateWXData$OperateWXDataTask.f74914g = yVar;
            jsApiOperateWXData$OperateWXDataTask.f74919n = string;
            jsApiOperateWXData$OperateWXDataTask.T = cVarA;
            jsApiOperateWXData$OperateWXDataTask.f74916i = i16;
            jsApiOperateWXData$OperateWXDataTask.f74915h = new x2(jsApiOperateWXData$OperateWXDataTask, oVar);
            jsApiOperateWXData$OperateWXDataTask.F = new HashMap();
            AppBrandStatObject appBrandStatObjectD = com.tencent.mm.plugin.appbrand.l.d(jsApiOperateWXData$OperateWXDataTask.f74933y);
            if (appBrandStatObjectD != null) {
                jsApiOperateWXData$OperateWXDataTask.R = appBrandStatObjectD.f82713f;
            }
            if (yVar instanceof t8) {
                jsApiOperateWXData$OperateWXDataTask.S = 1;
            } else if (yVar instanceof p5) {
                jsApiOperateWXData$OperateWXDataTask.S = 2;
            }
            int iOptInt = jSONObject.optInt("queueLength", -1);
            long jOptLong = jSONObject.optLong("wxdataQueueTimestamp", Database.DictDefaultMatchValue);
            long jOptLong2 = jSONObject.optLong("wxdataDequeueTimestamp", Database.DictDefaultMatchValue);
            jsApiOperateWXData$OperateWXDataTask.W = iOptInt;
            jsApiOperateWXData$OperateWXDataTask.X = jOptLong;
            jsApiOperateWXData$OperateWXDataTask.Y = jOptLong2;
            jsApiOperateWXData$OperateWXDataTask.d();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiOperateWXData", "Exception %s", e16.getMessage());
            yVar.a(i16, o("fail"));
            oVar.a();
        }
    }
}
