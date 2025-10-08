package jr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f282583d;

    /* renamed from: e */
    public final /* synthetic */ z7 f282584e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282584e = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f282584e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282583d;
        z7 this_run = this.f282584e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlin.jvm.internal.o.f(this_run, "$this_run");
            long jF = z7.f(this_run);
            this.f282583d = 1;
            if (kotlinx.coroutines.j1.c(jF, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "ImportPreviewAIGCReachMaxDuration cancel", null);
        kotlin.jvm.internal.o.f(this_run, "$this_run");
        kotlinx.coroutines.l.d(this_run.f283093J, null, null, new f(this_run, null), 3, null);
        return oh5.f0.f319900a;
    }
}
