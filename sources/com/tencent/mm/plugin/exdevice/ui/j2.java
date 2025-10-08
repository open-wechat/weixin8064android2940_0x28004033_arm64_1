package com.tencent.mm.plugin.exdevice.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class j2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceDeviceProfileUI f93981d;

    public j2(ExdeviceDeviceProfileUI exdeviceDeviceProfileUI) {
        this.f93981d = exdeviceDeviceProfileUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceDeviceProfileUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ExdeviceDeviceProfileUI exdeviceDeviceProfileUI = this.f93981d;
        tw4.e1.M(exdeviceDeviceProfileUI, exdeviceDeviceProfileUI.getString(R.string.c3h), "", "", 50, this.f93981d.f93729y);
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceDeviceProfileUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
