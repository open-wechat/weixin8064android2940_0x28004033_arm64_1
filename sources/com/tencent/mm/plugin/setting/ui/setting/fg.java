package com.tencent.mm.plugin.setting.ui.setting;

import android.text.Editable;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.ModifyAliasLogStruct;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class fg implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsModifyAliasUI f151568d;

    public fg(SettingsModifyAliasUI settingsModifyAliasUI) {
        this.f151568d = settingsModifyAliasUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsModifyAliasUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsModifyAliasUI settingsModifyAliasUI = this.f151568d;
        Editable text = settingsModifyAliasUI.f151131g.getText();
        settingsModifyAliasUI.getClass();
        boolean z16 = false;
        if (text.length() >= 6 && text.length() <= 20) {
            if (com.tencent.mm.sdk.platformtools.x8.x0(text.charAt(0))) {
                int length = text.length() - 1;
                while (true) {
                    if (length <= 0) {
                        settingsModifyAliasUI.Q6("");
                        z16 = true;
                        break;
                    }
                    char cCharAt = text.charAt(length);
                    if (com.tencent.mm.sdk.platformtools.x8.y0(cCharAt) || cCharAt == '-' || cCharAt == '_' || com.tencent.mm.sdk.platformtools.x8.O0(cCharAt)) {
                        length--;
                    } else if (Character.isSpace(cCharAt)) {
                        settingsModifyAliasUI.Q6(settingsModifyAliasUI.getString(R.string.k5y));
                    } else if (com.tencent.mm.sdk.platformtools.x8.z0(cCharAt)) {
                        settingsModifyAliasUI.Q6(settingsModifyAliasUI.getString(R.string.k5x));
                    } else {
                        settingsModifyAliasUI.Q6(settingsModifyAliasUI.getString(R.string.k61));
                    }
                }
            } else {
                settingsModifyAliasUI.Q6(settingsModifyAliasUI.getString(R.string.k5z));
            }
        } else {
            settingsModifyAliasUI.Q6(settingsModifyAliasUI.getString(R.string.k61));
        }
        if (z16) {
            settingsModifyAliasUI.hideVKB();
            settingsModifyAliasUI.Q6("");
            String string = settingsModifyAliasUI.f151131g.getText().toString();
            settingsModifyAliasUI.getClass();
            settingsModifyAliasUI.f151136o = new vz0.b0(string);
            settingsModifyAliasUI.f151135n = tw4.e1.P(settingsModifyAliasUI.getContext(), "", settingsModifyAliasUI.getString(R.string.yb), false, true, new ig(settingsModifyAliasUI));
            rg0.j1.d().g(settingsModifyAliasUI.f151136o);
        } else {
            ModifyAliasLogStruct modifyAliasLogStruct = new ModifyAliasLogStruct();
            modifyAliasLogStruct.p(SettingsAliasUI.f150921r);
            modifyAliasLogStruct.f56335e = 4L;
            modifyAliasLogStruct.f56336f = 5L;
            modifyAliasLogStruct.k();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsModifyAliasUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
