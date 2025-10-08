package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class c4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SelfQRCodeUI f151438d;

    public c4(SelfQRCodeUI selfQRCodeUI) {
        this.f151438d = selfQRCodeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SelfQRCodeUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        oq4.l.h(this.f151438d, "setting", ".ui.setting.SettingsAddMeUI");
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SelfQRCodeUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
