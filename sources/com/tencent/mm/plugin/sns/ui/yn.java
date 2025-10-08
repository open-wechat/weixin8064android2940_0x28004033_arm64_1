package com.tencent.mm.plugin.sns.ui;

import android.view.KeyEvent;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class yn implements TextView.OnEditorActionListener {
    public yn(SnsSightUploadSayFooter snsSightUploadSayFooter) {
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        SnsMethodCalculate.markStartTimeMs("onEditorAction", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter$2");
        SnsMethodCalculate.markEndTimeMs("onEditorAction", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter$2");
        return false;
    }
}
