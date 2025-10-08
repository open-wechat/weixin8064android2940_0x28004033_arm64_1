package com.tencent.mm.ui.chatting;

import android.view.View;
import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class a7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NetworkDeviceInfo f186732d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChattingSendDataToDeviceUI f186733e;

    public a7(NetworkDeviceInfo networkDeviceInfo, ChattingSendDataToDeviceUI chattingSendDataToDeviceUI) {
        this.f186732d = networkDeviceInfo;
        this.f186733e = chattingSendDataToDeviceUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/ChattingSendDataToDeviceUI$DeviceConverter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        NetworkDeviceInfo networkDeviceInfo = this.f186732d;
        boolean z16 = networkDeviceInfo.f62751o;
        ChattingSendDataToDeviceUI chattingSendDataToDeviceUI = this.f186733e;
        if (z16 && kotlin.jvm.internal.o.b(networkDeviceInfo.f62743d, chattingSendDataToDeviceUI.J1)) {
            chattingSendDataToDeviceUI.O6();
        } else {
            chattingSendDataToDeviceUI.N6(networkDeviceInfo);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingSendDataToDeviceUI$DeviceConverter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
