package cc2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class r4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f22601d;

    /* renamed from: e, reason: collision with root package name */
    public int f22602e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ boolean f22603f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p8 f22604g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(p8 p8Var, Continuation continuation) {
        super(2, continuation);
        this.f22604g = p8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        r4 r4Var = new r4(this.f22604g, continuation);
        r4Var.f22603f = ((Boolean) obj).booleanValue();
        return r4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r4) create(Boolean.valueOf(((Boolean) obj).booleanValue()), (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f22602e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z16 = this.f22603f;
            p8 p8Var = this.f22604g;
            this.f22601d = p8Var;
            this.f22603f = z16;
            this.f22602e = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            p8Var.i(268435456, !z16, true, new q4(new us4.n(rVar)));
            obj = rVar.i();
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
