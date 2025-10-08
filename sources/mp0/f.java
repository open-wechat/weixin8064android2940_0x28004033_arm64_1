package mp0;

import di5.p;
import iq0.r;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class f extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f306104d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f306105e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(n nVar, Continuation continuation) {
        super(2, continuation);
        this.f306105e = nVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f306105e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f306104d;
        n nVar = this.f306105e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r rVarE4 = nVar.e4();
            dq0.b bVar = nVar.f306119z;
            String str = bVar != null ? bVar.f215421b : null;
            String str2 = bVar != null ? bVar.f215422c : null;
            String str3 = nVar.e4().f271977i.f29674b;
            this.f306104d = 1;
            if (rVarE4.g(str, str2, str3, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        r rVarE42 = nVar.e4();
        dq0.b bVar2 = nVar.f306119z;
        String str4 = bVar2 != null ? bVar2.f215423d : null;
        this.f306104d = 2;
        if (rVarE42.n(str4, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
