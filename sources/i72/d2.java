package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.h4;

/* loaded from: classes.dex */
public final class d2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f267707d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f267708e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h4 f267709f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f267710g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(y2 y2Var, h4 h4Var, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f267708e = y2Var;
        this.f267709f = h4Var;
        this.f267710g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d2(this.f267708e, this.f267709f, this.f267710g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f267707d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y2 y2Var = this.f267708e;
            h4 h4Var = this.f267709f;
            String str = h4Var.f334434a;
            if (str == null) {
                str = "";
            }
            c2 c2Var = new c2(y2Var, h4Var, this.f267710g);
            this.f267707d = 1;
            if (y2.V3(y2Var, 5, str, false, c2Var, this, 4, null) == aVar) {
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
