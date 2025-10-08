package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class f1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f267729d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u1 f267730e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qb2.m f267731f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f267732g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(u1 u1Var, qb2.m mVar, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f267730e = u1Var;
        this.f267731f = mVar;
        this.f267732g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f1(this.f267730e, this.f267731f, this.f267732g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f267729d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            u1 u1Var = this.f267730e;
            qb2.m mVar = this.f267731f;
            e1 e1Var = new e1(this.f267732g);
            this.f267729d = 1;
            if (u1.P3(u1Var, mVar, 3, true, e1Var, this) == aVar) {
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
