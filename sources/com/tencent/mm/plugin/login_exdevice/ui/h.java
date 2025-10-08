package com.tencent.mm.plugin.login_exdevice.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginAsExDeviceUI f136330d;

    public h(LoginAsExDeviceUI loginAsExDeviceUI) {
        this.f136330d = loginAsExDeviceUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = LoginAsExDeviceUI.f136304z;
        this.f136330d.M6(0L);
        ie0.a.h(this, "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
