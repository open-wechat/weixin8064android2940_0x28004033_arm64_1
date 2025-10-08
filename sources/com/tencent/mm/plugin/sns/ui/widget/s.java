package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.y3;

/* loaded from: classes4.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f161390d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f161391e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y64.c f161392f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SnsAdBreakFrameVideoView f161393g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(y64.c cVar, SnsAdBreakFrameVideoView snsAdBreakFrameVideoView, Continuation continuation) {
        super(2, continuation);
        this.f161392f = cVar;
        this.f161393g = snsAdBreakFrameVideoView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$hideThumbViewWhenFirstFrameRender$2");
        s sVar = new s(this.f161392f, this.f161393g, continuation);
        sVar.f161391e = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$hideThumbViewWhenFirstFrameRender$2");
        return sVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$hideThumbViewWhenFirstFrameRender$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$hideThumbViewWhenFirstFrameRender$2");
        Object objInvokeSuspend = ((s) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$hideThumbViewWhenFirstFrameRender$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$hideThumbViewWhenFirstFrameRender$2");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$hideThumbViewWhenFirstFrameRender$2");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f161390d;
        SnsAdBreakFrameVideoView snsAdBreakFrameVideoView = this.f161393g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f161391e;
            r rVar = new r(this.f161392f, snsAdBreakFrameVideoView, null);
            this.f161391e = x0Var;
            this.f161390d = 1;
            obj = y3.c(100L, rVar, this);
            if (obj == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$hideThumbViewWhenFirstFrameRender$2");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$hideThumbViewWhenFirstFrameRender$2");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((oh5.f0) obj) == null) {
            com.tencent.mm.sdk.platformtools.m2.s("SnsAdCoverVideoView", "it is timeout, the tp player is trouble maker!!!!", null);
            snsAdBreakFrameVideoView.g(false);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$hideThumbViewWhenFirstFrameRender$2");
        return f0Var;
    }
}
