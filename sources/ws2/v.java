package ws2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f416914d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f416915e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(x xVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f416914d = xVar;
        this.f416915e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f416914d, this.f416915e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v vVar = (v) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        vVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        x xVar = this.f416914d;
        is2.j jVar = xVar.f272323d;
        if (jVar != null) {
            String str = this.f416915e;
            if (str == null) {
                str = "";
            }
            jVar.a(xVar, str, true);
        }
        return f0.f319900a;
    }
}
