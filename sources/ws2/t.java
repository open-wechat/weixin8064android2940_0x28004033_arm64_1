package ws2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ is2.j f416909d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f416910e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(is2.j jVar, x xVar, Continuation continuation) {
        super(2, continuation);
        this.f416909d = jVar;
        this.f416910e = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f416909d, this.f416910e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t tVar = (t) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        tVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        is2.j jVar = this.f416909d;
        if (jVar != null) {
            x xVar = this.f416910e;
            String str = xVar.f416922i;
            if (str == null) {
                str = "";
            }
            jVar.a(xVar, str, true);
        }
        return f0.f319900a;
    }
}
