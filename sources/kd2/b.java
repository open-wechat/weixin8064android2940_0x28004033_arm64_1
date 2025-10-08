package kd2;

import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f288443d;

    /* renamed from: e */
    public final /* synthetic */ g f288444e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, Continuation continuation) {
        super(2, continuation);
        this.f288444e = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f288444e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f288443d;
        g gVar = this.f288444e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            g0 g0Var = gVar.f288466f;
            this.f288443d = 1;
            obj = g0Var.g(null, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        p pVar = (p) obj;
        if (pVar instanceof m) {
            m2.j("Finder.FinderLivePostForNearby", "handleConfirmPostLive failed, errCode:" + ((m) pVar).f288480a, null);
        } else if (pVar instanceof o) {
            m2.j("Finder.FinderLivePostForNearby", "handleConfirmPostLive continueLive", null);
            gVar.f288466f.b(((o) pVar).f288482a);
        } else if (pVar instanceof n) {
            m2.j("Finder.FinderLivePostForNearby", "handleConfirmPostLive success", null);
            gVar.f288466f.c(null, ((n) pVar).f288481a, false);
        }
        return oh5.f0.f319900a;
    }
}
