package f64;

import com.tencent.mm.sdk.platformtools.m2;
import ja0.i0;
import ph5.c0;
import r44.f0;

/* loaded from: classes10.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f226103a = new b();

    public final String a(long j16, int i16, boolean z16) {
        m2.j("MicroMsg.TextStatus.ActionResult", "getActionResultJsonString() called with: redDotType = " + j16 + ", btnStyle = " + i16 + " hasNotifyRedDot:" + z16, null);
        try {
            a aVar = new a();
            f0 f0Var = f0.f341985a;
            b64.f fVarM = f0Var.M(tf1.a.a());
            if (fVarM != null) {
                String field_StatusID = fVarM.field_StatusID;
                kotlin.jvm.internal.o.f(field_StatusID, "field_StatusID");
                aVar.o(field_StatusID);
            }
            w54.b bVarK = f0Var.k();
            int i17 = 1;
            if (bVarK.a() == 1) {
                aVar.k(bVarK.f389063b);
                aVar.m(0);
                if (!z16) {
                    i17 = 0;
                }
                aVar.p(i17);
            } else {
                if (fVarM != null) {
                    j54.a aVarH = f0Var.H();
                    String strC = b64.c.c(i0.x(fVarM, false, 1, null));
                    String strA = tf1.a.a();
                    kotlin.jvm.internal.o.f(strA, "username(...)");
                    aVar.m(aVarH.v(strC, c0.d(strA)).size());
                } else if (i16 == 1 || i16 == 2) {
                    aVar.m(j54.a.b(f0Var.H(), null, 1, null));
                } else {
                    aVar.m(0);
                }
                if (j16 == 1) {
                    aVar.p(1);
                } else {
                    aVar.p(0);
                }
            }
            String string = aVar.toJson().toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return string;
        } catch (Exception e16) {
            m2.n("MicroMsg.TextStatus.ActionResult", e16, "Error", new Object[0]);
            return "";
        }
    }
}
