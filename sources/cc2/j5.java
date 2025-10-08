package cc2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class j5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f22356d;

    /* renamed from: e, reason: collision with root package name */
    public int f22357e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ boolean f22358f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k5 f22359g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p8 f22360h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5(k5 k5Var, p8 p8Var, Continuation continuation) {
        super(2, continuation);
        this.f22359g = k5Var;
        this.f22360h = p8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        j5 j5Var = new j5(this.f22359g, this.f22360h, continuation);
        j5Var.f22358f = ((Boolean) obj).booleanValue();
        return j5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j5) create(Boolean.valueOf(((Boolean) obj).booleanValue()), (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f22357e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z16 = this.f22358f;
            dc2.e.e(this.f22359g, false, 1, null);
            p8 p8Var = this.f22360h;
            this.f22356d = p8Var;
            this.f22358f = z16;
            this.f22357e = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            p8Var.i(512, !z16, true, new i5(z16, p8Var, new us4.n(rVar)));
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
