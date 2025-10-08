package ls0;

import com.tencent.maas.instamovie.MJMoviePlayer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class t4 extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public int f300011d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJMoviePlayer f300012e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(MJMoviePlayer mJMoviePlayer, Continuation continuation) {
        super(1, continuation);
        this.f300012e = mJMoviePlayer;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new t4(this.f300012e, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((t4) create((Continuation) obj)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f300011d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s4 s4Var = new s4(this.f300012e);
            this.f300011d = 1;
            obj = pc.f("2001", s4Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
