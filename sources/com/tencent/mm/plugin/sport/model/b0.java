package com.tencent.mm.plugin.sport.model;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class b0 implements View.OnClickListener {
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sport/model/SportUtil$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z.f161938a.d("KEY_SHOW_NOT_SUPPORT_DEVICE_STEP_TIPS", 0L);
        ie0.a.h(this, "com/tencent/mm/plugin/sport/model/SportUtil$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
