package com.tencent.mm.plugin.setting.ui.setting;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes6.dex */
public final class tb implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ wb f152032d;

    public tb(wb wbVar) {
        this.f152032d = wbVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s16) {
        kotlin.jvm.internal.o.g(s16, "s");
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(s16.toString());
        wb wbVar = this.f152032d;
        if (!zK0) {
            wbVar.I3().c().setEnabled(true);
        } else {
            wbVar.I3().c().setEnabled(false);
            wbVar.J3("");
        }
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
