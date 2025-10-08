package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import android.widget.ProgressBar;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class d8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ProgressBar f151482d;

    /* renamed from: e */
    public final /* synthetic */ SettingsAuthUI f151483e;

    public d8(ProgressBar progressBar, SettingsAuthUI settingsAuthUI) {
        this.f151482d = progressBar;
        this.f151483e = settingsAuthUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsAuthUI$onCreate$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f151482d.setVisibility(0);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsAuthUI$onCreate$3$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/setting/ui/setting/SettingsAuthUI$onCreate$3$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SettingsAuthUI.K6(this.f151483e);
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAuthUI$onCreate$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
