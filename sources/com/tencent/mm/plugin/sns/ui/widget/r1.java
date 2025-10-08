package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.vfs.w6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.uv5;

/* loaded from: classes4.dex */
public final class r1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f161387d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(String str, Continuation continuation) {
        super(2, continuation);
        this.f161387d = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$getSnsEmotionCacheItemFromFile$2");
        r1 r1Var = new r1(this.f161387d, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$getSnsEmotionCacheItemFromFile$2");
        return r1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$getSnsEmotionCacheItemFromFile$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$getSnsEmotionCacheItemFromFile$2");
        Object objInvokeSuspend = ((r1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$getSnsEmotionCacheItemFromFile$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$getSnsEmotionCacheItemFromFile$2");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$getSnsEmotionCacheItemFromFile$2");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        uv5 uv5Var = new uv5();
        u1 u1Var = u1.f161409a;
        SnsMethodCalculate.markStartTimeMs("access$cachePathForMd5", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        String strE = u1Var.e(this.f161387d);
        SnsMethodCalculate.markEndTimeMs("access$cachePathForMd5", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        if (w6.k(strE)) {
            uv5Var = new uv5();
            SnsMethodCalculate.markStartTimeMs("access$safeParseCacheFile", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
            u1Var.i(strE, uv5Var);
            SnsMethodCalculate.markEndTimeMs("access$safeParseCacheFile", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$getSnsEmotionCacheItemFromFile$2");
        return uv5Var;
    }
}
