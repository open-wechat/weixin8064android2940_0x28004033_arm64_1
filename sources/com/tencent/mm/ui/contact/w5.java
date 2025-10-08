package com.tencent.mm.ui.contact;

/* loaded from: classes.dex */
public class w5 extends com.tencent.mm.pluginsdk.ui.tools.j4 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ModRemarkNameUI f194285e;

    public w5(ModRemarkNameUI modRemarkNameUI) {
        this.f194285e = modRemarkNameUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.j4, android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        super.onTextChanged(charSequence, i16, i17, i18);
        int iF = com.tencent.mm.ui.tools.q3.f(charSequence.toString());
        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ModRemarkName", "afterTextChanged() MAX_REMARK_NAME_LENGTH:%s curLength:%s", 64, Integer.valueOf(iF));
        ModRemarkNameUI modRemarkNameUI = this.f194285e;
        if (iF >= 64) {
            modRemarkNameUI.T.setVisibility(8);
        }
        int i19 = ModRemarkNameUI.f193541s1;
        modRemarkNameUI.O6();
    }
}
