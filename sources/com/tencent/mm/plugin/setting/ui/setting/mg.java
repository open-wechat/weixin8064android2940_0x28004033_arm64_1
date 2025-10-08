package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class mg implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsModifyAliasUI f151819d;

    public mg(SettingsModifyAliasUI settingsModifyAliasUI) {
        this.f151819d = settingsModifyAliasUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsModifyAliasUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object[] objArr = {com.tencent.mm.sdk.platformtools.k2.d()};
        SettingsModifyAliasUI settingsModifyAliasUI = this.f151819d;
        c01.b.c(settingsModifyAliasUI, settingsModifyAliasUI.getString(R.string.iiu, objArr), 0, true);
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsModifyAliasUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
