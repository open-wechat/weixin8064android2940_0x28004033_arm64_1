package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final n1 f161364d = new n1();

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$batchCommentContentFromServer$1$3");
        u1 u1Var = u1.f161409a;
        SnsMethodCalculate.markStartTimeMs("access$batchCommentContentFromServer", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        u1Var.d();
        SnsMethodCalculate.markEndTimeMs("access$batchCommentContentFromServer", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$batchCommentContentFromServer$1$3");
    }
}
