package ei2;

import android.content.Intent;
import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.m2;
import kd2.g0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f221547d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f221548e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(p pVar, Continuation continuation) {
        super(2, continuation);
        this.f221548e = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f221548e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f221547d;
        p pVar = this.f221548e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            g0 g0Var = pVar.f221571i;
            this.f221547d = 1;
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
        kd2.p pVar2 = (kd2.p) obj;
        if (pVar2 instanceof kd2.m) {
            m2.j("FinderLivePlayTogetherBottomBarUIC", "startLiveCheck failed, errCode:" + ((kd2.m) pVar2).f288480a, null);
        } else if (pVar2 instanceof kd2.o) {
            m2.j("FinderLivePlayTogetherBottomBarUIC", "startLiveCheck continueLive", null);
            pVar.f221571i.b(((kd2.o) pVar2).f288482a);
        } else if (pVar2 instanceof kd2.n) {
            m2.j("FinderLivePlayTogetherBottomBarUIC", "startLiveCheck success", null);
            g0 g0Var2 = pVar.f221571i;
            Intent intent = new Intent();
            intent.putExtra("KEY_PARAMS_POST_VOICE_ROOM_LIVE", true);
            g0Var2.c(intent, ((kd2.n) pVar2).f288481a, false);
        }
        return f0.f319900a;
    }
}
