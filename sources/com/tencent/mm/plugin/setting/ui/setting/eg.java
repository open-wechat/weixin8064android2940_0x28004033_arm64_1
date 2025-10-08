package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.ModifyAliasLogStruct;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class eg implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsModifyAliasCheckUI f151533d;

    public eg(SettingsModifyAliasCheckUI settingsModifyAliasCheckUI) {
        this.f151533d = settingsModifyAliasCheckUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsModifyAliasCheckUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object[] objArr = {com.tencent.mm.sdk.platformtools.k2.d()};
        SettingsModifyAliasCheckUI settingsModifyAliasCheckUI = this.f151533d;
        c01.b.c(settingsModifyAliasCheckUI, settingsModifyAliasCheckUI.getString(R.string.iit, objArr), -1, true);
        ModifyAliasLogStruct modifyAliasLogStruct = new ModifyAliasLogStruct();
        modifyAliasLogStruct.p(SettingsAliasUI.f150921r);
        modifyAliasLogStruct.f56335e = 8L;
        modifyAliasLogStruct.k();
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsModifyAliasCheckUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
