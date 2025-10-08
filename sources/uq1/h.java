package uq1;

import gf5.w3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f374795d;

    /* renamed from: e */
    public final /* synthetic */ String f374796e;

    /* renamed from: f */
    public final /* synthetic */ j f374797f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, j jVar, Continuation continuation) {
        super(2, continuation);
        this.f374796e = str;
        this.f374797f = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f374796e, this.f374797f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f374795d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.f374796e;
            if (str == null) {
                str = "";
            }
            e eVar = new e(str);
            this.f374795d = 1;
            obj = eVar.d(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        w3 w3Var = (w3) obj;
        sj.d dVar = this.f374797f.f374801a;
        if (dVar != null) {
            ((j6.a) dVar).e(w3Var.f245715e[2] ? w3Var.f245714d : "");
        }
        return f0.f319900a;
    }
}
