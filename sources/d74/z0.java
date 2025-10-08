package d74;

import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerVideoView;
import com.tencent.thumbplayer.api.ITPPlayer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class z0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ThumbPlayerVideoView f208649d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ITPPlayer f208650e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(ThumbPlayerVideoView thumbPlayerVideoView, ITPPlayer iTPPlayer, Continuation continuation) {
        super(2, continuation);
        this.f208649d = thumbPlayerVideoView;
        this.f208650e = iTPPlayer;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z0(this.f208649d, this.f208650e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z0 z0Var = (z0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        z0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ITPPlayer iTPPlayer;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ThumbPlayerVideoView thumbPlayerVideoView = this.f208649d;
        if (thumbPlayerVideoView.f164608r.f208575e != null && thumbPlayerVideoView.e() && (iTPPlayer = this.f208650e) != null) {
            iTPPlayer.setPlaySpeedRatio(thumbPlayerVideoView.F);
        }
        return oh5.f0.f319900a;
    }
}
