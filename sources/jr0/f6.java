package jr0;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class f6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282577d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282578e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ em0.h f282579f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f282580g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6(z7 z7Var, em0.h hVar, List list, Continuation continuation) {
        super(2, continuation);
        this.f282578e = z7Var;
        this.f282579f = hVar;
        this.f282580g = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f6(this.f282578e, this.f282579f, this.f282580g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282577d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f282577d = 1;
            if (z7.e(this.f282578e, this.f282579f, this.f282580g, this) == aVar) {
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
