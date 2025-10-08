package androidx.compose.ui.platform;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class l5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f6309d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.e3 f6310e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o3 f6311f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(kotlinx.coroutines.flow.e3 e3Var, o3 o3Var, Continuation continuation) {
        super(2, continuation);
        this.f6310e = e3Var;
        this.f6311f = o3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l5(this.f6310e, this.f6311f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((l5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f6309d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k5 k5Var = new k5(this.f6311f);
            this.f6309d = 1;
            if (this.f6310e.a(k5Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
