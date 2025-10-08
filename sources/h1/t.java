package h1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f257701d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0.d f257702e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f257703f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(v0.d dVar, float f16, Continuation continuation) {
        super(2, continuation);
        this.f257702e = dVar;
        this.f257703f = f16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f257702e, this.f257703f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f257701d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            i3.h hVar = new i3.h(this.f257703f);
            this.f257701d = 1;
            if (this.f257702e.d(hVar, this) == aVar) {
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
