package f72;

import android.graphics.Point;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import ei0.v0;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import qb2.nc;
import yc2.i4;

/* loaded from: classes.dex */
public final class q0 extends x {

    /* renamed from: d, reason: collision with root package name */
    public final String f226319d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f226320e;

    /* renamed from: f, reason: collision with root package name */
    public int f226321f;

    /* renamed from: g, reason: collision with root package name */
    public int f226322g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(y62.k controller, com.tencent.mm.plugin.lite.s liteAppStore) {
        super(controller, liteAppStore);
        kotlin.jvm.internal.o.g(controller, "controller");
        kotlin.jvm.internal.o.g(liteAppStore, "liteAppStore");
        this.f226319d = "GamePendantSetSize";
        this.f226320e = true;
    }

    @Override // f72.x
    public boolean d(long j16, String str, Object obj, int i16) throws JSONException {
        qi0.n nVarM;
        qi0.q qVar = null;
        JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        if (jSONObject != null) {
            int iB = is4.a.b(a3.f181960a, jSONObject.getInt("width"));
            int iB2 = is4.a.b(a3.f181960a, jSONObject.getInt("height"));
            String str2 = "width:" + iB + ", height:" + iB2 + ", Density:" + is4.a.g(a3.f181960a);
            String str3 = this.f226319d;
            m2.j(str3, str2, null);
            if (this.f226320e) {
                this.f226321f = iB;
                this.f226322g = iB2;
                this.f226320e = false;
            } else if (iB >= this.f226321f || iB2 >= this.f226322g) {
                m2.j(str3, "ANCHOR_SCREEN_CAST_LITEAPP 2", null);
                bv4.m mVarC = bv4.n0.c(qa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                qa qaVar = (qa) mVarC;
                i4 i4Var = i4.N1;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("type", 2);
                qa.L6(qaVar, i4Var, jSONObject2.toString(), null, 4, null);
            } else {
                m2.j(str3, "ANCHOR_SCREEN_CAST_LITEAPP 3", null);
                bv4.m mVarC2 = bv4.n0.c(qa.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                qa qaVar2 = (qa) mVarC2;
                i4 i4Var2 = i4.N1;
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("type", 3);
                qa.L6(qaVar2, i4Var2, jSONObject3.toString(), null, 4, null);
            }
            nc ncVar = nc.f334681a;
            v0 v0Var = nc.f334685c;
            if (v0Var != null && (nVarM = v0Var.M()) != null) {
                qVar = nVarM.f337211g;
            }
            if (qVar != null) {
                qVar.f337222b = new Point(iB, iB2);
            }
            nc.o0(ncVar, -1, null, null, null, false, 30, null);
        }
        return false;
    }

    @Override // f72.x
    public String e() {
        return "setSize";
    }
}
