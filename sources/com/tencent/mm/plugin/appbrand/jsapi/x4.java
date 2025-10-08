package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Intent;
import android.text.TextUtils;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class x4 implements ue.k {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f78983a;

    /* renamed from: b */
    public final /* synthetic */ int f78984b;

    /* renamed from: c */
    public final /* synthetic */ y4 f78985c;

    public x4(y4 y4Var, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16) {
        this.f78985c = y4Var;
        this.f78983a = c0Var;
        this.f78984b = i16;
    }

    @Override // ue.k
    public void onResult(int i16, Intent intent) {
        y4 y4Var = this.f78985c;
        int i17 = this.f78984b;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f78983a;
        if (i16 != -1) {
            c0Var.a(i17, y4Var.o("fail"));
        }
        String stringExtra = intent.getStringExtra("k_select_group");
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(stringExtra)) {
            c0Var.a(i17, y4Var.o("cancel"));
            return;
        }
        stringExtra.getClass();
        switch (stringExtra) {
            case "invisible":
            case "visible":
                String stringExtra2 = intent.getStringExtra("Klabel_name_list");
                String stringExtra3 = intent.getStringExtra("Kother_user_name_list");
                map.put("group", stringExtra);
                try {
                    if (!TextUtils.isEmpty(stringExtra2)) {
                        map.put("labels", new JSONObject(stringExtra2));
                    }
                    if (!TextUtils.isEmpty(stringExtra3)) {
                        map.put("userList", new JSONArray(stringExtra3));
                    }
                    c0Var.a(i17, y4Var.r("ok", map));
                    break;
                } catch (JSONException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiChooseShareGroup", e16, "", new Object[0]);
                    c0Var.a(i17, y4Var.o("cancel"));
                    return;
                }
            case "public":
            case "private":
                map.put("group", stringExtra);
                c0Var.a(i17, y4Var.r("ok", map));
                break;
            default:
                c0Var.a(i17, y4Var.o("cancel"));
                break;
        }
    }
}
