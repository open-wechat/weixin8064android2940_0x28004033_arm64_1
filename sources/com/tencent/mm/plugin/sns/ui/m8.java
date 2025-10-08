package com.tencent.mm.plugin.sns.ui;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes6.dex */
public class m8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ShowCommentImageView f159912d;

    public m8(ShowCommentImageView showCommentImageView) {
        this.f159912d = showCommentImageView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.ShowCommentImageView$2");
        Bitmap bitmap = ShowCommentImageView.f156888e;
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.ShowCommentImageView");
        this.f159912d.f156893d = false;
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.ShowCommentImageView");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.ShowCommentImageView$2");
    }
}
