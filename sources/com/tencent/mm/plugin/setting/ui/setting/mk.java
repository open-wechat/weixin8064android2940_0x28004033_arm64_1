package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class mk implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsSearchAuthUI f151827d;

    public mk(SettingsSearchAuthUI settingsSearchAuthUI) {
        this.f151827d = settingsSearchAuthUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsSearchAuthUI settingsSearchAuthUI = this.f151827d;
        View view2 = settingsSearchAuthUI.f151242x;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = settingsSearchAuthUI.f151243y;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SettingsSearchAuthUI.L6(settingsSearchAuthUI, settingsSearchAuthUI.f151235q, settingsSearchAuthUI.f151238t);
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
