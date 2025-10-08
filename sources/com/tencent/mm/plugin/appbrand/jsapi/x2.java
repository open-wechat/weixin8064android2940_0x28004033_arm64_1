package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class x2 extends f {
    private static final int CTRL_INDEX = 428;
    private static final String NAME = "addNativeDownloadTask";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        Bundle bundle;
        com.tencent.mm.plugin.appbrand.t8 t8Var = (com.tencent.mm.plugin.appbrand.t8) lVar;
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAddNativeDownloadTask", "data is null", null);
            t8Var.a(i16, o("fail:data is null"));
            return;
        }
        String strOptString = jSONObject.optString("taskName");
        String strOptString2 = jSONObject.optString("taskUrl");
        long jU = com.tencent.mm.sdk.platformtools.x8.U(jSONObject.optString("taskSize"), 0L);
        String strOptString3 = jSONObject.optString("fileMD5");
        String strOptString4 = jSONObject.optString("thumbUrl");
        String strOptString5 = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        Context context = t8Var.getContext();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAddNativeDownloadTask", "taskUrl : %s, taskSize : %s, fileMD5:[%s], title : %s, thumbUrl : %s", strOptString2, Long.valueOf(jU), strOptString3, strOptString5, strOptString4);
        if (!com.tencent.mm.sdk.platformtools.w4.s(context)) {
            t8Var.a(i16, o("fail:fail network not connected"));
            com.tencent.mm.sdk.platformtools.x3.h(new s2(this, context));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAddNativeDownloadTask", "fail, network not ready", null);
            return;
        }
        if (!eo.i.b()) {
            t8Var.a(i16, o("fail:fail sdcard not ready"));
            com.tencent.mm.sdk.platformtools.x3.h(new t2(this, context));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAddNativeDownloadTask", "fail, sdcard not ready", null);
            return;
        }
        if (jU > 0 && !eo.i.c(jU)) {
            t8Var.a(i16, o("fail:fail sdcard has not enough space"));
            com.tencent.mm.sdk.platformtools.x3.h(new u2(this, context));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAddNativeDownloadTask", "fail, not enough space, require size = " + jU, null);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strOptString2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAddNativeDownloadTask", "doAddDownloadTask fail, url is null", null);
            t8Var.a(i16, o("fail:taskUrl is null or nil"));
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("task_name", strOptString);
        intent.putExtra("task_url", strOptString2);
        intent.putExtra("task_size", jU);
        intent.putExtra("file_md5", strOptString3);
        intent.putExtra("appid", t8Var.getAppId());
        intent.putExtra("thumb_url", strOptString4);
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, strOptString5);
        intent.putExtra("app_developer", jSONObject.optString("developer"));
        intent.putExtra("app_version", jSONObject.optString("app_version"));
        intent.putExtra("app_desc", jSONObject.optString("app_desc"));
        intent.putExtra("app_privacy_url", jSONObject.optString("privacy_agreement_url"));
        intent.putExtra("app_permission_url", jSONObject.optString("permission_url"));
        com.tencent.mm.plugin.appbrand.page.p5 p5VarL0 = t8Var.l0();
        if (p5VarL0 != null) {
            intent.putExtra("page_url", p5VarL0.e1());
            bundle = null;
        } else {
            bundle = null;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAddNativeDownloadTask", "getCurrentPageView is null", null);
        }
        intent.putExtra("page_scene", 1);
        oq4.l.j(context, "webview", ".ui.tools.WebViewDownloadUI", intent, bundle);
        JsApiAddNativeDownloadTask$AddNativeDownloadTaskTask jsApiAddNativeDownloadTask$AddNativeDownloadTaskTask = new JsApiAddNativeDownloadTask$AddNativeDownloadTaskTask();
        jsApiAddNativeDownloadTask$AddNativeDownloadTaskTask.f74081i = new v2(this, jsApiAddNativeDownloadTask$AddNativeDownloadTaskTask, t8Var, i16);
        jsApiAddNativeDownloadTask$AddNativeDownloadTaskTask.d();
    }
}
