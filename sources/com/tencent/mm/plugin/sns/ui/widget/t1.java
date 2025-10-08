package com.tencent.mm.plugin.sns.ui.widget;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.mv5;
import wq4.tv5;
import wq4.uv5;

/* loaded from: classes4.dex */
public final class t1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f161403d;

    /* renamed from: e, reason: collision with root package name */
    public int f161404e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ mv5 f161405f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f161406g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(mv5 mv5Var, long j16, Continuation continuation) {
        super(2, continuation);
        this.f161405f = mv5Var;
        this.f161406g = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$updateEmojiInfo$1");
        t1 t1Var = new t1(this.f161405f, this.f161406g, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$updateEmojiInfo$1");
        return t1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$updateEmojiInfo$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$updateEmojiInfo$1");
        Object objInvokeSuspend = ((t1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$updateEmojiInfo$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$updateEmojiInfo$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$updateEmojiInfo$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f161404e;
        mv5 mv5Var = this.f161405f;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            tv5 tv5Var = (tv5) mv5Var.f405218u.getFirst();
            if (TextUtils.isEmpty(tv5Var.f411099d)) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$updateEmojiInfo$1");
                return f0Var;
            }
            String str2 = tv5Var.f411099d;
            if (u1.a().k(str2)) {
                uv5 uv5Var = (uv5) u1.a().get(str2);
                u1 u1Var = u1.f161409a;
                kotlin.jvm.internal.o.d(uv5Var);
                if (u1Var.g(uv5Var)) {
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$updateEmojiInfo$1");
                    return f0Var;
                }
            }
            u1 u1Var2 = u1.f161409a;
            kotlin.jvm.internal.o.d(str2);
            this.f161403d = str2;
            this.f161404e = 1;
            SnsMethodCalculate.markStartTimeMs("access$getSnsEmotionCacheItemFromFile", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
            SnsMethodCalculate.markStartTimeMs("getSnsEmotionCacheItemFromFile", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
            Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.p1.f293216c, new r1(str2, null), this);
            SnsMethodCalculate.markEndTimeMs("getSnsEmotionCacheItemFromFile", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
            SnsMethodCalculate.markEndTimeMs("access$getSnsEmotionCacheItemFromFile", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
            if (objG == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$updateEmojiInfo$1");
                return aVar;
            }
            str = str2;
            obj = objG;
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$updateEmojiInfo$1");
                throw illegalStateException;
            }
            str = (String) this.f161403d;
            ResultKt.throwOnFailure(obj);
        }
        uv5 uv5Var2 = (uv5) obj;
        u1 u1Var3 = u1.f161409a;
        if (u1Var3.g(uv5Var2)) {
            u1.a().put(str, uv5Var2);
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$updateEmojiInfo$1");
            return f0Var;
        }
        if (uv5Var2.f412012e != null) {
            u1.a().put(str, uv5Var2);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentEmojiInfoCache", "updateEmojiInfo >> " + str, null);
        SnsMethodCalculate.markStartTimeMs("access$addBatchEmoticon", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        u1Var3.b(this.f161406g, mv5Var);
        SnsMethodCalculate.markEndTimeMs("access$addBatchEmoticon", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$updateEmojiInfo$1");
        return f0Var;
    }
}
