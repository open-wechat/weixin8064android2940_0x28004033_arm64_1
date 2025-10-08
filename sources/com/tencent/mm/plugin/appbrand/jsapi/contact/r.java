package com.tencent.mm.plugin.appbrand.jsapi.contact;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.rc;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import wq4.ay4;

/* loaded from: classes.dex */
public final class r implements rc {

    /* renamed from: a */
    public final /* synthetic */ HashMap f75883a;

    /* renamed from: b */
    public final /* synthetic */ t8 f75884b;

    /* renamed from: c */
    public final /* synthetic */ int f75885c;

    /* renamed from: d */
    public final /* synthetic */ s f75886d;

    public r(HashMap map, t8 t8Var, int i16, s sVar) {
        this.f75883a = map;
        this.f75884b = t8Var;
        this.f75885c = i16;
        this.f75886d = sVar;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        byte[] byteArrayExtra;
        int i17 = i16 == -1 ? 0 : -1;
        Integer numValueOf = Integer.valueOf(i17);
        HashMap map = this.f75883a;
        map.put("errCode", numValueOf);
        map.put("action", Integer.valueOf(i17));
        ay4 ay4Var = new ay4();
        if (intent != null && (byteArrayExtra = intent.getByteArrayExtra("KSelectUserList")) != null) {
            try {
                ay4Var.parseFrom(byteArrayExtra);
            } catch (Throwable unused) {
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.f323081a.d(jSONObject, "datalist", ay4Var.f395168d, false);
        } catch (Exception unused2) {
        }
        m2.j("MicroMsg.JsApiMultiChooseWeChatChatroom", "contactListJson: " + jSONObject, null);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("datalist");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        map.put("datalist", jSONArrayOptJSONArray);
        s sVar = this.f75886d;
        int i18 = this.f75885c;
        t8 t8Var = this.f75884b;
        if (i17 == 0) {
            t8Var.a(i18, sVar.r("ok", map));
        } else {
            t8Var.a(i18, sVar.r("fail", map));
        }
    }
}
