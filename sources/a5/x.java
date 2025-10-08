package a5;

import java.lang.reflect.InvocationTargetException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class x extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public int f1093d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f1094e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zk5.w f1095f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y yVar, zk5.w wVar, Continuation continuation) {
        super(3, continuation);
        this.f1094e = yVar;
        this.f1095f = wVar;
    }

    @Override // di5.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        kotlinx.coroutines.flow.k create = (kotlinx.coroutines.flow.k) obj;
        Continuation continuation = (Continuation) obj3;
        kotlin.jvm.internal.o.g(create, "$this$create");
        kotlin.jvm.internal.o.g(continuation, "continuation");
        return new x(this.f1094e, this.f1095f, continuation).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f1093d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r rVar = (r) this.f1094e.f1098f.f1099a.getValue();
            this.f1093d = 1;
            rVar.getClass();
            Object objP = ((zk5.o) rVar.f1073a.f1065a).p(new p(this.f1095f), this);
            if (objP != aVar) {
                objP = f0Var;
            }
            if (objP != aVar) {
                objP = f0Var;
            }
            if (objP == aVar) {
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
