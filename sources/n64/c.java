package n64;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import f64.h;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import lq1.v;
import oh5.l;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c1;
import ph5.q0;
import s44.d1;
import wk5.i0;

/* loaded from: classes7.dex */
public final class c implements oq1.b {

    /* renamed from: a */
    public final /* synthetic */ e f309170a;

    public c(e eVar) {
        this.f309170a = eVar;
    }

    @Override // oq1.b
    public final void a(long j16, String str, Map map) throws JSONException {
        String strR;
        boolean zB = o.b(str, "view_exp");
        e eVar = this.f309170a;
        if (zB) {
            eVar.getClass();
            v vVar = (v) n0.c(v.class);
            d1 d1VarC3 = eVar.C3();
            q0 q0Var = q0.f327432d;
            l[] lVarArr = new l[2];
            String str2 = d1VarC3 != null ? d1VarC3.G : null;
            if (str2 == null) {
                str2 = "";
            }
            lVarArr[0] = new l("status_clipostid", str2);
            String str3 = d1VarC3 != null ? d1VarC3.f218984h : null;
            if (str3 == null) {
                str3 = "";
            }
            lVarArr[1] = new l("status_sessionid", str3);
            ((kq1.a) vVar).yc("fill_in_status_word_button", "view_clk", c1.l(c1.j(lVarArr), q0Var), 33629);
            v vVar2 = (v) n0.c(v.class);
            qq1.c cVar = qq1.c.MainUI;
            d1 d1VarC32 = eVar.C3();
            l[] lVarArr2 = new l[2];
            String str4 = d1VarC32 != null ? d1VarC32.G : null;
            if (str4 == null) {
                str4 = "";
            }
            lVarArr2[0] = new l("status_clipostid", str4);
            String str5 = d1VarC32 != null ? d1VarC32.f218984h : null;
            lVarArr2[1] = new l("status_sessionid", str5 != null ? str5 : "");
            ((kq1.a) vVar2).qc(50145, "page_in", c1.l(c1.j(lVarArr2), q0Var), 33629);
            return;
        }
        if (o.b(str, "view_unexp")) {
            eVar.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            h hVar = eVar.f309176h;
            hVar.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clk_custom_icon_pv", hVar.f226108a);
            jSONObject.put("clk_fill_in_status_pv", hVar.f226112e.size());
            jSONObject.put("clk_cancel_pv", hVar.f226109b);
            jSONObject.put("clk_finish_pv", hVar.f226110c);
            try {
                String string = jSONObject.toString();
                o.f(string, "toString(...)");
                strR = i0.r(string, ",", ";", false);
            } catch (Exception e16) {
                m2.n(hVar.f226113f, e16, "json error", new Object[0]);
                strR = "";
            }
            linkedHashMap.put("customstatuspage_opt_cnt", strR);
            linkedHashMap.put("custom_icon_list", ph5.n0.e0(eVar.f309176h.f226111d, "##", null, null, 0, null, null, 62, null));
            linkedHashMap.put("custom_word_list", ph5.n0.e0(eVar.f309176h.f226112e, "##", null, null, 0, null, null, 62, null));
            v vVar3 = (v) n0.c(v.class);
            qq1.c cVar2 = qq1.c.MainUI;
            d1 d1VarC33 = eVar.C3();
            l[] lVarArr3 = new l[2];
            String str6 = d1VarC33 != null ? d1VarC33.G : null;
            if (str6 == null) {
                str6 = "";
            }
            lVarArr3[0] = new l("status_clipostid", str6);
            String str7 = d1VarC33 != null ? d1VarC33.f218984h : null;
            lVarArr3[1] = new l("status_sessionid", str7 != null ? str7 : "");
            ((kq1.a) vVar3).qc(50145, "page_out", c1.l(c1.j(lVarArr3), linkedHashMap), 33629);
            eVar.f309176h = new h(0, 0, 0, null, null, 31, null);
        }
    }
}
