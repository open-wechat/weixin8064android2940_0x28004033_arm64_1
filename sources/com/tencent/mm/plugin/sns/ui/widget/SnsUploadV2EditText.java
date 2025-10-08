package com.tencent.mm.plugin.sns.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.plugin.sns.ui.SnsEditText;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/widget/SnsUploadV2EditText;", "Lcom/tencent/mm/plugin/sns/ui/SnsEditText;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class SnsUploadV2EditText extends SnsEditText {
    public SnsUploadV2EditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadV2EditText", "init: manual add emoji watcher", null);
        t05.c.f360109a.b(this, 1);
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsEditText, com.tencent.mm.ui.widget.MMEditText, d55.g
    public d55.g getRealEditText() {
        return this;
    }

    @Override // com.tencent.mm.ui.widget.MMEditText, d55.g
    public void m(String str) {
        SnsMethodCalculate.markStartTimeMs("insetText", "com.tencent.mm.plugin.sns.ui.widget.SnsUploadV2EditText");
        getEditableText().insert(getSelectionStart(), str);
        SnsMethodCalculate.markEndTimeMs("insetText", "com.tencent.mm.plugin.sns.ui.widget.SnsUploadV2EditText");
    }
}
