package ls0;

import com.tencent.maas.instamovie.MJMoviePlayer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f300197d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f300198e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f300199f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(a0 a0Var, Continuation continuation) {
        super(2, continuation);
        this.f300199f = a0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        z zVar = new z(this.f300199f, continuation);
        zVar.f300198e = obj;
        return zVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f300197d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        a0 a0Var = this.f300199f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f300198e;
            boolean z16 = a0Var.f299417a.getCurrentState() == 0;
            String str = a0Var.f299419c;
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "cur state is no need to stop", null);
                return f0Var;
            }
            kotlinx.coroutines.q2 q2Var = a0Var.f299421e;
            if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "tryStopPlayJob: cancel startPlay job", null);
                kotlinx.coroutines.q2 q2Var2 = a0Var.f299421e;
                if (q2Var2 != null) {
                    kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
                }
            }
            MJMoviePlayer mJMoviePlayer = a0Var.f299417a;
            boolean z17 = mJMoviePlayer.getCurrentState() == 5;
            com.tencent.mm.sdk.platformtools.m2.j(str, "stopPlay, curState=" + mJMoviePlayer.getCurrentState(), null);
            if (!z17) {
                return f0Var;
            }
            kotlinx.coroutines.e1 e1VarB = kotlinx.coroutines.l.b(x0Var, null, null, new y(a0Var, null), 3, null);
            this.f300197d = 1;
            obj = ((kotlinx.coroutines.f1) e1VarB).f(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0Var;
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            kotlinx.coroutines.q2 q2VarD = kotlinx.coroutines.l.d(a0Var.f299418b, null, null, new s(a0Var, null), 3, null);
            this.f300197d = 2;
            if (((kotlinx.coroutines.b3) q2VarD).S(this) == aVar) {
                return aVar;
            }
        }
        return f0Var;
    }
}
