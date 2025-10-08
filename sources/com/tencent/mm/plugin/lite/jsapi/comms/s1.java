package com.tencent.mm.plugin.lite.jsapi.comms;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.lite.ui.WxaLiteAppApiProxyUI;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/s1;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class s1 extends com.tencent.mm.plugin.lite.api.p {

    /* renamed from: g, reason: collision with root package name */
    public final int f135165g = 1;

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        Activity activity;
        if (jSONObject != null) {
            String string = jSONObject.getString(WxaLiteAppInfo.KEY_PAGE);
            if (string.equals("CutsomEmoticonManagerPage")) {
                Intent intent = new Intent();
                intent.setClassName(c(), "com.tencent.mm.plugin.emoji.ui.EmojiCustomUI");
                intent.putExtra("key_emoji_panel_type", 0);
                intent.putExtra("key_from_settings_mine", true);
                Context contextC = c();
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(contextC, arrayList.toArray(), "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiEmoticonStorePersonalCenterPageRouter", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                contextC.startActivity((Intent) arrayList.get(0));
                ie0.a.f(contextC, "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiEmoticonStorePersonalCenterPageRouter", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                Context contextC2 = c();
                activity = contextC2 instanceof Activity ? (Activity) contextC2 : null;
                if (activity != null) {
                    activity.overridePendingTransition(R.anim.f34733ea, R.anim.f34574q);
                }
                this.f134946e.d();
                return;
            }
            boolean zEquals = string.equals("CutsomEmoticonManagerSelfiePage");
            int i16 = this.f135165g;
            if (zEquals) {
                Intent intent2 = new Intent();
                intent2.setClassName(c(), "com.tencent.mm.plugin.emoji.ui.EmojiCustomUI");
                intent2.putExtra("key_emoji_panel_type", i16);
                intent2.putExtra("key_from_settings_mine", true);
                Context contextC3 = c();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent2);
                Collections.reverse(arrayList2);
                ie0.a.d(contextC3, arrayList2.toArray(), "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiEmoticonStorePersonalCenterPageRouter", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                contextC3.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(contextC3, "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiEmoticonStorePersonalCenterPageRouter", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                Context contextC4 = c();
                activity = contextC4 instanceof Activity ? (Activity) contextC4 : null;
                if (activity != null) {
                    activity.overridePendingTransition(R.anim.f34733ea, R.anim.f34574q);
                }
                this.f134946e.d();
                return;
            }
            if (string.equals("EmoticonProductListManagerPage")) {
                Intent intent3 = new Intent();
                intent3.setClassName(c(), "com.tencent.mm.plugin.emoji.ui.EmoticonNewPersonCenterManagerActivity");
                intent3.putExtra("key_emoji_panel_type", i16);
                intent3.putExtra("key_from_settings_mine", true);
                Context contextC5 = c();
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(intent3);
                Collections.reverse(arrayList3);
                ie0.a.d(contextC5, arrayList3.toArray(), "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiEmoticonStorePersonalCenterPageRouter", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                contextC5.startActivity((Intent) arrayList3.get(0));
                ie0.a.f(contextC5, "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiEmoticonStorePersonalCenterPageRouter", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                Context contextC6 = c();
                activity = contextC6 instanceof Activity ? (Activity) contextC6 : null;
                if (activity != null) {
                    activity.overridePendingTransition(R.anim.f34733ea, R.anim.f34574q);
                }
                this.f134946e.d();
                return;
            }
            if (string.equals("EmoticonPrivacySettingPage")) {
                Intent intent4 = new Intent();
                intent4.setClassName(c(), "com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2SingleProductDialogUI");
                Context contextC7 = c();
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(intent4);
                Collections.reverse(arrayList4);
                ie0.a.d(contextC7, arrayList4.toArray(), "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiEmoticonStorePersonalCenterPageRouter", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                contextC7.startActivity((Intent) arrayList4.get(0));
                ie0.a.f(contextC7, "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiEmoticonStorePersonalCenterPageRouter", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                Context contextC8 = c();
                activity = contextC8 instanceof Activity ? (Activity) contextC8 : null;
                if (activity != null) {
                    activity.overridePendingTransition(R.anim.f34733ea, R.anim.f34574q);
                }
                this.f134946e.d();
                return;
            }
            if (!string.equals("EmoticonEditPage")) {
                this.f134946e.a();
                return;
            }
            Intent intent5 = new Intent();
            intent5.setClass(c(), WxaLiteAppApiProxyUI.class);
            intent5.putExtra("proxyui_action_code_key", 19);
            int i17 = vz2.j.M + 1;
            vz2.j.M = i17;
            vz2.j.N.put(Integer.valueOf(i17), this);
            intent5.putExtra("callback_id", vz2.j.M);
            Context contextC9 = c();
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(intent5);
            Collections.reverse(arrayList5);
            ie0.a.d(contextC9, arrayList5.toArray(), "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiEmoticonStorePersonalCenterPageRouter", "chooseMediaFromAlbum", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            contextC9.startActivity((Intent) arrayList5.get(0));
            ie0.a.f(contextC9, "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiEmoticonStorePersonalCenterPageRouter", "chooseMediaFromAlbum", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            Context contextC10 = c();
            activity = contextC10 instanceof Activity ? (Activity) contextC10 : null;
            if (activity != null) {
                activity.overridePendingTransition(R.anim.f34733ea, R.anim.f34574q);
            }
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public void s(int i16, int i17, Intent intent) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiEmoticonStorePersonalCenterPageRouter", "onPostEmoticonCompleted", null);
        try {
            if (intent == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiEmoticonStorePersonalCenterPageRouter", "callback data is null", null);
                this.f134946e.a();
                return;
            }
            String stringExtra = intent.getStringExtra(ConstantsKinda.INTENT_LITEAPP_PATH);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiEmoticonStorePersonalCenterPageRouter", "onPostEmoticonCompleted path " + stringExtra, null);
            if (!TextUtils.isEmpty(stringExtra)) {
                this.f134946e.f(y(stringExtra), false);
                return;
            }
            String stringExtra2 = intent.getStringExtra("md5");
            if (TextUtils.isEmpty(stringExtra2)) {
                this.f134946e.a();
            } else {
                this.f134946e.f(y(((EmojiInfo) ((com.tencent.mm.feature.emoji.q0) ((com.tencent.mm.feature.emoji.api.z5) bv4.n0.c(com.tencent.mm.feature.emoji.api.z5.class))).ga(stringExtra2)).b0()), false);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiEmoticonStorePersonalCenterPageRouter", "callback error:" + e16.getMessage(), null);
            this.f134946e.a();
        }
    }

    public final JSONObject y(String str) throws JSONException {
        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
        qc.c cVar = this.f134946e;
        String str2 = cVar.f335424b;
        long j16 = cVar.f335423a;
        ((com.tencent.mm.feature.lite.i) g0Var).getClass();
        String strGenerateLiteAppLocalId = LiteAppCenter.generateLiteAppLocalId(j16, str2, str);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(ConstantsKinda.INTENT_LITEAPP_PATH, strGenerateLiteAppLocalId);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("imageInfoList", jSONArray);
        return jSONObject2;
    }
}
