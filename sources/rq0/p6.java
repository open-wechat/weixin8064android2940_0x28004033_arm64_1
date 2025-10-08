package rq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class p6 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f348249d;

    /* renamed from: e */
    public final /* synthetic */ w6 f348250e;

    /* renamed from: f */
    public final /* synthetic */ pq0.o f348251f;

    /* renamed from: g */
    public final /* synthetic */ String f348252g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p6(w6 w6Var, pq0.o oVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f348250e = w6Var;
        this.f348251f = oVar;
        this.f348252g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p6(this.f348250e, this.f348251f, this.f348252g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348249d;
        w6 w6Var = this.f348250e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            n5 n5VarD3 = w6Var.D3();
            this.f348249d = 1;
            if (n5VarD3.U3(this) == aVar) {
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
        String defaultLyricStyleID = this.f348252g;
        kotlin.jvm.internal.o.f(defaultLyricStyleID, "$defaultLyricStyleID");
        this.f348251f.F(defaultLyricStyleID);
        y8 y8VarG3 = w6Var.G3();
        kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
        this.f348249d = 2;
        if (y8.T3(y8VarG3, null, null, false, this, 7, null) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
