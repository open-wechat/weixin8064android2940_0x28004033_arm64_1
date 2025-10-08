package rq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class d4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f347873d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c5 f347874e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(c5 c5Var, Continuation continuation) {
        super(2, continuation);
        this.f347874e = c5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d4(this.f347874e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f347873d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        c5 c5Var = this.f347874e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.sdk.platformtools.m2.j("MovieComp.MainComposingUIC", "releasePlaybackSessionUnderPlaybackState >> release", null);
            y8 y8VarG3 = c5Var.G3();
            this.f347873d = 1;
            y8VarG3.getClass();
            Object objG = kotlinx.coroutines.l.g(y8VarG3.f348523y, new m8(y8VarG3, null), this);
            if (objG != aVar) {
                objG = f0Var;
            }
            if (objG == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        c5Var.J4(p1.f348235f);
        return f0Var;
    }
}
