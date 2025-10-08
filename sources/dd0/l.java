package dd0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.libpag.PAGPlayer;

/* loaded from: classes12.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f210150d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f210151e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f210152f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(t tVar, double d16, Continuation continuation) {
        super(2, continuation);
        this.f210151e = tVar;
        this.f210152f = d16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f210151e, this.f210152f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f210150d;
        t tVar = this.f210151e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q2 q2Var = tVar.f210194w;
            if (q2Var != null) {
                this.f210150d = 1;
                if (((b3) q2Var).S(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        PAGPlayer pAGPlayer = tVar.f210177f;
        if (pAGPlayer != null) {
            pAGPlayer.setProgress(this.f210152f);
        }
        PAGPlayer pAGPlayer2 = tVar.f210177f;
        if (pAGPlayer2 != null) {
            pAGPlayer2.flush();
        }
        return f0.f319900a;
    }
}
