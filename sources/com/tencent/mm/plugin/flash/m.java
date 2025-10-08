package com.tencent.mm.plugin.flash;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class m implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ boolean f129031d;

    /* renamed from: e */
    public final /* synthetic */ JSONObject f129032e;

    /* renamed from: f */
    public final /* synthetic */ FaceFlashProcessLayout f129033f;

    public m(FaceFlashProcessLayout faceFlashProcessLayout, boolean z16, JSONObject jSONObject) {
        this.f129033f = faceFlashProcessLayout;
        this.f129031d = z16;
        this.f129032e = jSONObject;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/flash/FaceFlashProcessLayout$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = this.f129031d;
        FaceFlashProcessLayout faceFlashProcessLayout = this.f129033f;
        if (z16) {
            faceFlashProcessLayout.f128845d.P6();
        } else {
            faceFlashProcessLayout.f128845d.L6(this.f129032e);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/flash/FaceFlashProcessLayout$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
