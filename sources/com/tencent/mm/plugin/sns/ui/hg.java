package com.tencent.mm.plugin.sns.ui;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes12.dex */
public class hg implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ SnsCustomEditText f158695d;

    public hg(SnsCustomEditText snsCustomEditText) {
        this.f158695d = snsCustomEditText;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        SnsMethodCalculate.markStartTimeMs("afterTextChanged", "com.tencent.mm.plugin.sns.ui.SnsCustomEditText$1");
        SnsMethodCalculate.markEndTimeMs("afterTextChanged", "com.tencent.mm.plugin.sns.ui.SnsCustomEditText$1");
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("beforeTextChanged", "com.tencent.mm.plugin.sns.ui.SnsCustomEditText$1");
        if (charSequence != null) {
            int length = charSequence.length();
            int i19 = SnsCustomEditText.O2;
            SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.SnsCustomEditText");
            this.f158695d.N2 = length;
            SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.SnsCustomEditText");
        }
        SnsMethodCalculate.markEndTimeMs("beforeTextChanged", "com.tencent.mm.plugin.sns.ui.SnsCustomEditText$1");
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        SnsCustomEditText snsCustomEditText = this.f158695d;
        SnsMethodCalculate.markStartTimeMs("onTextChanged", "com.tencent.mm.plugin.sns.ui.SnsCustomEditText$1");
        try {
            int i19 = SnsCustomEditText.O2;
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsCustomEditText");
            boolean z16 = snsCustomEditText.M2;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsCustomEditText");
            if (z16) {
                if (charSequence == null || charSequence.length() < dw3.a.f216871a) {
                    SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.SnsCustomEditText");
                    snsCustomEditText.L2 = 0;
                    SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.SnsCustomEditText");
                } else {
                    int length = charSequence.length();
                    SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsCustomEditText");
                    int i26 = snsCustomEditText.N2;
                    SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsCustomEditText");
                    if (length - i26 > dw3.a.f216871a) {
                        int length2 = charSequence.length();
                        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsCustomEditText");
                        int i27 = snsCustomEditText.N2;
                        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsCustomEditText");
                        SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.SnsCustomEditText");
                        snsCustomEditText.L2 = length2 - i27;
                        SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.SnsCustomEditText");
                    }
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsEditText", e16, "", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("onTextChanged", "com.tencent.mm.plugin.sns.ui.SnsCustomEditText$1");
    }
}
