package ms0;

import com.tencent.mm.autogen.mmdata.rpt.MaaSCreationReportStruct;
import com.tencent.mm.plugin.recordvideo.util.MultiMediaVideoChecker;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import vh5.l;
import wk5.i0;

/* loaded from: classes6.dex */
public final class c extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f306469d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q2 f306470e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f306471f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(q2 q2Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f306470e = q2Var;
        this.f306471f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f306470e, this.f306471f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f306469d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q2 q2Var = this.f306470e;
            if (q2Var != null) {
                this.f306469d = 1;
                if (((b3) q2Var).S(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        MaaSCreationReportStruct maaSCreationReportStruct = f.f306480c;
        f fVar = f.f306478a;
        JSONObject jSONObject = new JSONObject();
        MultiMediaVideoChecker multiMediaVideoChecker = MultiMediaVideoChecker.f147146a;
        String str = this.f306471f;
        e80.x0 x0VarB = multiMediaVideoChecker.b(str);
        if (x0VarB != null) {
            m2.j("MaasReport24946", "getVideoReportInfo videoPath:" + str + " info:" + x0VarB, null);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(x0VarB.f219710a);
            jSONArray.put(x0VarB.f219711b);
            jSONObject.put("s", jSONArray);
            jSONObject.put("d", x0VarB.f219713d);
            jSONObject.put("f", Float.valueOf(x0VarB.f219712c));
            jSONObject.put("vb", x0VarB.f219714e);
            jSONObject.put("ab", x0VarB.f219717h);
            jSONObject.put("as", x0VarB.f219719j);
            jSONObject.put("acc", x0VarB.f219718i);
            jSONObject.put("t", x0VarB.f219716g ? "265" : "264");
        }
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        maaSCreationReportStruct.f56071i = maaSCreationReportStruct.b("exportMediaInfo", i0.r(string, ",", ";", false), true);
        return f0.f319900a;
    }
}
