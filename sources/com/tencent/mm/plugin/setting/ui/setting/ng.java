package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.ModifyAliasLogStruct;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class ng implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f151850d;

    public ng(SettingsModifyAliasUI settingsModifyAliasUI, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f151850d = o3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsModifyAliasUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ModifyAliasLogStruct modifyAliasLogStruct = new ModifyAliasLogStruct();
        modifyAliasLogStruct.p(SettingsAliasUI.f150921r);
        modifyAliasLogStruct.f56335e = 7L;
        modifyAliasLogStruct.f56337g = 3L;
        modifyAliasLogStruct.k();
        this.f151850d.z();
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsModifyAliasUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
