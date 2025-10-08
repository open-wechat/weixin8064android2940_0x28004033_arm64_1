package b45;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f12164d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.j f12165e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f12166f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f12167g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(kotlinx.coroutines.flow.j jVar, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f12165e = jVar;
        this.f12166f = str;
        this.f12167g = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k0(this.f12165e, this.f12166f, this.f12167g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f12164d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            j0 j0Var = new j0(this.f12166f, this.f12167g);
            this.f12164d = 1;
            if (this.f12165e.a(j0Var, this) == aVar) {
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
