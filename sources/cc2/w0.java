package cc2;

import android.content.res.Resources;
import android.os.Bundle;
import com.tencent.mm.R;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;

/* loaded from: classes.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f22730d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p8 f22731e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f22732f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ us4.n f22733g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(boolean z16, p8 p8Var, y0 y0Var, us4.n nVar) {
        super(2);
        this.f22730d = z16;
        this.f22731e = p8Var;
        this.f22732f = y0Var;
        this.f22733g = nVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException, Resources.NotFoundException {
        Resources resources;
        int i16;
        int i17;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        p8 p8Var = this.f22731e;
        boolean z16 = this.f22730d;
        if (zBooleanValue) {
            kotlin.jvm.internal.o.d(z16 ? p8Var.f22521d.getResources().getString(R.string.dwn) : p8Var.f22521d.getResources().getString(R.string.dww));
            y0 y0Var = this.f22732f;
            if (y0Var.k()) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("PARAM_FINDER_LIVE_LIKE_ENABLE", z16);
                p8Var.j(aj0.b.f3769i4, bundle);
            }
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.j5((qa) mVarC, z16 ? yc2.q1.f434273J : yc2.q1.K, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(y0Var.k() ? yc2.p1.f434240f : yc2.p1.f434239e), null, null, null, null, false, 124, null);
            if (p8Var.f22519c == 1) {
                bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                qa qaVar = (qa) mVarC2;
                yc2.i4 i4Var = yc2.i4.f433996J;
                yc2.l2[] l2VarArr = yc2.l2.f434083d;
                qa.L6(qaVar, i4Var, z16 ? String.valueOf(1) : String.valueOf(2), null, 4, null);
                if (y0Var.k()) {
                    Integer num = 1;
                    i17 = z16 ? 2 : 3;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("element", 6);
                    if (num != null) {
                        num.intValue();
                        jSONObject.put("type", num.intValue());
                    }
                    jSONObject.put("sub_element", 4);
                    jSONObject.put("sub_type", i17);
                    bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                    qa.L6((qa) mVarC3, yc2.i4.f434030x1, jSONObject.toString(), null, 4, null);
                } else {
                    Integer num2 = 1;
                    i17 = z16 ? 2 : 3;
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("element", 6);
                    if (num2 != null) {
                        num2.intValue();
                        jSONObject2.put("type", num2.intValue());
                    }
                    jSONObject2.put("sub_element", 4);
                    jSONObject2.put("sub_type", i17);
                    bv4.m mVarC4 = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
                    qa qaVar2 = (qa) mVarC4;
                    yc2.a1 a1Var = yc2.a1.f433727e;
                    qa.wf(qaVar2, 37L, jSONObject2.toString(), null, 4, null);
                }
            }
        } else {
            if (z16) {
                resources = p8Var.f22521d.getResources();
                i16 = R.string.dwm;
            } else {
                resources = p8Var.f22521d.getResources();
                i16 = R.string.dwv;
            }
            String string = resources.getString(i16);
            kotlin.jvm.internal.o.d(string);
            tw4.u7.b(p8Var.f22521d, string + com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.cud));
        }
        this.f22733g.a(Boolean.valueOf(zBooleanValue));
        return oh5.f0.f319900a;
    }
}
