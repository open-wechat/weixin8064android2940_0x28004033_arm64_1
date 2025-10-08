package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.jv5;

/* loaded from: classes4.dex */
public final class m1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jv5 f161339d;

    public m1(jv5 jv5Var) {
        this.f161339d = jv5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$batchCommentContentFromServer$1$2");
        u1 u1Var = u1.f161409a;
        SnsMethodCalculate.markStartTimeMs("access$getEmoticonBatchList$p", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        ArrayList arrayList = u1.f161412d;
        SnsMethodCalculate.markEndTimeMs("access$getEmoticonBatchList$p", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        LinkedList ContentReqs = this.f161339d.f402708e;
        kotlin.jvm.internal.o.f(ContentReqs, "ContentReqs");
        arrayList.removeAll(ContentReqs);
        SnsMethodCalculate.markStartTimeMs("access$setRunning$p", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        u1.f161413e = false;
        SnsMethodCalculate.markEndTimeMs("access$setRunning$p", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$batchCommentContentFromServer$1$2");
    }
}
