package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.wcdb.FileUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;

/* loaded from: classes6.dex */
public final class tb extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final tb f176412d = new tb();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Context context = env.f247396a;
        boolean z16 = context instanceof Activity;
        gj4.g gVar = env.f247399d;
        if (!z16 || !(gVar instanceof gj4.m)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShowMultiPickerView", "context error!", null);
            gVar.c(msg.f247558c, msg.f247564i + ":fail, context error", null);
            return false;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object obj = ((HashMap) msg.f247333a).get("array");
        Object obj2 = ((HashMap) msg.f247333a).get("current");
        Object obj3 = ((HashMap) msg.f247333a).get("headerText");
        String str = obj3 instanceof String ? (String) obj3 : null;
        if (obj2 != null) {
            try {
                JSONArray jSONArray = new JSONArray(obj2.toString());
                int length = jSONArray.length();
                Integer[] numArr = new Integer[length];
                for (int i16 = 0; i16 < length; i16++) {
                    numArr[i16] = jSONArray.get(i16);
                }
                arrayList3 = (ArrayList) ph5.z.u0(numArr);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShowMultiPickerView", e16.getMessage(), null);
                gVar.c(msg.f247558c, msg.f247564i + ":fail, json parse error", null);
                return false;
            }
        }
        ArrayList arrayList4 = arrayList3;
        if (obj != null) {
            arrayList2 = new ArrayList();
            JSONArray jSONArray2 = new JSONArray(obj.toString());
            int length2 = jSONArray2.length();
            for (int i17 = 0; i17 < length2; i17++) {
                JSONArray jSONArrayOptJSONArray = jSONArray2.optJSONArray(i17);
                kotlin.jvm.internal.o.f(jSONArrayOptJSONArray, "optJSONArray(...)");
                int length3 = jSONArrayOptJSONArray.length();
                String[] strArr = new String[length3];
                for (int i18 = 0; i18 < length3; i18++) {
                    strArr[i18] = jSONArrayOptJSONArray.get(i18);
                }
                arrayList2.add((ArrayList) ph5.z.x0(strArr));
            }
        }
        if (arrayList2.size() < 2 || arrayList2.size() > 3) {
            gVar.c(msg.f247558c, msg.f247564i + ":fail, array size error!", null);
            return false;
        }
        Object obj4 = arrayList2.get(0);
        kotlin.jvm.internal.o.f(obj4, "get(...)");
        ArrayList arrayList5 = (ArrayList) obj4;
        ArrayList arrayList6 = new ArrayList();
        int size = ((ArrayList) arrayList2.get(0)).size();
        for (int i19 = 0; i19 < size; i19++) {
            arrayList6.add(arrayList2.get(1));
        }
        if (arrayList2.size() == 3) {
            ArrayList arrayList7 = new ArrayList();
            int size2 = ((ArrayList) arrayList2.get(0)).size() * ((ArrayList) arrayList2.get(1)).size();
            for (int i26 = 0; i26 < size2; i26++) {
                arrayList7.add(arrayList2.get(2));
            }
            arrayList = arrayList7;
        } else {
            arrayList = null;
        }
        com.tencent.mm.ui.widget.picker.b0 b0Var = new com.tencent.mm.ui.widget.picker.b0(context, arrayList5, arrayList6, arrayList, true);
        kotlin.jvm.internal.o.e(gVar, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.jsapi.JsApiHandler");
        ((gj4.m) gVar).f247448z.f247340a = b0Var;
        b0Var.B = new qb(env);
        b0Var.C = new rb(env);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bmm, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        TextView textView = (TextView) viewInflate.findViewById(R.id.hp9);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.hp8);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(str);
            if (com.tencent.mm.sdk.platformtools.x8.K0(null)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText((CharSequence) null);
            }
            b0Var.g(viewInflate);
        }
        try {
            if (b0Var.f()) {
                Object obj5 = arrayList4.get(0);
                kotlin.jvm.internal.o.f(obj5, "get(...)");
                int iIntValue = ((Number) obj5).intValue();
                Object obj6 = arrayList4.get(1);
                kotlin.jvm.internal.o.f(obj6, "get(...)");
                int iIntValue2 = ((Number) obj6).intValue();
                Object obj7 = arrayList4.get(2);
                kotlin.jvm.internal.o.f(obj7, "get(...)");
                b0Var.k(iIntValue, iIntValue2, ((Number) obj7).intValue());
            } else {
                Object obj8 = arrayList4.get(0);
                kotlin.jvm.internal.o.f(obj8, "get(...)");
                int iIntValue3 = ((Number) obj8).intValue();
                Object obj9 = arrayList4.get(1);
                kotlin.jvm.internal.o.f(obj9, "get(...)");
                b0Var.j(iIntValue3, ((Number) obj9).intValue());
            }
            b0Var.f198851u = new sb(b0Var, env, msg);
            b0Var.l();
            return true;
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShowMultiPickerView", e17.getMessage(), null);
            gVar.c(msg.f247558c, msg.f247564i + ":fail, index error", null);
            return false;
        }
    }

    @Override // gj4.q2
    public int b() {
        return FileUtils.S_IRWXU;
    }

    @Override // gj4.q2
    public String c() {
        return "showMultiPickerView";
    }
}
