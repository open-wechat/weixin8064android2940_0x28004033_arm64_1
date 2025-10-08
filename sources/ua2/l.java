package ua2;

import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes10.dex */
public final class l extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f371672d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RipperAnimateView f371673e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(RipperAnimateView ripperAnimateView, Continuation continuation) {
        super(2, continuation);
        this.f371673e = ripperAnimateView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f371673e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f371672d;
        RipperAnimateView ripperAnimateView = this.f371673e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q2 q2Var = ripperAnimateView.f105840g;
            if (q2Var != null) {
                this.f371672d = 1;
                if (((b3) q2Var).S(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        q2 q2Var2 = ripperAnimateView.f105840g;
        if (q2Var2 != null) {
            o2.a(q2Var2, null, 1, null);
        }
        o0 o0Var = p1.f293214a;
        f3 f3Var = b0.f293133a;
        k kVar = new k(ripperAnimateView, null);
        this.f371672d = 2;
        if (kotlinx.coroutines.l.g(f3Var, kVar, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
