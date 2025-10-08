package d74;

import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerSurfaceView;
import com.tencent.thumbplayer.api.ITPPlayer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ITPPlayer f208581d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ThumbPlayerSurfaceView f208582e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(ITPPlayer iTPPlayer, ThumbPlayerSurfaceView thumbPlayerSurfaceView, Continuation continuation) {
        super(2, continuation);
        this.f208581d = iTPPlayer;
        this.f208582e = thumbPlayerSurfaceView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e0(this.f208581d, this.f208582e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e0 e0Var = (e0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ITPPlayer iTPPlayer = this.f208581d;
        if (iTPPlayer != null) {
            iTPPlayer.setPlaySpeedRatio(this.f208582e.B);
        }
        return oh5.f0.f319900a;
    }
}
