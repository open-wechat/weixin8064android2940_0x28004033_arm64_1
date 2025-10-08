package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.ModifyAliasLogStruct;
import com.tencent.mm.ui.MMWizardActivity;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.lx;

/* loaded from: classes10.dex */
public class l7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsAliasUI f151772d;

    public l7(SettingsAliasUI settingsAliasUI) {
        this.f151772d = settingsAliasUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsAliasUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsAliasUI settingsAliasUI = this.f151772d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAliasUI", "click next, allPass %s", Boolean.valueOf(settingsAliasUI.f150925i));
        ModifyAliasLogStruct modifyAliasLogStruct = settingsAliasUI.f150930q;
        modifyAliasLogStruct.f56335e = 1L;
        if (settingsAliasUI.f150925i) {
            modifyAliasLogStruct.k();
            settingsAliasUI.R6();
        } else {
            List list = settingsAliasUI.f150923g;
            if (list == null || list.isEmpty()) {
                settingsAliasUI.f150926m = true;
                settingsAliasUI.Q6(true);
            } else {
                int i16 = 0;
                int i17 = 0;
                while (i16 < ((LinkedList) settingsAliasUI.f150923g).size()) {
                    if (!((lx) ((LinkedList) settingsAliasUI.f150923g).get(i16)).f404490g) {
                        i17 = i16 == 0 ? i17 | 1 : i17 | 2;
                    }
                    i16++;
                }
                modifyAliasLogStruct.f56336f = i17;
                modifyAliasLogStruct.k();
                MMWizardActivity.O6(settingsAliasUI, new Intent(settingsAliasUI, (Class<?>) SettingsModifyAliasCheckUI.class));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAliasUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
