package f74;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class u3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f227011d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w3 f227012e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f227013f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(w3 w3Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f227012e = w3Var;
        this.f227013f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u3(this.f227012e, this.f227013f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f227011d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f227011d = 1;
            this.f227012e.getClass();
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            String str = this.f227013f;
            new i(str).j().i(new s3(new kotlin.jvm.internal.c0(), rVar, str));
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
