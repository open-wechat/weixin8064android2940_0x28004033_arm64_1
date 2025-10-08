package d74;

import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerVideoView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class i1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ThumbPlayerVideoView f208601d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(ThumbPlayerVideoView thumbPlayerVideoView, Continuation continuation) {
        super(2, continuation);
        this.f208601d = thumbPlayerVideoView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i1(this.f208601d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i1 i1Var = (i1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        i1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        y64.c cVar;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ThumbPlayerVideoView thumbPlayerVideoView = this.f208601d;
        if (thumbPlayerVideoView.f164608r.f208575e != null && thumbPlayerVideoView.e() && (cVar = thumbPlayerVideoView.f164602i) != null) {
            cVar.setPlaySpeedRatio(thumbPlayerVideoView.F);
        }
        return oh5.f0.f319900a;
    }
}
