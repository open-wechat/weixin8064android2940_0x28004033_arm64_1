package com.tencent.mm.plugin.lite.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class x0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WxaLiteAppDragHalfScreenUI f135838d;

    public x0(WxaLiteAppDragHalfScreenUI wxaLiteAppDragHalfScreenUI) {
        this.f135838d = wxaLiteAppDragHalfScreenUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/lite/ui/WxaLiteAppDragHalfScreenUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f135838d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/lite/ui/WxaLiteAppDragHalfScreenUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
