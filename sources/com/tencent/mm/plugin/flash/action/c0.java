package com.tencent.mm.plugin.flash.action;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class c0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f128923d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FaceFlashActionProcessLayout f128924e;

    public c0(FaceFlashActionProcessLayout faceFlashActionProcessLayout, JSONObject jSONObject) {
        this.f128924e = faceFlashActionProcessLayout;
        this.f128923d = jSONObject;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        JSONObject jSONObject = this.f128923d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/flash/action/FaceFlashActionProcessLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FaceFlashActionProcessLayout.f128891t;
        m2.j("MicroMsg.FaceFlashActionProcessLayout", "click customBtn", null);
        try {
            jSONObject.put("click_other_verify_btn", "yes");
            this.f128924e.f128892d.L6(jSONObject);
            if (mq2.a.d(jSONObject)) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23269, 1, 1, 1);
            }
        } catch (Exception e16) {
            int i17 = FaceFlashActionProcessLayout.f128891t;
            m2.n("MicroMsg.FaceFlashManagerError", e16, "face start feedback webview exception", new Object[0]);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/flash/action/FaceFlashActionProcessLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
