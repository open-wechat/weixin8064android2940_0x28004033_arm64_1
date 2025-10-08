package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import org.json.JSONArray;

/* loaded from: classes.dex */
public final class ec extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final ec f175959d = new ec();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str = (String) msg.f247333a.get("array");
        boolean z16 = str == null || wk5.n0.K(str);
        gj4.g gVar = env.f247399d;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowPickerView", "showPickerView array is null", null);
            gVar.c(msg.f247558c, msg.f247564i + ":fail", null);
            return false;
        }
        Context context = env.f247396a;
        if (context == null || !(context instanceof Activity)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShowPickerView", "context error!", null);
            gVar.c(msg.f247558c, msg.f247564i + ":fail, context error", null);
            return false;
        }
        try {
            int iO = com.tencent.mm.sdk.platformtools.x8.O((String) msg.f247333a.get("current"), 0);
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() <= 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowPickerView", "showPickerView as selector, empty range", null);
                gVar.c(msg.f247558c, msg.f247564i + "fail", null);
                return true;
            }
            String[] strArr = new String[jSONArray.length()];
            int length = jSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                strArr[i16] = jSONArray.getString(i16);
            }
            com.tencent.mm.ui.widget.picker.b0 b0Var = new com.tencent.mm.ui.widget.picker.b0(context, strArr);
            try {
                b0Var.i(iO);
                b0Var.f198850t = new dc(b0Var, env, msg);
                Object obj = msg.f247333a.get("headerText");
                String str2 = obj instanceof String ? (String) obj : null;
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.bmm, (ViewGroup) null);
                kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
                TextView textView = (TextView) viewInflate.findViewById(R.id.hp9);
                if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                    textView.setVisibility(8);
                } else {
                    textView.setVisibility(0);
                    textView.setText(str2);
                    b0Var.g(viewInflate);
                }
                b0Var.l();
                return true;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShowPickerView", e16.getMessage(), null);
                gVar.c(msg.f247558c, msg.f247564i + ":fail, index error", null);
                return false;
            }
        } catch (Exception e17) {
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShowPickerView", "showPickerView exp = %s", com.tencent.mm.sdk.platformtools.c4.c(e17));
            gVar.c(msg.f247558c, msg.f247564i + "fail", null);
            return false;
        }
    }

    @Override // gj4.q2
    public int b() {
        return 447;
    }

    @Override // gj4.q2
    public String c() {
        return "showPickerView";
    }
}
