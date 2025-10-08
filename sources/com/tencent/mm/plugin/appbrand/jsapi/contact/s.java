package com.tencent.mm.plugin.appbrand.jsapi.contact;

import android.app.Activity;
import android.content.Intent;
import c90.v0;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import d35.j4;
import d35.l2;
import d35.l3;
import d35.w2;
import d90.g1;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class s extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1156;
    public static final String NAME = "chooseMultiWechatChatroom";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject data, int i16) {
        t8 service = (t8) lVar;
        kotlin.jvm.internal.o.g(service, "service");
        kotlin.jvm.internal.o.g(data, "data");
        this.f76531e = false;
        Activity activityP0 = service.p0();
        if (activityP0 == null) {
            m2.e("MicroMsg.JsApiMultiChooseWeChatChatroom", "MultiChooseWeChatChatroom context is null, appId is %s", service.getAppId());
            service.a(i16, o("fail:internal error invalid android context"));
        } else {
            m2.j("MicroMsg.JsApiMultiChooseWeChatChatroom", "MultiChooseWeChatChatroom appId:%s", service.getAppId());
            JSONObject jSONObjectOptJSONObject = data.optJSONObject("params");
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("tipWord");
                String strOptString2 = jSONObjectOptJSONObject.optString("choiseSessionWord");
                String strOptString3 = jSONObjectOptJSONObject.optString("chatroomSessionWord");
                String strOptString4 = jSONObjectOptJSONObject.optString("rightButtonWord");
                String strOptString5 = jSONObjectOptJSONObject.optString("rightButtonLightFontColor");
                String strOptString6 = jSONObjectOptJSONObject.optString("rightButtonDarkFontColor");
                String strOptString7 = jSONObjectOptJSONObject.optString("rightButtonLightColor");
                String strOptString8 = jSONObjectOptJSONObject.optString("rightButtonDarkColor");
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("selectedUserNameList");
                boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("canSelectOpenIM");
                ArrayList arrayList = new ArrayList();
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0 && jSONArrayOptJSONArray.length() > 0) {
                    int length = jSONArrayOptJSONArray.length();
                    int i17 = 0;
                    while (i17 < length) {
                        int i18 = length;
                        String strOptString9 = jSONArrayOptJSONArray.optString(i17);
                        kotlin.jvm.internal.o.f(strOptString9, "optString(...)");
                        arrayList.add(strOptString9);
                        i17++;
                        length = i18;
                        jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                    }
                }
                int iOptInt = jSONObjectOptJSONObject.optInt("maxCount");
                String strOptString10 = jSONObjectOptJSONObject.optString("countExceedTipWord");
                boolean zOptBoolean2 = jSONObjectOptJSONObject.optBoolean("forceLightMode", false);
                ((v0) ((g1) bv4.n0.c(g1.class))).getClass();
                Intent intent = new Intent();
                intent.putExtra("key_tipWord", strOptString);
                intent.putExtra("key_choiseSessionWord", strOptString2);
                intent.putExtra("key_chatroomSessionWord", strOptString3);
                intent.putExtra("key_rightButtonWord", strOptString4);
                intent.putExtra("key_rightButtonLightFontColor", strOptString5);
                intent.putExtra("key_rightButtonDarkFontColor", strOptString6);
                intent.putExtra("key_rightButtonLightColor", strOptString7);
                intent.putExtra("key_rightButtonDarkColor", strOptString8);
                intent.putExtra("key_forceLightMode", zOptBoolean2);
                intent.putExtra("key_canSelectOpenIM", zOptBoolean);
                intent.putExtra("showLabelWhenSearch", false);
                intent.putExtra("showContactScrollbar", false);
                intent.putExtra("max_limit_num", iOptInt);
                intent.putExtra("too_many_member_tip_string", strOptString10);
                intent.putExtra("list_attr", 64);
                intent.putExtra("chatroomlist", ph5.n0.e0(ph5.p0.f327427d, ",", null, null, 0, null, null, 62, null));
                intent.putExtra("already_select_contact", ph5.n0.e0(arrayList, ",", null, null, 0, null, null, 62, null));
                intent.putExtra("openMenuStyle", 1);
                d05.j0.a(intent, j35.n0.class);
                d05.j0.a(intent, j35.f.class);
                d05.j0.a(intent, j35.d0.class);
                d05.j0.a(intent, j35.t.class);
                d05.j0.a(intent, j4.class);
                d05.j0.a(intent, j35.c.class);
                d05.j0.a(intent, l3.class);
                d05.j0.a(intent, w2.class);
                d05.j0.a(intent, l2.class);
                HashMap map = new HashMap(1);
                j15.c cVar = new j15.c();
                cVar.f276078a.f276079a = activityP0;
                cVar.d(intent);
                cVar.a("com.tencent.mm.ui.mvvm.MvvmContactListUI");
                cVar.h(new r(map, service, i16, this));
                return;
            }
            m2.e("MicroMsg.JsApiMultiChooseWeChatChatroom", "chooseMultiWechatChatroom fail, jsonObject is null", null);
            service.a(i16, o("fail:invalid data"));
        }
    }
}
