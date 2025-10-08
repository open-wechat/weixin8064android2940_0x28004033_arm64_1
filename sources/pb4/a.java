package pb4;

import bv4.n0;
import by1.g;
import com.tencent.mm.autogen.mmdata.rpt.FinderPageExposeStruct;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.f0;
import k00.f;
import kotlin.jvm.internal.o;
import l00.e;
import org.json.JSONObject;
import wk5.i0;
import wq4.al2;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a */
    public static final a f326499a = new a();

    public static void a(a aVar, int i16, int i17, long j16, int i18, JSONObject jSONObject, String str, al2 al2Var, int i19, Object obj) {
        if ((i19 & 4) != 0) {
            j16 = 0;
        }
        if ((i19 & 8) != 0) {
            i18 = -1;
        }
        if ((i19 & 16) != 0) {
            jSONObject = null;
        }
        if ((i19 & 32) != 0) {
            str = null;
        }
        if ((i19 & 64) != 0) {
            al2Var = null;
        }
        aVar.getClass();
        FinderPageExposeStruct finderPageExposeStruct = new FinderPageExposeStruct();
        finderPageExposeStruct.w(((g) ((f0) n0.c(f0.class))).ya());
        finderPageExposeStruct.q(String.valueOf(i16));
        finderPageExposeStruct.f54628g = i17;
        finderPageExposeStruct.r(String.valueOf(System.currentTimeMillis()));
        finderPageExposeStruct.t(((f) ((e) n0.c(e.class))).Ca());
        finderPageExposeStruct.f54634m = j16;
        finderPageExposeStruct.u(str != null ? i0.r(str, ",", ";", false) : "");
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (i18 != -1 && i17 == 1) {
            jSONObject.put("nextstep", i18);
        }
        if (al2Var != null) {
            finderPageExposeStruct.s(al2Var.getString(1));
            finderPageExposeStruct.p(al2Var.getString(2));
            finderPageExposeStruct.v(String.valueOf(al2Var.getInteger(7)));
        }
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        finderPageExposeStruct.x(i0.r(string, ",", ";", false));
        finderPageExposeStruct.k();
        m2.j("MicroMsg.FinderReport21874", "FinderReport21874 report scene:" + i16 + " eventCode:" + i17, null);
    }
}
