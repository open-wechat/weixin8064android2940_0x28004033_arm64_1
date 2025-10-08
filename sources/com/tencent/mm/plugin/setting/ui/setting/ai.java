package com.tencent.mm.plugin.setting.ui.setting;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMClearEditText;

/* loaded from: classes7.dex */
public class ai implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ SettingsModifyPatSuffixUI f151388d;

    public ai(SettingsModifyPatSuffixUI settingsModifyPatSuffixUI) {
        this.f151388d = settingsModifyPatSuffixUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        SettingsModifyPatSuffixUI settingsModifyPatSuffixUI = this.f151388d;
        settingsModifyPatSuffixUI.f151157g.removeTextChangedListener(settingsModifyPatSuffixUI.f151164q);
        nt1.m mVar = new nt1.m(editable.toString(), (int) settingsModifyPatSuffixUI.f151157g.getPaint().getTextSize());
        com.tencent.mm.ui.tools.o3 o3Var = com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2;
        int iA = mVar.a(o3Var);
        editable.toString();
        int i16 = settingsModifyPatSuffixUI.f151162o;
        if (iA > i16) {
            String strB = mVar.b(i16, o3Var);
            settingsModifyPatSuffixUI.f151159i.setText(settingsModifyPatSuffixUI.getString(R.string.ikd, Integer.valueOf(settingsModifyPatSuffixUI.f151162o / 2)));
            settingsModifyPatSuffixUI.f151159i.setTextColor(settingsModifyPatSuffixUI.getResources().getColor(R.color.a31));
            settingsModifyPatSuffixUI.f151159i.performHapticFeedback(3, 2);
            if (settingsModifyPatSuffixUI.f151161n.e()) {
                settingsModifyPatSuffixUI.f151161n.c(5000L, 5000L);
            }
            settingsModifyPatSuffixUI.f151157g.setText(z05.d.a(settingsModifyPatSuffixUI, strB));
            MMClearEditText mMClearEditText = settingsModifyPatSuffixUI.f151157g;
            mMClearEditText.setSelection(mMClearEditText.getText().length());
        } else if (iA < i16) {
            settingsModifyPatSuffixUI.f151161n.d();
            settingsModifyPatSuffixUI.f151159i.setText(settingsModifyPatSuffixUI.getString(R.string.ike));
            settingsModifyPatSuffixUI.f151159i.setTextColor(settingsModifyPatSuffixUI.getResources().getColor(R.color.jj));
        }
        settingsModifyPatSuffixUI.f151158h.setEnabled(true);
        settingsModifyPatSuffixUI.f151157g.addTextChangedListener(settingsModifyPatSuffixUI.f151164q);
        if (iA > 0) {
            settingsModifyPatSuffixUI.f151156f.setSmileySendButtonEnable(true);
        } else {
            settingsModifyPatSuffixUI.f151156f.setSmileySendButtonEnable(false);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
