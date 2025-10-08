package d74;

import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerVideoView;
import com.tencent.thumbplayer.api.ITPPlayer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;

/* loaded from: classes3.dex */
public final class a1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f208568d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ThumbPlayerVideoView f208569e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ITPPlayer f208570f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(ThumbPlayerVideoView thumbPlayerVideoView, ITPPlayer iTPPlayer, Continuation continuation) {
        super(2, continuation);
        this.f208569e = thumbPlayerVideoView;
        this.f208570f = iTPPlayer;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a1(this.f208569e, this.f208570f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f208568d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = p1.f293216c;
            z0 z0Var = new z0(this.f208569e, this.f208570f, null);
            this.f208568d = 1;
            if (kotlinx.coroutines.l.g(o0Var, z0Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
