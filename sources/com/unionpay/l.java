package com.unionpay;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class l implements a0 {

    /* renamed from: a */
    public final /* synthetic */ UPPayWapActivity f204688a;

    public l(UPPayWapActivity uPPayWapActivity) {
        this.f204688a = uPPayWapActivity;
    }

    @Override // com.unionpay.a0
    public final void a(String str, b0 b0Var) throws JSONException {
        UPPayWapActivity uPPayWapActivity = this.f204688a;
        try {
            uPPayWapActivity.f204663n = b0Var;
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
            String string2 = jSONObject.getString("type");
            String strOptString = jSONObject.optString("openParams");
            String strOptString2 = jSONObject.optString("tn");
            if ("0".equals(string2)) {
                if (TextUtils.isEmpty(string) || TextUtils.isEmpty(strOptString2)) {
                    if (b0Var != null) {
                        ((y) b0Var).a(UPPayWapActivity.E6("1", "Parameter error", null));
                        return;
                    }
                    return;
                }
                Intent intent = new Intent();
                intent.setClassName(string, "com.unionpay.uppay.PayActivity");
                intent.putExtra("paydata", strOptString2);
                int i16 = UPPayWapActivity.f204655o;
                intent.putExtra("ex_mode", uPPayWapActivity.f204660h);
                uPPayWapActivity.startActivityForResult(intent, 1);
                return;
            }
            if (!"2".equals(string2)) {
                if (b0Var != null) {
                    ((y) b0Var).a(UPPayWapActivity.E6("1", "Parameter error", null));
                    return;
                }
                return;
            }
            if (TextUtils.isEmpty(strOptString)) {
                if (b0Var != null) {
                    ((y) b0Var).a(UPPayWapActivity.E6("1", "Parameter error", null));
                    return;
                }
                return;
            }
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setData(Uri.parse(strOptString));
            if (!TextUtils.isEmpty(string)) {
                intent2.setPackage(string);
            }
            uPPayWapActivity.startActivityForResult(intent2, 1);
        } catch (Exception e16) {
            if (b0Var != null) {
                ((y) b0Var).a(UPPayWapActivity.E6("1", e16.getMessage(), null));
            }
        }
    }
}
