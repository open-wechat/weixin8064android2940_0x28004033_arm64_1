package com.tencent.mm.plugin.sns.ui;

import android.text.TextUtils;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes9.dex */
public final class vv implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h21.b5 f160875d;

    /* renamed from: e */
    public final /* synthetic */ SnsWeappView f160876e;

    public vv(h21.b5 b5Var, SnsWeappView snsWeappView) {
        this.f160875d = b5Var;
        this.f160876e = snsWeappView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsWeappView$setAttrNickname$1");
        h21.b5 b5Var = this.f160875d;
        boolean zIsEmpty = TextUtils.isEmpty(b5Var.field_nickname);
        SnsWeappView snsWeappView = this.f160876e;
        if (zIsEmpty) {
            int i16 = SnsWeappView.f157894g;
            SnsMethodCalculate.markStartTimeMs("access$setDefaultName", "com.tencent.mm.plugin.sns.ui.SnsWeappView");
            snsWeappView.b();
            SnsMethodCalculate.markEndTimeMs("access$setDefaultName", "com.tencent.mm.plugin.sns.ui.SnsWeappView");
        } else {
            int i17 = SnsWeappView.f157894g;
            SnsMethodCalculate.markStartTimeMs("access$getTextView$p", "com.tencent.mm.plugin.sns.ui.SnsWeappView");
            TextView textView = snsWeappView.f157896e;
            SnsMethodCalculate.markEndTimeMs("access$getTextView$p", "com.tencent.mm.plugin.sns.ui.SnsWeappView");
            textView.setText(b5Var.field_nickname);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsWeappView$setAttrNickname$1");
    }
}
