package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class lf implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.sdk.platformtools.i9 f151779d;

    public lf(SettingsManageFindMoreUI settingsManageFindMoreUI, com.tencent.mm.sdk.platformtools.i9 i9Var) {
        this.f151779d = i9Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsManageFindMoreUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f151779d.j(view.getContext());
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsManageFindMoreUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
