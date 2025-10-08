package com.tencent.mm.plugin.appbrand.jsapi.scanner;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.service.c0;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class p extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 148;
    public static final String NAME = "scanCode";

    /* renamed from: g, reason: collision with root package name */
    public static volatile boolean f78069g;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        int[] iArr;
        c0 c0Var = (c0) lVar;
        if (f78069g) {
            c0Var.a(i16, o("cancel"));
            return;
        }
        f78069g = true;
        Activity activityP0 = c0Var.p0();
        if (activityP0 == null) {
            c0Var.a(i16, o("fail:internal error invalid android context"));
            return;
        }
        ue.h.a(activityP0).f(new m(this, c0Var, i16));
        Intent intent = new Intent();
        intent.putExtra("BaseScanUI_select_scan_mode", 1);
        intent.putExtra("key_show_scan_tips", false);
        intent.putExtra("BaseScanUI_only_scan_qrcode_with_zbar", true);
        intent.putExtra("key_set_result_after_scan", true);
        intent.putExtra("key_is_hide_right_btn", jSONObject.optBoolean("onlyFromCamera", false));
        intent.putExtra("key_for_jsapi_use", true);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("scanType");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            iArr = new int[]{2, 1, 3};
        } else {
            iArr = new int[jSONArrayOptJSONArray.length()];
            for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
                String strOptString = jSONArrayOptJSONArray.optString(i17);
                strOptString.getClass();
                switch (strOptString) {
                    case "pdf417":
                        iArr[i17] = 4;
                        break;
                    case "qrCode":
                        iArr[i17] = 2;
                        break;
                    case "wxCode":
                        iArr[i17] = 3;
                        break;
                    case "barCode":
                        iArr[i17] = 1;
                        break;
                    case "datamatrix":
                        iArr[i17] = 5;
                        break;
                }
            }
        }
        intent.putExtra("key_support_scan_code_type", iArr);
        intent.putExtra("key_enable_multi_code", true);
        intent.putExtra("key_scan_report_enter_scene", 9);
        oq4.l.o(activityP0, "scanner", ".ui.BaseScanUI", intent, hashCode() & 65535, false);
    }
}
