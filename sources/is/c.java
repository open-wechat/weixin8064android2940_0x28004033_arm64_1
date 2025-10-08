package is;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.m2;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes.dex */
public final class c extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f272240d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m2 f272241e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f272242f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(m2 m2Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f272241e = m2Var;
        this.f272242f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f272241e, this.f272242f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f272240d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2 m2Var = this.f272241e;
            if (m2Var == null) {
                return f0.f319900a;
            }
            b bVar = new b(this.f272242f);
            this.f272240d = 1;
            if (m2Var.a(bVar, this) == aVar) {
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
