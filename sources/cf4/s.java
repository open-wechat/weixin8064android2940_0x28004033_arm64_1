package cf4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import wq4.h50;
import wq4.yz4;

/* loaded from: classes8.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f23463d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h50 f23464e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f23465f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ yz4 f23466g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(h50 h50Var, u uVar, yz4 yz4Var, Continuation continuation) {
        super(2, continuation);
        this.f23464e = h50Var;
        this.f23465f = uVar;
        this.f23466g = yz4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f23464e, this.f23465f, this.f23466g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f23463d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long j16 = this.f23464e.f400538e.f397358d;
            this.f23463d = 1;
            if (j1.b(j16, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f23465f.h(this.f23466g);
        return oh5.f0.f319900a;
    }
}
