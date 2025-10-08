package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;

/* loaded from: classes8.dex */
public class z2 implements j3 {

    /* renamed from: a */
    public final /* synthetic */ JsApiOperateWXData$OperateWXDataTask f75343a;

    public z2(JsApiOperateWXData$OperateWXDataTask jsApiOperateWXData$OperateWXDataTask) {
        this.f75343a = jsApiOperateWXData$OperateWXDataTask;
    }

    public void a(String str, int i16) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiOperateWXData", "onFailure !", null);
        JsApiOperateWXData$OperateWXDataTask jsApiOperateWXData$OperateWXDataTask = this.f75343a;
        jsApiOperateWXData$OperateWXDataTask.f74935z = "fail:" + str;
        jsApiOperateWXData$OperateWXDataTask.A = i16;
        jsApiOperateWXData$OperateWXDataTask.c();
    }

    public final void b(String str) {
        boolean zIsEmpty;
        com.tencent.mm.sdk.platformtools.r4 r4Var;
        JsApiOperateWXData$OperateWXDataTask jsApiOperateWXData$OperateWXDataTask = this.f75343a;
        try {
            StringBuilder sb6 = new StringBuilder();
            boolean z16 = x8.f182599a;
            sb6.append(SystemClock.elapsedRealtime());
            sb6.append("");
            String strK = ym5.l.k(new String[]{jsApiOperateWXData$OperateWXDataTask.f74933y, jsApiOperateWXData$OperateWXDataTask.S + "", jsApiOperateWXData$OperateWXDataTask.f74916i + "", sb6.toString()}, "$");
            jsApiOperateWXData$OperateWXDataTask.f74921p = strK;
            r4Var = JsApiOperateWXData$OperateWXDataTask.f74911q1;
            r4Var.putString(strK, str);
        } catch (Throwable th6) {
            try {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiOperateWXData", "runInMainProcess::onSuccess, write to XProcessStore failed, appId[%s], callbackId[%d] e=%s", jsApiOperateWXData$OperateWXDataTask.f74933y, Integer.valueOf(jsApiOperateWXData$OperateWXDataTask.f74916i), th6);
                jsApiOperateWXData$OperateWXDataTask.f74921p = null;
                ql3.f.INSTANCE.idkeyStat(1063L, 1L, 1L, false);
                if (!zIsEmpty) {
                    return;
                }
            } finally {
                if (TextUtils.isEmpty(jsApiOperateWXData$OperateWXDataTask.f74921p)) {
                    jsApiOperateWXData$OperateWXDataTask.f74920o = str;
                }
            }
        }
        if (TextUtils.isEmpty(r4Var.getString(jsApiOperateWXData$OperateWXDataTask.f74921p, null))) {
            throw new IOException("write data failed");
        }
        ql3.f.INSTANCE.idkeyStat(1063L, 0L, 1L, false);
        if (!TextUtils.isEmpty(jsApiOperateWXData$OperateWXDataTask.f74921p)) {
        }
    }
}
