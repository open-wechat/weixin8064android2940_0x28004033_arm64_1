package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class w extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public int f293077d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f293078e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f293079f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(k kVar, kotlin.jvm.internal.h0 h0Var, Continuation continuation) {
        super(1, continuation);
        this.f293078e = kVar;
        this.f293079f = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new w(this.f293078e, this.f293079f, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((w) create((Continuation) obj)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f293077d;
        kotlin.jvm.internal.h0 h0Var = this.f293079f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.internal.l0 l0Var = al5.k0.f4218a;
            Object obj2 = h0Var.f292782d;
            if (obj2 == l0Var) {
                obj2 = null;
            }
            this.f293077d = 1;
            if (this.f293078e.emit(obj2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        h0Var.f292782d = null;
        return oh5.f0.f319900a;
    }
}
