package tb5;

import di5.p;
import java.util.Iterator;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONArray;
import vh5.l;

/* loaded from: classes7.dex */
public final class e extends l implements p {

    /* renamed from: d */
    public /* synthetic */ Object f363400d;

    /* renamed from: e */
    public final /* synthetic */ String f363401e;

    /* renamed from: f */
    public final /* synthetic */ JSONArray f363402f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str, JSONArray jSONArray, Continuation continuation) {
        super(2, continuation);
        this.f363401e = str;
        this.f363402f = jSONArray;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        e eVar = new e(this.f363401e, this.f363402f, continuation);
        eVar.f363400d = obj;
        return eVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e eVar = (e) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        eVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        x0 x0Var = (x0) this.f363400d;
        Iterator it = f.f363405c.entrySet().iterator();
        while (it.hasNext()) {
            kotlinx.coroutines.l.b(x0Var, null, null, new d((Map.Entry) it.next(), this.f363401e, this.f363402f, null), 3, null);
        }
        return f0.f319900a;
    }
}
