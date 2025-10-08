package ol2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c0;

/* loaded from: classes4.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f320511d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f320512e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, Map map, Continuation continuation) {
        super(2, continuation);
        this.f320511d = rVar;
        this.f320512e = map;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f320511d, this.f320512e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        q qVar = (q) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        qVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        r rVar = this.f320511d;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            JSONObject jSONObject = new JSONObject();
            int i16 = 0;
            for (Object obj2 : rVar.f320515c) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    c0.p();
                    throw null;
                }
                jSONObject.put(String.valueOf(i16), new Float(((Number) obj2).floatValue()));
                i16 = i17;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("t_version", 2);
            jSONObject2.put("t_bad_case", rVar.f320516d);
            jSONObject2.put("temperatures", jSONObject);
            rVar.b(jSONObject2, this.f320512e);
            ((ll2.i) ((ac5.n) n0.c(ac5.n.class))).da(rVar.f320513a, jSONObject2);
        } catch (Exception e16) {
            m2.e("TemperatureCollector", e16.toString(), null);
        }
        return f0.f319900a;
    }
}
