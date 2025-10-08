package ji4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class k0 implements com.tencent.mm.plugin.lite.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f280288a;

    public k0(o0 o0Var) {
        this.f280288a = o0Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.tencent.mm.plugin.lite.r
    public final boolean onDispatch(long j16, String str, Object obj, int i16) throws JSONException {
        JSONObject jSONObject = null;
        m2.j("FTS.GlobalTeachViewAdapter", "actionName:" + str + " data:" + obj, null);
        if (kotlin.jvm.internal.o.b(str, "onPageSettingSwitchChange")) {
            if (obj instanceof JSONObject) {
                jSONObject = (JSONObject) obj;
            } else if (obj instanceof String) {
                try {
                    jSONObject = new JSONObject((String) obj);
                } catch (JSONException unused) {
                }
            }
            if (jSONObject != null) {
                int iOptInt = jSONObject.optInt("settingType", 0);
                boolean zOptBoolean = jSONObject.optBoolean("isSwitchOn", false);
                long jCurrentTimeMillis = 0;
                o0 o0Var = this.f280288a;
                switch (iOptInt) {
                    case 1:
                        o0Var.k(zOptBoolean);
                        break;
                    case 2:
                        o0Var.l(jSONObject.optInt("businessType"), zOptBoolean);
                        break;
                    case 3:
                        o0Var.i(zOptBoolean);
                        break;
                    case 4:
                        ci4.i iVar = o0Var.f280298c;
                        if (iVar != null) {
                            String value = String.valueOf(zOptBoolean);
                            kotlin.jvm.internal.o.g(value, "value");
                            ci4.e eVar = (ci4.e) ((ci4.p) iVar).f23941e;
                            eVar.getClass();
                            eVar.f23915a.e("isAISearchVisible", value);
                        }
                        ki4.y yVar = o0Var.f280296a;
                        ki4.v vVarA = yVar.a();
                        if (!zOptBoolean) {
                            boolean z16 = x8.f182599a;
                            jCurrentTimeMillis = System.currentTimeMillis();
                        }
                        vVarA.f290468a.put("hideAiSearch", jCurrentTimeMillis);
                        yVar.a().a();
                        break;
                    case 5:
                        ci4.i iVar2 = o0Var.f280298c;
                        if (iVar2 != null) {
                            String value2 = String.valueOf(zOptBoolean);
                            kotlin.jvm.internal.o.g(value2, "value");
                            ci4.e eVar2 = (ci4.e) ((ci4.p) iVar2).f23941e;
                            eVar2.getClass();
                            eVar2.f23915a.e("isYuanbaoVisible", value2);
                        }
                        ki4.y yVar2 = o0Var.f280296a;
                        ki4.v vVarA2 = yVar2.a();
                        if (!zOptBoolean) {
                            boolean z17 = x8.f182599a;
                            jCurrentTimeMillis = System.currentTimeMillis();
                        }
                        vVarA2.f290468a.put("hideYuanbaoAd", jCurrentTimeMillis);
                        yVar2.a().a();
                        break;
                    case 6:
                        o0Var.j(zOptBoolean);
                        break;
                }
            }
        }
        return false;
    }
}
