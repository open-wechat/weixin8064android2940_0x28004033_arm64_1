package com.tencent.mm.plugin.login_exdevice.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LoginAsExDeviceUI f136328d;

    public e(LoginAsExDeviceUI loginAsExDeviceUI) {
        this.f136328d = loginAsExDeviceUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LoginAsExDeviceUI loginAsExDeviceUI = this.f136328d;
        loginAsExDeviceUI.f136318u = false;
        View view2 = loginAsExDeviceUI.f136308h;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = loginAsExDeviceUI.f136310m;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = loginAsExDeviceUI.f136309i;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        loginAsExDeviceUI.M6(0L);
        ie0.a.h(this, "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
