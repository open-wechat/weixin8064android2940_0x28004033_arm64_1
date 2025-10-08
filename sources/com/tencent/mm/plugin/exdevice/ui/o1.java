package com.tencent.mm.plugin.exdevice.ui;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class o1 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceConnectWifiUI f94055d;

    public o1(ExdeviceConnectWifiUI exdeviceConnectWifiUI) {
        this.f94055d = exdeviceConnectWifiUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceConnectWifiUI$7", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        ExdeviceConnectWifiUI exdeviceConnectWifiUI = this.f94055d;
        exdeviceConnectWifiUI.f93674h.clearFocus();
        exdeviceConnectWifiUI.hideVKB();
        ie0.a.i(false, this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceConnectWifiUI$7", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
