package com.tencent.mm.plugin.exdevice.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class p1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceConnectWifiUI f94070d;

    public p1(ExdeviceConnectWifiUI exdeviceConnectWifiUI) {
        this.f94070d = exdeviceConnectWifiUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceConnectWifiUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectWifiUI", "onClick connectBtn.", null);
        ExdeviceConnectWifiUI.K6(this.f94070d);
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceConnectWifiUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
