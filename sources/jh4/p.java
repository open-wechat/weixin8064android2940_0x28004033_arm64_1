package jh4;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.yw6;

/* loaded from: classes6.dex */
public final class p implements h3 {

    /* renamed from: d */
    public final /* synthetic */ q f280094d;

    /* renamed from: e */
    public final /* synthetic */ String f280095e;

    public p(q qVar, String str) {
        this.f280094d = qVar;
        this.f280095e = str;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) throws JSONException {
        q qVar = this.f280094d;
        m2.j(qVar.f280077c, "videoPreloadCgi callback " + i16 + '/' + i16 + ' ' + str, null);
        if (i16 != 0 || i17 != 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errMsg", "fail");
            jSONObject.put("errCode", i17);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            c.v((c) qVar.f280076b, this.f280095e, string, null, 4, null);
            return 0;
        }
        String str2 = qVar.f280077c;
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        if (fVar instanceof yw6) {
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("errMsg", "ok");
        jSONObject2.put("errCode", i17);
        com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
        yw6 yw6Var = fVar2 instanceof yw6 ? (yw6) fVar2 : null;
        String str3 = yw6Var != null ? yw6Var.f415596d : null;
        if (str3 == null) {
            str3 = "{}";
        }
        try {
            jSONObject2.put("data", new JSONObject(str3));
        } catch (Exception unused) {
            jSONObject2.put("data", str3);
        }
        String string2 = jSONObject2.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        c.v((c) qVar.f280076b, this.f280095e, string2, null, 4, null);
        return 0;
    }
}
