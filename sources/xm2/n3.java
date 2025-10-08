package xm2;

import com.tencent.mm.plugin.finder.video.FinderLivePlayView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class n3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f425079d;

    /* renamed from: e */
    public final /* synthetic */ FinderLivePlayView f425080e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(FinderLivePlayView finderLivePlayView, Continuation continuation) {
        super(2, continuation);
        this.f425080e = finderLivePlayView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n3(this.f425080e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f425079d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            FinderLivePlayView finderLivePlayView = this.f425080e;
            xh0.w txLivePlayer = finderLivePlayView.getTxLivePlayer();
            if (txLivePlayer != null) {
                m3 m3Var = new m3(finderLivePlayView);
                this.f425079d = 1;
                xh0.t.b((xh0.t) txLivePlayer, m3Var, this);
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
