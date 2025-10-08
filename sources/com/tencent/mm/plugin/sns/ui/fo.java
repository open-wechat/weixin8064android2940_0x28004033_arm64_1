package com.tencent.mm.plugin.sns.ui;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class fo implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ SnsSpringUploadUI f158585d;

    public fo(SnsSpringUploadUI snsSpringUploadUI) {
        this.f158585d = snsSpringUploadUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s16) {
        SnsMethodCalculate.markStartTimeMs("afterTextChanged", "com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI$onCreate$1");
        kotlin.jvm.internal.o.g(s16, "s");
        SnsMethodCalculate.markEndTimeMs("afterTextChanged", "com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI$onCreate$1");
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s16, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("beforeTextChanged", "com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI$onCreate$1");
        kotlin.jvm.internal.o.g(s16, "s");
        SnsMethodCalculate.markEndTimeMs("beforeTextChanged", "com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI$onCreate$1");
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s16, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("onTextChanged", "com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI$onCreate$1");
        kotlin.jvm.internal.o.g(s16, "s");
        SnsSpringUploadUI snsSpringUploadUI = this.f158585d;
        snsSpringUploadUI.enableOptionMenu(snsSpringUploadUI.l7());
        SnsMethodCalculate.markEndTimeMs("onTextChanged", "com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI$onCreate$1");
    }
}
