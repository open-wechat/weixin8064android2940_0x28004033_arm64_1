package a5;

import java.lang.reflect.InvocationTargetException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f1090d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f1091e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zk5.w f1092f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(y yVar, zk5.w wVar, Continuation continuation) {
        super(2, continuation);
        this.f1091e = yVar;
        this.f1092f = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        return new w(this.f1091e, this.f1092f, completion);
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((w) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f1090d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r rVar = (r) this.f1091e.f1098f.f1099a.getValue();
            this.f1090d = 1;
            rVar.getClass();
            Object objP = ((zk5.o) rVar.f1073a.f1065a).p(new k(this.f1092f), this);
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
