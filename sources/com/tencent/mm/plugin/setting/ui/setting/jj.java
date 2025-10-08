package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class jj implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ kj f151712d;

    public jj(kj kjVar) {
        this.f151712d = kjVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoPreviewUI$HalfScreenAddressDlg$initContentView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f151712d.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoPreviewUI$HalfScreenAddressDlg$initContentView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
