package cp0;

import com.tencent.mm.R;
import js0.m7;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.pb;
import rq0.y8;

/* loaded from: classes6.dex */
public final class t2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f205042d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f205043e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f205044f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(i1 i1Var, pq0.a0 a0Var, Continuation continuation) {
        super(2, continuation);
        this.f205043e = i1Var;
        this.f205044f = a0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t2(this.f205043e, this.f205044f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f205042d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        i1 i1Var = this.f205043e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = i1Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            this.f205042d = 1;
            if (y8.k4(y8VarG3, false, this, 1, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                i1Var.j4().a();
                return f0Var;
            }
            ResultKt.throwOnFailure(obj);
        }
        m7 m7Var = (m7) i1Var.E3().O3();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.k4(m7Var, null), 3, null);
        pq0.a0 a0Var = this.f205044f;
        if (!((Boolean) a0Var.P().f319907d).booleanValue()) {
            return f0Var;
        }
        pb pbVarL3 = i1Var.L3();
        kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
        String string = i1Var.getContext().getString(R.string.lmi);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        pbVarL3.l4(string, null);
        pq0.i0.m(a0Var);
        y8 y8VarG32 = i1Var.G3();
        kotlin.jvm.internal.o.f(y8VarG32, "<get-playbackControlUIC>(...)");
        this.f205042d = 2;
        if (y8.T3(y8VarG32, null, null, false, this, 7, null) == aVar) {
            return aVar;
        }
        i1Var.j4().a();
        return f0Var;
    }
}
