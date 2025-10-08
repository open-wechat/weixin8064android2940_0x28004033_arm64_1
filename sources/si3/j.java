package si3;

import android.view.Surface;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes10.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f356573d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f356574e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Surface f356575f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(n0 n0Var, Surface surface, Continuation continuation) {
        super(2, continuation);
        this.f356574e = n0Var;
        this.f356575f = surface;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f356574e, this.f356575f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f356573d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f356573d = 1;
            if (this.f356574e.l(true, this.f356575f, this) == aVar) {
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
