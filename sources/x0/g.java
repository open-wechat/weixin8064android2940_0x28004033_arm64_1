package x0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f418714d;

    /* renamed from: e */
    public final /* synthetic */ h f418715e;

    /* renamed from: f */
    public final /* synthetic */ z1.g f418716f;

    /* renamed from: g */
    public final /* synthetic */ z1.g f418717g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, z1.g gVar, z1.g gVar2, Continuation continuation) {
        super(2, continuation);
        this.f418715e = hVar;
        this.f418716f = gVar;
        this.f418717g = gVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f418715e, this.f418716f, this.f418717g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418714d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f418714d = 1;
            if (this.f418715e.b(this.f418716f, this.f418717g, this) == aVar) {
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
