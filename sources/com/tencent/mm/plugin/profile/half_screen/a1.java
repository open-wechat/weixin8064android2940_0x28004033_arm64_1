package com.tencent.mm.plugin.profile.half_screen;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.FlowLayout;
import com.tencent.mm.ui.tools.q3;

/* loaded from: classes.dex */
public final class a1 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ ModRemarkUI f144654d;

    public a1(ModRemarkUI modRemarkUI) {
        this.f144654d = modRemarkUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s16) {
        FlowLayout flowLayout;
        kotlin.jvm.internal.o.g(s16, "s");
        int iF = q3.f(s16.toString());
        m2.j("MicroMsg.ModRemarkUI", "afterTextChanged() MAX_REMARK_NAME_LENGTH:%s curLength:%s", 64, Integer.valueOf(iF));
        ModRemarkUI modRemarkUI = this.f144654d;
        if (iF >= 64 && (flowLayout = modRemarkUI.f144627g) != null) {
            flowLayout.setVisibility(8);
        }
        modRemarkUI.onChange();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s16, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(s16, "s");
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s16, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(s16, "s");
    }
}
