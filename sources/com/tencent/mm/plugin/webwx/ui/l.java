package com.tencent.mm.plugin.webwx.ui;

import android.view.View;
import android.widget.CheckBox;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckBox f177849d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ExtDeviceWXLoginUI f177850e;

    public l(ExtDeviceWXLoginUI extDeviceWXLoginUI, CheckBox checkBox) {
        this.f177850e = extDeviceWXLoginUI;
        this.f177849d = checkBox;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webwx/ui/ExtDeviceWXLoginUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f177850e.f177778p.setEnabled(this.f177849d.isChecked());
        ie0.a.h(this, "com/tencent/mm/plugin/webwx/ui/ExtDeviceWXLoginUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
