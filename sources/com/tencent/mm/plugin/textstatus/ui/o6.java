package com.tencent.mm.plugin.textstatus.ui;

import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class o6 implements yr.a4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f164214a;

    public o6(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) {
        this.f164214a = textStatusDoWhatActivityV2;
    }

    @Override // yr.a4
    public void a(String str, String str2) {
        l5 l5Var = TextStatusDoWhatActivityV2.f163595w1;
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = this.f164214a;
        textStatusDoWhatActivityV2.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusDoWhatActivityV2", "handleAppBrandEmojiPanelDataCallBack: data:%s", str2);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str2).optJSONObject("data");
            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("iconId") : null;
            if (strOptString == null) {
                strOptString = "";
            }
            int iOptInt = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("isfred") : 0;
            textStatusDoWhatActivityV2.T = 1 == (jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("is_rcmd") : 0);
            textStatusDoWhatActivityV2.P = strOptString;
            textStatusDoWhatActivityV2.runOnUiThread(new v5(textStatusDoWhatActivityV2, strOptString));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusDoWhatActivityV2", "handleAppBrandEmojiPanelDataCallBack() called :" + textStatusDoWhatActivityV2.P + ", recentUse=" + iOptInt + ", isRecommend=" + textStatusDoWhatActivityV2.T, null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TextStatus.TextStatusDoWhatActivityV2", "handleAppBrandEmojiPanelDataCallBack: e:%s data:%s", e16, str2);
        }
    }
}
