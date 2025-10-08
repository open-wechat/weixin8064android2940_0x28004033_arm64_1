package cc2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONObject;
import pp2.qa;

/* loaded from: classes.dex */
public final class p6 extends dc2.g {

    /* renamed from: h, reason: collision with root package name */
    public final int f22511h;

    /* renamed from: i, reason: collision with root package name */
    public final String f22512i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p6(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22511h = helper.D;
        this.f22512i = "anchorlive.more.shareqrcode";
    }

    @Override // dc2.e
    public String g() {
        return this.f22512i;
    }

    @Override // dc2.e
    public boolean l() {
        return ah0.v.y(((zd2.v0) this.f209953a.c(zd2.v0.class)).G1, 16384);
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        int i16 = this.f22511h;
        MMActivity mMActivity = p8Var.f22521d;
        String string = mMActivity.getResources().getString(R.string.e_h);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        q(menu, i16, string, R.raw.icons_filled_qr_code, mMActivity.getResources().getColor(R.color.f35342m));
        JSONObject jSONObject = new JSONObject();
        yc2.v2[] v2VarArr = yc2.v2.f434639d;
        String string2 = jSONObject.put("type", 1).toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.L6((qa) mVarC, yc2.i4.f434025v1, string2, null, 4, null);
    }

    @Override // dc2.g
    public int u() {
        return this.f22511h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) {
        MMActivity mMActivity;
        d7 d7Var;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        p8 p8Var2 = this.f209953a;
        if (p8Var2 == null || (mMActivity = p8Var2.f22521d) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        yc2.v2[] v2VarArr = yc2.v2.f434639d;
        String string = jSONObject.put("type", 2).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.L6((qa) mVarC, yc2.i4.f434025v1, string, null, 4, null);
        e8 e8Var = p8Var.f22525f;
        if (e8Var == null || (d7Var = e8Var.f22200a) == null) {
            return;
        }
        d7.a(d7Var, null, null, new o6(mMActivity, p8Var, null), 3, null);
    }
}
