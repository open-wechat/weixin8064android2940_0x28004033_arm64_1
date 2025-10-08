package cc2;

import android.os.Bundle;
import com.tencent.mm.R;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;

/* loaded from: classes.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f22046d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p8 f22047e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c1 f22048f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ us4.n f22049g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(boolean z16, p8 p8Var, c1 c1Var, us4.n nVar) {
        super(2);
        this.f22046d = z16;
        this.f22047e = p8Var;
        this.f22048f = c1Var;
        this.f22049g = nVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean z16 = this.f22046d;
        String string = z16 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dx_) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dx8);
        kotlin.jvm.internal.o.d(string);
        p8 p8Var = this.f22047e;
        kotlin.jvm.internal.o.d(z16 ? p8Var.f22521d.getResources().getString(R.string.f47502dn5) : p8Var.f22521d.getResources().getString(R.string.f47500dn3));
        if (zBooleanValue) {
            ((zd2.d4) p8Var.c(zd2.d4.class)).E = z16 ? 1 : 0;
            c1 c1Var = this.f22048f;
            if (c1Var.f209954b == 1) {
                Integer num = 1;
                int i16 = z16 ? 9 : 8;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("element", 6);
                if (num != null) {
                    num.intValue();
                    jSONObject.put("type", num.intValue());
                }
                jSONObject.put("sub_element", 6);
                jSONObject.put("sub_type", i16);
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                qa qaVar = (qa) mVarC;
                yc2.a1 a1Var = yc2.a1.f433727e;
                qa.wf(qaVar, 37L, jSONObject.toString(), null, 4, null);
            } else {
                bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                qa qaVar2 = (qa) mVarC2;
                yc2.i4 i4Var = yc2.i4.f434013p1;
                JSONObject jSONObject2 = new JSONObject();
                yc2.c1[] c1VarArr = yc2.c1.f433768d;
                jSONObject2.put("type", z16 ? "0" : "1");
                qa.L6(qaVar2, i4Var, jSONObject2.toString(), null, 4, null);
            }
            ld2.g2 g2Var = ld2.g2.f297647a;
            int i17 = p8Var.f22519c;
            int i18 = c1Var.f209954b;
            if (z16) {
                g2Var.f("enableLinkMic", ((zd2.v0) p8Var.c(zd2.v0.class)).f444195p);
                Bundle bundle = new Bundle();
                bundle.putBoolean("PARAM_FINDER_LIVE_LINK_MIC_ENABLE", true);
                p8Var.j(aj0.b.B3, bundle);
                if (i17 == 1) {
                    if (i18 == 1) {
                        bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
                        kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                        qa qaVar3 = (qa) mVarC3;
                        yc2.a1 a1Var2 = yc2.a1.f433727e;
                        yc2.n2 n2Var = yc2.n2.f434156e;
                        qa.wf(qaVar3, 15L, String.valueOf(1), null, 4, null);
                    } else {
                        bv4.m mVarC4 = bv4.n0.c(yc2.h0.class);
                        kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
                        qa qaVar4 = (qa) mVarC4;
                        yc2.i4 i4Var2 = yc2.i4.f434028x;
                        yc2.n2 n2Var2 = yc2.n2.f434156e;
                        qa.L6(qaVar4, i4Var2, String.valueOf(1), null, 4, null);
                    }
                }
            } else {
                g2Var.f("disableLinkMic", ((zd2.v0) p8Var.c(zd2.v0.class)).f444195p);
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("PARAM_FINDER_LIVE_LINK_MIC_ENABLE", false);
                p8Var.j(aj0.b.B3, bundle2);
                if (i17 == 1) {
                    if (i18 == 1) {
                        bv4.m mVarC5 = bv4.n0.c(yc2.h0.class);
                        kotlin.jvm.internal.o.f(mVarC5, "getService(...)");
                        qa qaVar5 = (qa) mVarC5;
                        yc2.a1 a1Var3 = yc2.a1.f433727e;
                        yc2.n2 n2Var3 = yc2.n2.f434156e;
                        qa.wf(qaVar5, 15L, String.valueOf(2), null, 4, null);
                    } else {
                        bv4.m mVarC6 = bv4.n0.c(yc2.h0.class);
                        kotlin.jvm.internal.o.f(mVarC6, "getService(...)");
                        qa qaVar6 = (qa) mVarC6;
                        yc2.i4 i4Var3 = yc2.i4.f434028x;
                        yc2.n2 n2Var4 = yc2.n2.f434156e;
                        qa.L6(qaVar6, i4Var3, String.valueOf(2), null, 4, null);
                    }
                }
            }
            if (c1Var.k()) {
                bv4.m mVarC7 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC7, "getService(...)");
                qa.j5((qa) mVarC7, z16 ? yc2.q1.F : yc2.q1.G, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
            }
        } else {
            tw4.u7.b(p8Var.f22521d, string + com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.cud));
        }
        this.f22049g.a(Boolean.valueOf(zBooleanValue));
        return oh5.f0.f319900a;
    }
}
