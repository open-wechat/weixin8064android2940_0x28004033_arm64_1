package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.yc;

/* loaded from: classes.dex */
public final class x1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f267993d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f267994e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ yc f267995f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f267996g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f267997h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(y2 y2Var, yc ycVar, int i16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f267994e = y2Var;
        this.f267995f = ycVar;
        this.f267996g = i16;
        this.f267997h = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x1(this.f267994e, this.f267995f, this.f267996g, this.f267997h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f267993d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y2 y2Var = this.f267994e;
            yc ycVar = this.f267995f;
            int i17 = this.f267996g;
            di5.l lVar = this.f267997h;
            this.f267993d = 1;
            if (y2.N3(y2Var, ycVar, i17, true, lVar, this) == aVar) {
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
