package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.h4;

/* loaded from: classes.dex */
public final class b2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f267682d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f267683e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h4 f267684f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f267685g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(y2 y2Var, h4 h4Var, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f267683e = y2Var;
        this.f267684f = h4Var;
        this.f267685g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b2(this.f267683e, this.f267684f, this.f267685g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f267682d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y2 y2Var = this.f267683e;
            String str = this.f267684f.f334434a;
            if (str == null) {
                str = "";
            }
            a2 a2Var = new a2(y2Var, this.f267685g);
            this.f267682d = 1;
            if (y2.V3(y2Var, 4, str, false, a2Var, this, 4, null) == aVar) {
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
