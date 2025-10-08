package androidx.compose.ui.platform;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class r5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f6408d;

    /* renamed from: e */
    public final /* synthetic */ WrappedComposition f6409e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(WrappedComposition wrappedComposition, Continuation continuation) {
        super(2, continuation);
        this.f6409e = wrappedComposition;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r5(this.f6409e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f6408d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            AndroidComposeView androidComposeView = this.f6409e.f6180d;
            this.f6408d = 1;
            Object objA = androidComposeView.f6149r.a(this);
            if (objA != aVar) {
                objA = f0Var;
            }
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
