package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.v9;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class j implements v9 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f78261d;

    /* renamed from: e */
    public final /* synthetic */ int f78262e;

    /* renamed from: f */
    public final /* synthetic */ q f78263f;

    /* renamed from: g */
    public final /* synthetic */ y f78264g;

    public j(y yVar, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16, q qVar) {
        this.f78264g = yVar;
        this.f78261d = c0Var;
        this.f78262e = i16;
        this.f78263f = qVar;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) throws JSONException {
        y yVar = this.f78264g;
        if (i16 != yVar.f78432g) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareAppMessageBase", "requestCode(%d) not corrected.", Integer.valueOf(i16));
            return;
        }
        String stringExtra = intent == null ? null : intent.getStringExtra("Select_Conv_User");
        boolean z16 = intent != null && intent.getBooleanExtra("KSendGroupToDo", false);
        int intExtra = intent == null ? 0 : intent.getIntExtra("KShowTodoIntroduceView", 0);
        int i18 = this.f78262e;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f78261d;
        q qVar = this.f78263f;
        if (i17 != -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareAppMessageBase", "resultCode is not RESULT_OK(%d)", Integer.valueOf(i17));
            boolean z17 = intent != null && intent.getBooleanExtra("finish_by_forward_to_wework", false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareAppMessageBase", "mmOnActivityResult, finishByForwardToWeWork: %b", Boolean.valueOf(z17));
            if (z17) {
                String str = TextUtils.isEmpty(null) ? "ok" : null;
                if (str == null) {
                    str = "";
                }
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("errno", 0);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                }
                c0Var.a(i18, yVar.u(str, jSONObject));
                return;
            }
            yVar.J(qVar, i17);
            String str3 = TextUtils.isEmpty(null) ? "cancel" : null;
            String str4 = str3 == null ? "" : str3;
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 1);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            c0Var.a(i18, yVar.u(str4, jSONObject2));
            String str6 = qVar.f78341w;
            String str7 = qVar.f78321c.f258266d;
            yVar.getClass();
            com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new JsApiShareAppMessageBase$ShareDialogTodoReportData(stringExtra, str6, str7, z16 ? 1 : 0, intExtra, 1), r.class);
            return;
        }
        if (stringExtra == null || stringExtra.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShareAppMessageBase", "mmOnActivityResult fail, toUser is null", null);
            yVar.I(qVar);
            c0Var.a(i18, yVar.o("fail:selected user is nil"));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareAppMessageBase", "result success toUser : %s ", stringExtra);
        String stringExtra2 = intent.getStringExtra("custom_send_text");
        String str8 = qVar.f78341w;
        String str9 = qVar.f78321c.f258266d;
        yVar.getClass();
        com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new JsApiShareAppMessageBase$ShareDialogTodoReportData(stringExtra, str8, str9, z16 ? 1 : 0, intExtra, 2), r.class);
        com.tencent.mm.plugin.appbrand.service.c0 c0Var2 = this.f78261d;
        int i19 = this.f78262e;
        q qVar2 = this.f78263f;
        SendAppMessageTask sendAppMessageTask = new SendAppMessageTask();
        String str10 = stringExtra;
        yVar.G(sendAppMessageTask, stringExtra, stringExtra2, z16, c0Var2, qVar2);
        if (qVar2.f78322d) {
            sendAppMessageTask.C1 = new n(yVar, sendAppMessageTask, c0Var2, i19, qVar2, str10);
            sendAppMessageTask.d();
        } else {
            sendAppMessageTask.d();
            c0Var2.a(i19, yVar.r("ok", yVar.H(qVar2, sendAppMessageTask, str10)));
            yVar.K(false, qVar2, str10);
        }
        Activity activity = qVar2.f78319a;
        if (activity != null) {
            tw4.e1.S(activity, activity.getResources().getString(R.string.j_));
        }
    }
}
