package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.ModifyAliasLogStruct;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class kg implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f151743d;

    /* renamed from: e */
    public final /* synthetic */ SettingsModifyAliasUI f151744e;

    public kg(SettingsModifyAliasUI settingsModifyAliasUI, String str) {
        this.f151744e = settingsModifyAliasUI;
        this.f151743d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsModifyAliasUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SettingsModifyAliasUI.f151129s;
        SettingsModifyAliasUI settingsModifyAliasUI = this.f151744e;
        settingsModifyAliasUI.getClass();
        HashMap map = new HashMap();
        ArrayList arrayList2 = settingsModifyAliasUI.f151138q;
        if (arrayList2 != null && settingsModifyAliasUI.f151139r != null && arrayList2.size() == settingsModifyAliasUI.f151139r.size()) {
            for (int i17 = 0; i17 < settingsModifyAliasUI.f151138q.size(); i17++) {
                map.put((Integer) settingsModifyAliasUI.f151138q.get(i17), (String) settingsModifyAliasUI.f151139r.get(i17));
            }
        }
        settingsModifyAliasUI.f151137p = new lp3.y(1, this.f151743d, map);
        settingsModifyAliasUI.f151135n = tw4.e1.P(settingsModifyAliasUI.getContext(), settingsModifyAliasUI.getString(R.string.gyb), settingsModifyAliasUI.getString(R.string.gy7), false, false, null);
        rg0.j1.d().g(settingsModifyAliasUI.f151137p);
        ModifyAliasLogStruct modifyAliasLogStruct = new ModifyAliasLogStruct();
        modifyAliasLogStruct.p(SettingsAliasUI.f150921r);
        modifyAliasLogStruct.f56335e = 6L;
        modifyAliasLogStruct.k();
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsModifyAliasUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
