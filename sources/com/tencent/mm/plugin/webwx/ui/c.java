package com.tencent.mm.plugin.webwx.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExtDeviceWXLoginUI f177806d;

    public c(ExtDeviceWXLoginUI extDeviceWXLoginUI) {
        this.f177806d = extDeviceWXLoginUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webwx/ui/ExtDeviceWXLoginUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f177806d.D.setChecked(!r7.isChecked());
        ie0.a.h(this, "com/tencent/mm/plugin/webwx/ui/ExtDeviceWXLoginUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
