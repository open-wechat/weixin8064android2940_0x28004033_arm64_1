package rq0;

import com.tencent.mm.modelgeo.Addr;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class i1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f348017d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f348018e;

    /* renamed from: f */
    public final /* synthetic */ float f348019f;

    /* renamed from: g */
    public final /* synthetic */ float f348020g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(di5.l lVar, float f16, float f17, Continuation continuation) {
        super(2, continuation);
        this.f348018e = lVar;
        this.f348019f = f16;
        this.f348020g = f17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i1(this.f348018e, this.f348019f, this.f348020g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348017d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            h1 h1Var = new h1(this.f348019f, this.f348020g, null);
            this.f348017d = 1;
            obj = kotlinx.coroutines.y3.c(2000L, h1Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f348018e.invoke((Addr) obj);
        return oh5.f0.f319900a;
    }
}
