package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ea extends jj4.a implements com.tencent.mm.ui.v9 {

    /* renamed from: d, reason: collision with root package name */
    public static final ea f175955d = new ea();

    /* renamed from: e, reason: collision with root package name */
    public static WeakReference f175956e;

    /* renamed from: f, reason: collision with root package name */
    public static gj4.y2 f175957f;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) throws JSONException {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestSubscribeMessage", com.tencent.mm.plugin.appbrand.jsapi.msgsubscription.s.NAME, null);
        f175956e = new WeakReference(env);
        f175957f = msg;
        String str = (String) ((HashMap) msg.f247333a).get("appId");
        String str2 = (String) ((HashMap) msg.f247333a).get("extInfo");
        String str3 = (String) ((HashMap) msg.f247333a).get("templateIdList");
        ArrayList arrayList = new ArrayList();
        if (str3 != null) {
            JSONArray jSONArray = new JSONArray(str3);
            int length = jSONArray.length();
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    break;
                }
                Object obj = jSONArray.get(i16);
                if (!(obj instanceof String)) {
                    f175955d.e(msg, CodecError.CONFIG_SURFACE_NOT_VALID, ":fail templateId invalid", null);
                    break;
                }
                arrayList.add(obj);
                i16++;
            }
        }
        if (arrayList.isEmpty()) {
            e(msg, 10001, ":fail templateIdList empty", null);
        } else {
            Context context = env.f247396a;
            if (context instanceof MMActivity) {
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                ((MMActivity) context).mmSetOnActivityResultCallback(this);
            }
            Bundle bundle = new Bundle();
            bundle.putString("key_extra_info", str2);
            bundle.putBoolean("key_need_result", true);
            bundle.putStringArrayList("key_template_id_list", arrayList);
            mw0.i iVar = (mw0.i) ((oh5.n) ((p50.h) ((q50.e) bv4.n0.c(q50.e.class))).f324416d).getValue();
            if (iVar != null) {
                Context context2 = env.f247396a;
                if (str == null) {
                    str = "";
                }
                iVar.g(context2, 2, 213, str, bundle);
            }
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return gd.d.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return com.tencent.mm.plugin.appbrand.jsapi.msgsubscription.s.NAME;
    }

    public final void e(gj4.y2 y2Var, int i16, String str, Map map) {
        gj4.j jVar;
        gj4.g gVar;
        if (y2Var == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("err_code", Integer.valueOf(i16));
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        if (i16 == 0) {
            if (!(str.length() > 0)) {
                str = "ok";
            }
        } else {
            if (!(str.length() > 0)) {
                str = "unknown error";
            }
        }
        WeakReference weakReference = f175956e;
        if (weakReference != null && (jVar = (gj4.j) weakReference.get()) != null && (gVar = jVar.f247399d) != null) {
            gVar.c(y2Var.f247558c, y2Var.f247564i + ':' + str, linkedHashMap);
        }
        f175956e = null;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) throws JSONException {
        if (intent == null || i16 != 213) {
            return;
        }
        ArrayList<SubscribeMsgTmpItem> parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_result_data");
        int intExtra = intent.getIntExtra("key_result_err_code", -1);
        String stringExtra = intent.getStringExtra("key_result_err_msg");
        if (stringExtra == null) {
            stringExtra = "unknown error";
        }
        String stringExtra2 = intent.getStringExtra("key_result_ext_data");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        Object[] objArr = new Object[4];
        objArr[0] = Integer.valueOf(intExtra);
        objArr[1] = stringExtra;
        objArr[2] = parcelableArrayListExtra != null ? Integer.valueOf(parcelableArrayListExtra.size()) : null;
        objArr[3] = stringExtra2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestSubscribeMessage", "requestSubscribeMessage onActivityResult errCode: %s, errMsg: %s, template size: %s, extData: %s", objArr);
        JSONObject jSONObject = new JSONObject();
        if (parcelableArrayListExtra != null) {
            for (SubscribeMsgTmpItem subscribeMsgTmpItem : parcelableArrayListExtra) {
                String str = subscribeMsgTmpItem.f67683f;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("status", subscribeMsgTmpItem.f67691q);
                jSONObject.put(str, jSONObject2.toString());
            }
        }
        HashMap map = new HashMap();
        map.put("templatesDetail", jSONObject.toString());
        map.put("ext_info", stringExtra2);
        e(f175957f, intExtra, stringExtra, map);
    }
}
