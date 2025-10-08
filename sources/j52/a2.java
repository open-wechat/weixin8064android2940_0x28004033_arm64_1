package j52;

import android.content.Intent;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class a2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f276897d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f276898e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b2 f276899f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(b2 b2Var, Continuation continuation) {
        super(2, continuation);
        this.f276899f = b2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        a2 a2Var = new a2(this.f276899f, continuation);
        a2Var.f276898e = obj;
        return a2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f276897d;
        b2 b2Var = this.f276899f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f276898e;
            Intent intent = b2Var.getActivity().getIntent();
            int intExtra = intent != null ? intent.getIntExtra("KEY_ENTER_LIVE_SCENE_STAMP", 0) : 0;
            z1 z1Var = new z1(16);
            th5.l f7257e = x0Var.getF7257e();
            int i17 = kotlinx.coroutines.q2.K0;
            mc2.c cVar = new mc2.c(z1Var, (kotlinx.coroutines.q2) f7257e.get(kotlinx.coroutines.p2.f293217d), b2Var.getActivity(), 16, intExtra);
            this.f276897d = 1;
            obj = iq1.l.j(cVar, false, this, 1, null);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        th5.l f7257e2 = b2Var.getMainScope().getF7257e();
        y1 y1Var = new y1((com.tencent.mm.modelbase.f) obj, b2Var, null);
        this.f276897d = 2;
        if (kotlinx.coroutines.l.g(f7257e2, y1Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
