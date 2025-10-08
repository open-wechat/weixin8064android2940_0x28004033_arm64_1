package k64;

import com.tencent.mm.plugin.appbrand.s8;
import com.tencent.mm.plugin.appbrand.service.n4;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import vh5.l;

/* loaded from: classes3.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n4 f286613d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f286614e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(n4 n4Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f286613d = n4Var;
        this.f286614e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f286613d, this.f286614e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        n4 n4Var = this.f286613d;
        if (n4Var == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("current_text", this.f286614e);
        ((s8) n4Var).u("onRequestRecommendIconStart", jSONObject);
        return f0.f319900a;
    }
}
