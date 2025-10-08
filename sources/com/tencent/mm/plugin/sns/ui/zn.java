package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes4.dex */
public class zn implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsSightUploadSayFooter f161833d;

    public zn(SnsSightUploadSayFooter snsSightUploadSayFooter) {
        this.f161833d = snsSightUploadSayFooter;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter$3");
        SnsSightUploadSayFooter snsSightUploadSayFooter = this.f161833d;
        SnsSightUploadSayFooter.i(snsSightUploadSayFooter).performClick();
        SnsSightUploadSayFooter.i(snsSightUploadSayFooter).requestFocus();
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        MMActivity mMActivity = snsSightUploadSayFooter.f157608n;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        mMActivity.showVKB();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter$3");
    }
}
