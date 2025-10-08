package p62;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class p8 {

    /* renamed from: a */
    public static final p8 f325054a = new p8();

    /* renamed from: b */
    public static int f325055b;

    public static /* synthetic */ void b(p8 p8Var, int i16, int i17, int i18, boolean z16, int i19, Object obj) throws JSONException {
        if ((i19 & 4) != 0) {
            i18 = 0;
        }
        if ((i19 & 8) != 0) {
            z16 = false;
        }
        p8Var.a(i16, i17, i18, z16);
    }

    public final void a(int i16, int i17, int i18, boolean z16) throws JSONException {
        boolean zA1 = md2.k4.f304092a.A1();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePauseReportHelper", "report curType:" + f325055b + " type:" + i16 + ",time:" + i17 + ", uiState:" + i18 + ", miniWindow:" + z16 + ", isAnchor:" + zA1, null);
        if (zA1 || i16 == f325055b) {
            return;
        }
        if (i16 != 3 || ah0.v.y(i18, 524288) || ah0.v.y(i18, 32) || ah0.v.y(i18, 64) || ah0.v.y(i18, 262144)) {
            f325055b = i16;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", i16);
            jSONObject.put("times", i17);
            yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            p0Var.getClass();
            yc2.p0.Ma(p0Var, yc2.q3.H, string, 0L, null, null, null, null, null, 252, null);
        }
    }
}
