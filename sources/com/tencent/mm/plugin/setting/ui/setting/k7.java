package com.tencent.mm.plugin.setting.ui.setting;

import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class k7 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsAliasUI f151734d;

    public k7(SettingsAliasUI settingsAliasUI) {
        this.f151734d = settingsAliasUI;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsAliasUI$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        SettingsAliasUI settingsAliasUI = this.f151734d;
        if (settingsAliasUI.f150922f.getText() != null) {
            String string = settingsAliasUI.f150922f.getText().toString();
            int iIndexOf = string.indexOf(58);
            if (iIndexOf >= 0 && iIndexOf < string.length()) {
                string = string.substring(iIndexOf + 1).trim();
            }
            SpannableString spannableString = new SpannableString(settingsAliasUI.f150922f.getText());
            spannableString.setSpan(new BackgroundColorSpan(settingsAliasUI.getResources().getColor(R.color.f36131vi)), iIndexOf + 1, settingsAliasUI.f150922f.getText().length(), 33);
            settingsAliasUI.f150922f.setText(spannableString);
            o55.r rVar = new o55.r(settingsAliasUI, settingsAliasUI.f150922f);
            rVar.f316747u = new h7(this);
            rVar.f316750x = new i7(this, string);
            rVar.L = new j7(this);
            rVar.m();
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAliasUI$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
