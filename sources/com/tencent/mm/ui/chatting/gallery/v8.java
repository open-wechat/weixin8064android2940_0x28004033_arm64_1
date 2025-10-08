package com.tencent.mm.ui.chatting.gallery;

import com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBar;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class v8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f189431d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f189432e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d74.d f189433f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ RedesignVideoPlayerSeekBar f189434g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w9 f189435h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v8(d74.d dVar, RedesignVideoPlayerSeekBar redesignVideoPlayerSeekBar, w9 w9Var, Continuation continuation) {
        super(2, continuation);
        this.f189433f = dVar;
        this.f189434g = redesignVideoPlayerSeekBar;
        this.f189435h = w9Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        v8 v8Var = new v8(this.f189433f, this.f189434g, this.f189435h, continuation);
        v8Var.f189432e = obj;
        return v8Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.x0 x0Var;
        long duration;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f189431d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0Var = (kotlinx.coroutines.x0) this.f189432e;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x0Var = (kotlinx.coroutines.x0) this.f189432e;
            ResultKt.throwOnFailure(obj);
        }
        while (kotlinx.coroutines.y0.h(x0Var)) {
            d74.d dVar = this.f189433f;
            int currentPosition = dVar.getCurrentPosition() / 1000;
            RedesignVideoPlayerSeekBar redesignVideoPlayerSeekBar = this.f189434g;
            if (redesignVideoPlayerSeekBar.getmPosition() != currentPosition) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "progress: " + currentPosition, null);
                redesignVideoPlayerSeekBar.a(currentPosition);
            }
            long jMin = Math.min(1000 - (dVar.getCurrentPosition() % 1000), 500L);
            if (dVar.getIsOnlineVideo()) {
                w9 w9Var = this.f189435h;
                t64.u uVar = w9Var.f189499v;
                if (uVar != null && ((t64.k) uVar).h()) {
                    duration = dVar.getDuration();
                } else {
                    t64.u uVar2 = w9Var.f189499v;
                    duration = uVar2 != null ? ((t64.k) uVar2).f361793o : 0L;
                }
                int i17 = (int) (duration / 1000);
                if (i17 > 0) {
                    redesignVideoPlayerSeekBar.y(i17);
                }
            }
            this.f189432e = x0Var;
            this.f189431d = 1;
            if (kotlinx.coroutines.j1.b(jMin, this) == aVar) {
                return aVar;
            }
        }
        return oh5.f0.f319900a;
    }
}
