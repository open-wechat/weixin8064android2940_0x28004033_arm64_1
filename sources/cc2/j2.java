package cc2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import dz0.pa;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;

/* loaded from: classes.dex */
public final class j2 extends dc2.g {

    /* renamed from: h */
    public final int f22348h;

    /* renamed from: i */
    public final String f22349i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22348h = helper.U;
        this.f22349i = "";
    }

    @Override // dc2.e
    public String g() {
        return this.f22349i;
    }

    @Override // dc2.e
    public boolean l() {
        md2.k4 k4Var = md2.k4.f304092a;
        p8 p8Var = this.f209953a;
        return k4Var.C1(p8Var.f22517b) && ((zd2.v0) p8Var.f22517b.a(zd2.v0.class)).X4 != null;
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        int i16 = this.f209954b;
        Integer numValueOf = Integer.valueOf(i16 == 0 ? 2 : i16 == 3 ? 1 : -1);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("element", 11);
        jSONObject.put("type", 1);
        if (numValueOf == null || numValueOf.intValue() != -1) {
            jSONObject.put("userType", numValueOf);
        }
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.L6((qa) mVarC, yc2.i4.f434030x1, jSONObject.toString(), null, 4, null);
        String string = p8Var.f22521d.getResources().getString(R.string.m98);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        p(menu, this.f22348h, string, R.raw.icons_outlined_bellring_close);
    }

    @Override // dc2.g
    public int u() {
        return this.f22348h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) throws JSONException {
        Object objG;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        int i16 = this.f209954b;
        Integer numValueOf = Integer.valueOf(i16 == 0 ? 2 : i16 == 3 ? 1 : -1);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("element", 11);
        jSONObject.put("type", 2);
        if (numValueOf == null || numValueOf.intValue() != -1) {
            jSONObject.put("userType", numValueOf);
        }
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.L6((qa) mVarC, yc2.i4.f434030x1, jSONObject.toString(), null, 4, null);
        StringBuilder sb6 = new StringBuilder("triggerInfo = ");
        p8 p8Var2 = this.f209953a;
        FinderJumpInfo finderJumpInfo = ((zd2.v0) p8Var2.f22517b.a(zd2.v0.class)).X4;
        if (finderJumpInfo == null || (objG = ah0.b0.g(finderJumpInfo)) == null) {
            objG = "null";
        }
        sb6.append(objG);
        String string = sb6.toString();
        int i17 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, string, null);
        FinderJumpInfo finderJumpInfo2 = ((zd2.v0) p8Var2.f22517b.a(zd2.v0.class)).X4;
        if (finderJumpInfo2 != null) {
            ((dz0.d2) ((pa) bv4.n0.c(pa.class))).Nc(p8Var2.f22521d, finderJumpInfo2, null);
        }
    }
}
