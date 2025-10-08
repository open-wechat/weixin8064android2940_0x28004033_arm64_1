package com.tencent.mm.plugin.flash;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FaceFlashProcessLayout f129034d;

    public n(FaceFlashProcessLayout faceFlashProcessLayout) {
        this.f129034d = faceFlashProcessLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/flash/FaceFlashProcessLayout$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f129034d.f128845d.P6();
        ie0.a.h(this, "com/tencent/mm/plugin/flash/FaceFlashProcessLayout$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
