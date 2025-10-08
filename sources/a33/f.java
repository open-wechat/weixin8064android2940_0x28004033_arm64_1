package a33;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import l23.a0;
import l23.h0;
import oh5.f0;
import org.json.JSONArray;
import vh5.l;

/* loaded from: classes.dex */
public final class f extends l implements p {

    /* renamed from: d */
    public int f927d;

    /* renamed from: e */
    public final /* synthetic */ a0 f928e;

    /* renamed from: f */
    public final /* synthetic */ g f929f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(a0 a0Var, g gVar, Continuation continuation) {
        super(2, continuation);
        this.f928e = a0Var;
        this.f929f = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f928e, this.f929f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f927d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            JSONArray jSONArrayOptJSONArray = this.f928e.optJSONArray("jsFiles");
            g gVar = this.f929f;
            h0 h0Var = (h0) gVar.f295323a;
            if (h0Var != null) {
                e eVar = new e(gVar);
                this.f927d = 1;
                if (g.t(gVar, h0Var, jSONArrayOptJSONArray, eVar, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
