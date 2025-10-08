package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class x0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f161435d;

    /* renamed from: e */
    public Object f161436e;

    /* renamed from: f */
    public int f161437f;

    /* renamed from: g */
    public final /* synthetic */ y0 f161438g;

    /* renamed from: h */
    public final /* synthetic */ String f161439h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(y0 y0Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f161438g = y0Var;
        this.f161439h = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy$prepare$2");
        x0 x0Var = new x0(this.f161438g, this.f161439h, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy$prepare$2");
        return x0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy$prepare$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy$prepare$2");
        Object objInvokeSuspend = ((x0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy$prepare$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy$prepare$2");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy$prepare$2");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f161437f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y0 y0Var = this.f161438g;
            this.f161435d = y0Var;
            String str = this.f161439h;
            this.f161436e = str;
            this.f161437f = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            y0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("getVideoView", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy");
            SnsMethodCalculate.markEndTimeMs("getVideoView", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy");
            y0Var.f161446d.setOnPrepared(new v0(rVar));
            rVar.l(new w0(y0Var));
            SnsMethodCalculate.markStartTimeMs("getVideoView", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy");
            SnsMethodCalculate.markEndTimeMs("getVideoView", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy");
            y0Var.f161446d.setVideoPath(str);
            if (rVar.i() == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy$prepare$2");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy$prepare$2");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy$prepare$2");
        return f0Var;
    }
}
