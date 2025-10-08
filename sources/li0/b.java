package li0;

import gl.d4;
import kotlin.jvm.internal.o;
import lf0.e;
import lf0.g;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f298268a = new b();

    public final a a(String sei) {
        o.g(sei, "sei");
        g gVar = new g(sei);
        e eVarF = gVar.f("ga");
        g gVarK = eVarF != null ? eVarF.k(0) : null;
        String strOptString = gVar.optString("gs");
        if (gVarK == null) {
            o.d(strOptString);
            if (strOptString.length() == 0) {
                return null;
            }
        }
        String strOptString2 = gVar.optString("u");
        float fOptDouble = (float) gVar.optDouble("a");
        String strOptString3 = gVarK != null ? gVarK.optString(d4.COL_ID) : null;
        String str = strOptString3 == null ? "" : strOptString3;
        String strOptString4 = gVarK != null ? gVarK.optString("i") : null;
        String str2 = strOptString4 == null ? "" : strOptString4;
        float fOptDouble2 = gVarK != null ? (float) gVarK.optDouble("x") : 0.0f;
        float fOptDouble3 = gVarK != null ? (float) gVarK.optDouble("y") : 0.0f;
        float fOptDouble4 = gVarK != null ? (float) gVarK.optDouble("r") : 0.0f;
        float fOptDouble5 = gVarK != null ? (float) gVarK.optDouble("s") : 0.0f;
        String strOptString5 = gVarK != null ? gVarK.optString("g") : null;
        String str3 = strOptString5 == null ? "" : strOptString5;
        o.d(strOptString2);
        o.d(strOptString);
        return new a(strOptString2, fOptDouble, str, str2, fOptDouble2, fOptDouble3, fOptDouble4, fOptDouble5, str3, strOptString);
    }
}
