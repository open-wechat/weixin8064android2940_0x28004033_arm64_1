package d74;

import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerVideoView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;

/* loaded from: classes3.dex */
public final class j1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f208605d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ThumbPlayerVideoView f208606e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(ThumbPlayerVideoView thumbPlayerVideoView, Continuation continuation) {
        super(2, continuation);
        this.f208606e = thumbPlayerVideoView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j1(this.f208606e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f208605d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = p1.f293216c;
            i1 i1Var = new i1(this.f208606e, null);
            this.f208605d = 1;
            if (kotlinx.coroutines.l.g(o0Var, i1Var, this) == aVar) {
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
