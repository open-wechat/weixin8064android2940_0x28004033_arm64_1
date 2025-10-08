package f74;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class v3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f227059d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w3 f227060e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f227061f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f227062g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(w3 w3Var, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f227060e = w3Var;
        this.f227061f = str;
        this.f227062g = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v3(this.f227060e, this.f227061f, this.f227062g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f227059d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f227059d = 1;
            this.f227060e.getClass();
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            new e3(this.f227062g).j().i(new t3(new kotlin.jvm.internal.c0(), rVar, this.f227061f));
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
