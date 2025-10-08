package com.tencent.mm.plugin.sns.ui.widget;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.iv5;
import wq4.jv5;
import wq4.kv5;
import wq4.nh5;
import wq4.tv5;
import wq4.uv5;

/* loaded from: classes4.dex */
public final class l1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.o f161335d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jv5 f161336e;

    public l1(com.tencent.mm.modelbase.o oVar, jv5 jv5Var) {
        this.f161335d = oVar;
        this.f161336e = jv5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nh5 nh5Var;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$batchCommentContentFromServer$1$1");
        com.tencent.mm.protobuf.f fVar = this.f161335d.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.SnsCommentDetailResponse");
        kv5 kv5Var = (kv5) fVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentEmojiInfoCache", "batchCommentContentFromServer count:" + kv5Var.f403502e.size(), null);
        LinkedList<iv5> ContentResults = kv5Var.f403502e;
        kotlin.jvm.internal.o.f(ContentResults, "ContentResults");
        for (iv5 iv5Var : ContentResults) {
            LinkedList SnsEmojiInfo = iv5Var.f401912g;
            kotlin.jvm.internal.o.f(SnsEmojiInfo, "SnsEmojiInfo");
            if (!SnsEmojiInfo.isEmpty()) {
                u1 u1Var = u1.f161409a;
                Object first = iv5Var.f401912g.getFirst();
                kotlin.jvm.internal.o.f(first, "getFirst(...)");
                tv5 tv5Var = (tv5) first;
                SnsMethodCalculate.markStartTimeMs("access$setEmojiInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
                SnsMethodCalculate.markStartTimeMs("setEmojiInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
                if (TextUtils.isEmpty(tv5Var.f411099d) || (nh5Var = tv5Var.f411100e) == null || nh5Var.f405660f.f181696a.length <= 0) {
                    SnsMethodCalculate.markEndTimeMs("setEmojiInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentEmojiInfoCache", "setEmojiInfo >> md5: " + tv5Var.f411099d + " expireTime: " + tv5Var.f411106n, null);
                    uv5 uv5Var = new uv5();
                    uv5Var.f412011d = tv5Var.f411099d;
                    uv5Var.f412012e = tv5Var;
                    uv5Var.f412013f = (int) (System.currentTimeMillis() / ((long) 1000));
                    u1.f161410b.put(tv5Var.f411099d, uv5Var);
                    ((rd5.t0) rd5.t0.f344539d).g(new s1(tv5Var, uv5Var));
                    SnsMethodCalculate.markEndTimeMs("setEmojiInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
                }
                SnsMethodCalculate.markEndTimeMs("access$setEmojiInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
            }
        }
        u1 u1Var2 = u1.f161409a;
        SnsMethodCalculate.markStartTimeMs("access$getEmoticonBatchList$p", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        ArrayList arrayList = u1.f161412d;
        SnsMethodCalculate.markEndTimeMs("access$getEmoticonBatchList$p", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        LinkedList ContentReqs = this.f161336e.f402708e;
        kotlin.jvm.internal.o.f(ContentReqs, "ContentReqs");
        arrayList.removeAll(ContentReqs);
        SnsMethodCalculate.markStartTimeMs("access$setRunning$p", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        u1.f161413e = false;
        SnsMethodCalculate.markEndTimeMs("access$setRunning$p", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$batchCommentContentFromServer$1$1");
    }
}
