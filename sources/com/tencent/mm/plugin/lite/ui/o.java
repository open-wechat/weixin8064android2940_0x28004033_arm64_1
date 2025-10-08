package com.tencent.mm.plugin.lite.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WxaHalfScreenLiteAppView f135796d;

    public o(WxaHalfScreenLiteAppView wxaHalfScreenLiteAppView) {
        this.f135796d = wxaHalfScreenLiteAppView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/lite/ui/WxaHalfScreenLiteAppView$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f135796d.m();
        ie0.a.h(this, "com/tencent/mm/plugin/lite/ui/WxaHalfScreenLiteAppView$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
