package com.tencent.mm.plugin.exdevice.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceAddDataSourceUI f94031d;

    public n(ExdeviceAddDataSourceUI exdeviceAddDataSourceUI) {
        this.f94031d = exdeviceAddDataSourceUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExdeviceAddDataSourceUI exdeviceAddDataSourceUI = this.f94031d;
        View view = exdeviceAddDataSourceUI.f93626n;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/exdevice/ui/ExdeviceAddDataSourceUI$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/exdevice/ui/ExdeviceAddDataSourceUI$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        exdeviceAddDataSourceUI.f93621f.notifyDataSetChanged();
    }
}
