package com.tencent.mm.plugin.exdevice.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class k2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceDeviceProfileUI f93997d;

    public k2(ExdeviceDeviceProfileUI exdeviceDeviceProfileUI) {
        this.f93997d = exdeviceDeviceProfileUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceDeviceProfileUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ExdeviceDeviceProfileUI exdeviceDeviceProfileUI = this.f93997d;
        String string = exdeviceDeviceProfileUI.getString(R.string.c3h);
        ExdeviceDeviceProfileUI exdeviceDeviceProfileUI2 = this.f93997d;
        tw4.e1.M(exdeviceDeviceProfileUI, string, exdeviceDeviceProfileUI2.f93722r, "", 50, exdeviceDeviceProfileUI2.f93729y);
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceDeviceProfileUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
