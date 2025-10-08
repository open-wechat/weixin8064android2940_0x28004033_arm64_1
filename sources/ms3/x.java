package ms3;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import mx3.t0;
import org.json.JSONObject;
import ph5.c1;

/* loaded from: classes4.dex */
public final class x implements ls3.h {
    public static final void b(x xVar, ls3.d dVar, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$backToJs", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiScanQR");
        xVar.getClass();
        SnsMethodCalculate.markStartTimeMs("backToJs", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiScanQR");
        if (z16) {
            dVar.a("ok", c1.k(new oh5.l("ret", 1)));
        } else {
            dVar.a("fail", c1.k(new oh5.l("ret", 2)));
        }
        SnsMethodCalculate.markEndTimeMs("backToJs", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiScanQR");
        SnsMethodCalculate.markEndTimeMs("access$backToJs", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiScanQR");
    }

    @Override // ls3.h
    public void a(ls3.d jsApiContext, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiScanQR");
        kotlin.jvm.internal.o.g(jsApiContext, "jsApiContext");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("scanUrl", "");
        int iOptInt = data.optInt("directJump", 0);
        data.optInt("syncQrImageDownload", 0);
        String strOptString2 = data.optString("qrExtInfo", "");
        Bundle bundle = new Bundle();
        bundle.putString("qrExtInfo", strOptString2);
        bundle.putInt("qrIsDirectJump", iOptInt);
        Context contextC = jsApiContext.c();
        if (!(contextC instanceof Activity)) {
            m2.e("SnsAdForm.ScanQR", "the context is not activity", null);
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiScanQR");
            return;
        }
        pw3.a0 a0Var = new pw3.a0(contextC, jsApiContext.e(), 2, bundle);
        String strL = t0.l("adId", strOptString);
        if ((strL == null || strL.length() == 0) || !w6.k(strL)) {
            kotlin.jvm.internal.o.d(strOptString);
            t tVar = new t(this, jsApiContext, a0Var, strOptString, iOptInt);
            SnsMethodCalculate.markStartTimeMs("download", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiScanQR");
            t0.d("adId", strOptString, new w(strOptString, tVar));
            SnsMethodCalculate.markEndTimeMs("download", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiScanQR");
        } else {
            kotlin.jvm.internal.o.d(strL);
            kotlin.jvm.internal.o.d(strOptString);
            c(jsApiContext, a0Var, strL, strOptString, iOptInt == 1);
        }
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiScanQR");
    }

    public final void c(ls3.d dVar, pw3.a0 a0Var, String str, String str2, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("doScan", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiScanQR");
        if (z16) {
            a0Var.k(str, str2, new u(this, dVar));
        } else {
            a0Var.l(str, str2, new v(this, dVar));
        }
        SnsMethodCalculate.markEndTimeMs("doScan", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiScanQR");
    }
}
