package xh4;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.j0;
import bv4.n0;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.x7;
import java.util.HashSet;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.w8;
import wa0.h0;
import wq4.kq2;
import wq4.kr2;
import xa0.g0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lxh4/n;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "plugin-websearch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class n extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        StringBuilder sb6 = new StringBuilder("invoke, reqData: ");
        sb6.append(jSONObject != null ? jSONObject.toString() : null);
        m2.j("MicroMsg.LiteAppJsApiObserveUniformReddot", sb6.toString(), null);
        try {
            Object objC = c();
            if (!(objC instanceof AppCompatActivity)) {
                m2.e("MicroMsg.LiteAppJsApiObserveUniformReddot", "invoke, context is not an AppCompatActivity.", null);
                this.f134947f.a("context is not an AppCompatActivity.");
                return;
            }
            HashSet<String> hashSet = new HashSet();
            if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("paths")) != null) {
                if (!(jSONArrayOptJSONArray.length() > 0)) {
                    jSONArrayOptJSONArray = null;
                }
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i16 = 0; i16 < length; i16++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i16);
                        if (strOptString != null) {
                            hashSet.add(strOptString);
                        }
                    }
                }
            }
            com.tencent.mm.plugin.lite.api.o oVar = this.f134947f;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("retCode", 0);
            oVar.d(jSONObject2, false);
            m2.j("MicroMsg.LiteAppJsApiObserveUniformReddot", "invoke, observeUniformReddot: " + hashSet, null);
            if (kotlin.jvm.internal.o.b(this.f134946e.f335424b, "wxalite71e155e932f19de48da8333a8f225708")) {
                g0 g0Var = (g0) n0.c(g0.class);
                final long j16 = this.f134946e.f335423a;
                final h0 h0Var = (h0) g0Var;
                h0Var.getClass();
                x7 x7Var = (x7) ((w8) n0.c(w8.class));
                x7Var.Fa((androidx.lifecycle.y) objC, x7Var.sa(new di5.l() { // from class: wa0.h0$$a
                    @Override // di5.l
                    public final Object invoke(Object obj) {
                        com.tencent.mm.plugin.finder.extension.reddot.a aVar = (com.tencent.mm.plugin.finder.extension.reddot.a) obj;
                        h0 h0Var2 = h0Var;
                        h0Var2.getClass();
                        m2.j("MicroMsg.TopStoryUIService", "[TopStoryLiteApp]redDotObserver invoke() called with: result = [" + aVar + "]", null);
                        if (aVar != null && aVar.f99559c != null) {
                            h0Var2.sa(j16, "onUniformReddotDataChanged", u94.a.f371617a.a(aVar.f99561e).toJson());
                        }
                        return oh5.f0.f319900a;
                    }
                }));
                return;
            }
            androidx.lifecycle.y yVar = (androidx.lifecycle.y) objC;
            if (hashSet.isEmpty()) {
                return;
            }
            w8 w8Var = (w8) n0.c(w8.class);
            for (String str2 : hashSet) {
                j0 j0VarAa = ((x7) w8Var).aa(str2);
                if (j0VarAa != null) {
                    j0VarAa.observe(yVar, new m(this, str2));
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.LiteAppJsApiObserveUniformReddot", e16, "invoke", new Object[0]);
            this.f134947f.a("Error");
        }
    }

    public final dz2.a y(String str, ra raVar, kr2 kr2Var, int i16) {
        dz2.a aVarY;
        com.tencent.mm.protobuf.g byteString;
        try {
            dz2.a aVar = new dz2.a();
            String str2 = kr2Var.f403377i;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            aVar.s(str2);
            String field_tipsId = raVar.field_tipsId;
            kotlin.jvm.internal.o.f(field_tipsId, "field_tipsId");
            aVar.w(field_tipsId);
            aVar.t(kr2Var.f403372d);
            String str4 = kr2Var.f403374f;
            if (str4 == null) {
                str4 = "";
            }
            aVar.x(str4);
            String str5 = kr2Var.f403375g;
            if (str5 == null) {
                str5 = "";
            }
            aVar.p(str5);
            aVar.r(kr2Var.f403373e);
            kq2 kq2VarK0 = raVar.K0();
            String strI = (kq2VarK0 == null || (byteString = kq2VarK0.getByteString(4)) == null) ? null : byteString.i();
            if (strI != null) {
                str3 = strI;
            }
            aVar.o(str3);
            aVar.u(raVar.N.getInteger(9));
            if (!(str == null || str.length() == 0) && i16 > 0) {
                for (kr2 kr2Var2 : raVar.R0()) {
                    if (str.equals(kr2Var2.f403378m) && (aVarY = y(kr2Var2.f403377i, raVar, kr2Var2, i16 - 1)) != null) {
                        aVar.k().add(aVarY);
                    }
                }
            }
            return aVar;
        } catch (Exception e16) {
            m2.n("MicroMsg.LiteAppJsApiObserveUniformReddot", e16, "createRedDotDetail", new Object[0]);
            return null;
        }
    }
}
