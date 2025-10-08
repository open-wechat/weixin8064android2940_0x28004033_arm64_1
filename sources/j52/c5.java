package j52;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.kf1;

/* loaded from: classes.dex */
public final class c5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f276940d;

    /* renamed from: e */
    public final /* synthetic */ d5 f276941e;

    /* renamed from: f */
    public final /* synthetic */ kf1 f276942f;

    /* renamed from: g */
    public final /* synthetic */ boolean f276943g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(d5 d5Var, kf1 kf1Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f276941e = d5Var;
        this.f276942f = kf1Var;
        this.f276943g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c5(this.f276941e, this.f276942f, this.f276943g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f276940d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            md2.y4 y4Var = md2.y4.f304305a;
            AppCompatActivity activity = this.f276941e.getActivity();
            this.f276940d = 1;
            if (y4Var.d(activity, this.f276942f, this.f276943g, this) == aVar) {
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
