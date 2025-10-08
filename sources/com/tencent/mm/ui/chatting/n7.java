package com.tencent.mm.ui.chatting;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class n7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ChattingSendDataToDeviceUI f189780d;

    public n7(ChattingSendDataToDeviceUI chattingSendDataToDeviceUI) {
        this.f189780d = chattingSendDataToDeviceUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/ChattingSendDataToDeviceUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ChattingSendDataToDeviceUI chattingSendDataToDeviceUI = this.f189780d;
        ViewGroup viewGroup = chattingSendDataToDeviceUI.f186595f;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("deviceMainLayout");
            throw null;
        }
        ChattingSendDataToDeviceUI.T6(chattingSendDataToDeviceUI, viewGroup, 0, 0L, 2, null);
        ChattingSendDataToDeviceUI chattingSendDataToDeviceUI2 = this.f189780d;
        ViewGroup viewGroup2 = chattingSendDataToDeviceUI2.f186602o;
        if (viewGroup2 == null) {
            kotlin.jvm.internal.o.o("otherDeviceLayout");
            throw null;
        }
        ChattingSendDataToDeviceUI.T6(chattingSendDataToDeviceUI2, viewGroup2, 8, 0L, 2, null);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingSendDataToDeviceUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
