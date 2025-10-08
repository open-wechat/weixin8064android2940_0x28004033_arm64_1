package uq1;

import gf5.v3;
import gf5.w3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f374798d;

    /* renamed from: e */
    public final /* synthetic */ j f374799e;

    /* renamed from: f */
    public final /* synthetic */ String f374800f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f374799e = jVar;
        this.f374800f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f374799e, this.f374800f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        sj.d dVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f374798d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            j jVar = this.f374799e;
            v3 v3Var = new v3();
            v3Var.f245214d = this.f374800f;
            v3Var.f245215e[2] = true;
            w3 w3Var = new w3();
            this.f374798d = 1;
            obj = jVar.a(28220, "/cgi-bin/mmfddataecappsvr/edgesentinelrouter", v3Var, w3Var, null, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        w3 w3Var2 = (w3) ((d) obj).f374784a;
        if (w3Var2 != null && (dVar = this.f374799e.f374801a) != null) {
            ((j6.a) dVar).e(w3Var2.f245715e[2] ? w3Var2.f245714d : "");
        }
        return f0.f319900a;
    }
}
