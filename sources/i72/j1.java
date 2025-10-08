package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class j1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f267787d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u1 f267788e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qb2.m f267789f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f267790g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f267791h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(u1 u1Var, qb2.m mVar, int i16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f267788e = u1Var;
        this.f267789f = mVar;
        this.f267790g = i16;
        this.f267791h = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j1(this.f267788e, this.f267789f, this.f267790g, this.f267791h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f267787d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            u1 u1Var = this.f267788e;
            qb2.m mVar = this.f267789f;
            int i17 = this.f267790g;
            di5.l lVar = this.f267791h;
            this.f267787d = 1;
            if (u1.P3(u1Var, mVar, i17, true, lVar, this) == aVar) {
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
