package n64;

import java.util.LinkedHashMap;
import java.util.Map;
import oh5.l;
import ph5.c1;
import s44.d1;

/* loaded from: classes7.dex */
public final class b implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ e f309169a;

    public b(e eVar) {
        this.f309169a = eVar;
    }

    @Override // tq1.a
    public final Map b(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        e eVar = this.f309169a;
        d1 d1VarC3 = eVar.C3();
        l[] lVarArr = new l[2];
        String str2 = d1VarC3 != null ? d1VarC3.G : null;
        if (str2 == null) {
            str2 = "";
        }
        lVarArr[0] = new l("status_clipostid", str2);
        String str3 = d1VarC3 != null ? d1VarC3.f218984h : null;
        lVarArr[1] = new l("status_sessionid", str3 != null ? str3 : "");
        Map mapL = c1.l(c1.j(lVarArr), linkedHashMap);
        String str4 = eVar.f309172d;
        mapL.toString();
        return mapL;
    }
}
