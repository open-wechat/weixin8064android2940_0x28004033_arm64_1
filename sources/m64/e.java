package m64;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.textstatus.ui.TextStatusEditActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.c1;
import s44.d1;

/* loaded from: classes7.dex */
public final class e implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ f f302898a;

    public e(f fVar) {
        this.f302898a = fVar;
    }

    @Override // tq1.a
    public final Map b(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zB = o.b(str, "page_out");
        f fVar = this.f302898a;
        if (zB) {
            linkedHashMap.put("status_page_exit_type", Integer.valueOf(fVar.f302899d.f226123d));
        }
        AppCompatActivity activity = fVar.getActivity();
        TextStatusEditActivity textStatusEditActivity = activity instanceof TextStatusEditActivity ? (TextStatusEditActivity) activity : null;
        d1 d1Var = textStatusEditActivity != null ? textStatusEditActivity.f163664r1 : null;
        l[] lVarArr = new l[2];
        String str2 = d1Var != null ? d1Var.G : null;
        if (str2 == null) {
            str2 = "";
        }
        lVarArr[0] = new l("status_clipostid", str2);
        String str3 = d1Var != null ? d1Var.f218984h : null;
        lVarArr[1] = new l("status_sessionid", str3 != null ? str3 : "");
        Map mapL = c1.l(c1.j(lVarArr), linkedHashMap);
        mapL.toString();
        return mapL;
    }
}
