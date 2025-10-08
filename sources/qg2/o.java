package qg2;

import com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import xh0.t;
import xh0.w;

/* loaded from: classes9.dex */
public final class o extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f336914d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NearbyLivePreviewView f336915e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(NearbyLivePreviewView nearbyLivePreviewView, Continuation continuation) {
        super(2, continuation);
        this.f336915e = nearbyLivePreviewView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f336915e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f336914d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            NearbyLivePreviewView nearbyLivePreviewView = this.f336915e;
            w player = nearbyLivePreviewView.getPlayer();
            if (player != null) {
                n nVar = new n(nearbyLivePreviewView);
                this.f336914d = 1;
                t.b((t) player, nVar, this);
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
