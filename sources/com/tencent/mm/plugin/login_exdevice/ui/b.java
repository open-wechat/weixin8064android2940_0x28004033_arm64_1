package com.tencent.mm.plugin.login_exdevice.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LoginAsExDeviceUI f136326d;

    public b(LoginAsExDeviceUI loginAsExDeviceUI) {
        this.f136326d = loginAsExDeviceUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = LoginAsExDeviceUI.f136304z;
        this.f136326d.M6(0L);
        ie0.a.h(this, "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
