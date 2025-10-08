package d74;

import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerSurfaceView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class o0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ThumbPlayerSurfaceView f208624d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(ThumbPlayerSurfaceView thumbPlayerSurfaceView, Continuation continuation) {
        super(2, continuation);
        this.f208624d = thumbPlayerSurfaceView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o0(this.f208624d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o0 o0Var = (o0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        o0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ThumbPlayerSurfaceView thumbPlayerSurfaceView = this.f208624d;
        y64.c cVar = thumbPlayerSurfaceView.f164581e;
        if (cVar != null) {
            cVar.setPlaySpeedRatio(thumbPlayerSurfaceView.B);
        }
        return oh5.f0.f319900a;
    }
}
