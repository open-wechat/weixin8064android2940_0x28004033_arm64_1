package c84;

import gf5.dc0;
import gf5.kb0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wk5.q0;

/* loaded from: classes9.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f20884d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f20885e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f20886f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f20887g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kb0 f20888h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r rVar, String str, String str2, kb0 kb0Var, Continuation continuation) {
        super(2, continuation);
        this.f20885e = rVar;
        this.f20886f = str;
        this.f20887g = str2;
        this.f20888h = kb0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f20885e, this.f20886f, this.f20887g, this.f20888h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f20884d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r rVar = this.f20885e;
            long jC = q0.c(this.f20886f);
            String str = this.f20887g;
            dc0 dc0VarE = this.f20888h.e();
            this.f20884d = 1;
            obj = r.e(rVar, jC, str, dc0VarE, this);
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
