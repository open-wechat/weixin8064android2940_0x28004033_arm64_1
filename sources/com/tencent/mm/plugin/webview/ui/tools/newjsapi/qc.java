package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.app.Activity;
import com.tencent.mm.ui.widget.picker.CustomOptionPickNew;
import java.util.HashMap;
import org.json.JSONArray;

/* loaded from: classes6.dex */
public final class qc extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final qc f176352d = new qc();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        String[] strArr;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        boolean z16 = env.f247396a instanceof Activity;
        gj4.g gVar = env.f247399d;
        if (!z16 || !(gVar instanceof gj4.m)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiUpdateMultiPickerView", "context error!", null);
            gVar.c(msg.f247558c, msg.f247564i + ":fail, context error", null);
            return false;
        }
        kotlin.jvm.internal.o.e(gVar, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.jsapi.JsApiHandler");
        com.tencent.mm.ui.widget.picker.b0 b0Var = ((gj4.m) gVar).f247448z.f247340a;
        if (b0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiUpdateMultiPickerView", "picker is null", null);
            gVar.c(msg.f247558c, msg.f247564i + ":fail, picker view is null, please showMultiPicker firstly!", null);
            return false;
        }
        if (!b0Var.A) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiUpdateMultiPickerView", "picker.isDisableLink = false", null);
            gVar.c(msg.f247558c, msg.f247564i + ":fail, update mod is not support for link", null);
            return false;
        }
        int iD1 = com.tencent.mm.sdk.platformtools.x8.D1(String.valueOf(((HashMap) msg.f247333a).get("column")), 0);
        Object obj = ((HashMap) msg.f247333a).get("array");
        int iD12 = com.tencent.mm.sdk.platformtools.x8.D1(String.valueOf(((HashMap) msg.f247333a).get("current")), 0);
        if (obj != null) {
            try {
                JSONArray jSONArray = new JSONArray(obj.toString());
                int length = jSONArray.length();
                strArr = new String[length];
                for (int i16 = 0; i16 < length; i16++) {
                    strArr[i16] = jSONArray.get(i16);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiUpdateMultiPickerView", e16.getMessage(), null);
                gVar.c(msg.f247558c, msg.f247564i + ":fail, json parse error", null);
                return false;
            }
        } else {
            strArr = 0;
        }
        if (iD1 == 0) {
            CustomOptionPickNew customOptionPickNew = b0Var.f198847q;
            if (customOptionPickNew != null) {
                customOptionPickNew.setOptionsArray(strArr);
            }
            CustomOptionPickNew customOptionPickNew2 = b0Var.f198847q;
            if (customOptionPickNew2 != null) {
                customOptionPickNew2.setValue(iD12);
                b0Var.f198847q.c(iD12);
            }
        } else if (iD1 == 1) {
            CustomOptionPickNew customOptionPickNew3 = b0Var.f198848r;
            if (customOptionPickNew3 != null) {
                customOptionPickNew3.setOptionsArray(strArr);
            }
            CustomOptionPickNew customOptionPickNew4 = b0Var.f198848r;
            if (customOptionPickNew4 != null) {
                customOptionPickNew4.setValue(iD12);
                b0Var.f198848r.c(iD12);
            }
        } else if (iD1 != 2) {
            gVar.c(msg.f247558c, msg.f247564i + ":fail, index error", null);
        } else {
            if (!b0Var.f()) {
                gVar.c(msg.f247558c, msg.f247564i + ":fail, index error", null);
                return false;
            }
            CustomOptionPickNew customOptionPickNew5 = b0Var.f198849s;
            if (customOptionPickNew5 != null) {
                customOptionPickNew5.setOptionsArray(strArr);
            }
            CustomOptionPickNew customOptionPickNew6 = b0Var.f198849s;
            if (customOptionPickNew6 != null) {
                customOptionPickNew6.setValue(iD12);
                b0Var.f198849s.c(iD12);
            }
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 449;
    }

    @Override // gj4.q2
    public String c() {
        return "updateMultiPickerView";
    }
}
