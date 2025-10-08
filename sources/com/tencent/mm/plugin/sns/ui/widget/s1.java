package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.vfs.w6;
import wq4.tv5;
import wq4.uv5;

/* loaded from: classes4.dex */
public final class s1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tv5 f161395d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ uv5 f161396e;

    public s1(tv5 tv5Var, uv5 uv5Var) {
        this.f161395d = tv5Var;
        this.f161396e = uv5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$setEmojiInfo$1");
        u1 u1Var = u1.f161409a;
        String Md5 = this.f161395d.f411099d;
        kotlin.jvm.internal.o.f(Md5, "Md5");
        SnsMethodCalculate.markStartTimeMs("access$cachePathForMd5", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        String strE = u1Var.e(Md5);
        SnsMethodCalculate.markEndTimeMs("access$cachePathForMd5", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        w6.S(strE, this.f161396e.toByteArray());
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$setEmojiInfo$1");
    }
}
