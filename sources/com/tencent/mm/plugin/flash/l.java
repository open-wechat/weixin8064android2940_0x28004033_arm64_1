package com.tencent.mm.plugin.flash;

import android.content.Intent;
import android.view.View;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import eo.r0;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ JSONObject f129028d;

    /* renamed from: e */
    public final /* synthetic */ String f129029e;

    /* renamed from: f */
    public final /* synthetic */ FaceFlashProcessLayout f129030f;

    public l(FaceFlashProcessLayout faceFlashProcessLayout, JSONObject jSONObject, String str) {
        this.f129030f = faceFlashProcessLayout;
        this.f129028d = jSONObject;
        this.f129029e = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        JSONObject jSONObject = this.f129028d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/flash/FaceFlashProcessLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        try {
            String str = this.f129029e + "?customInfo=" + r0.b(String.format("appid=%s;errcode=%d;identifyid=%s", jSONObject.optString("key_app_id", ""), Integer.valueOf(jSONObject.optInt("err_code", 0)), jSONObject.optString("verify_result", "")), rv.f32703b);
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str);
            oq4.l.j(this.f129030f.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        } catch (Exception e16) {
            int i16 = FaceFlashProcessLayout.f128844q;
            m2.n("MicroMsg.FaceFlashManagerError", e16, "face start feedback webview exception", new Object[0]);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/flash/FaceFlashProcessLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
