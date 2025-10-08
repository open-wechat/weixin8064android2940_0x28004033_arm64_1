package m64;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.textstatus.ui.TextStatusEditActivity;
import com.tencent.mm.ui.component.UIComponent;
import f64.j;
import f64.k;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import lq1.v;
import oh5.l;
import ph5.c1;
import ph5.q0;
import s44.d1;

/* loaded from: classes7.dex */
public final class f extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public k f302899d;

    /* renamed from: e, reason: collision with root package name */
    public final qq1.c f302900e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f302899d = k.f226121g;
        this.f302900e = qq1.c.StatusPublishEditPage;
    }

    public final void B3(j clickOption) {
        o.g(clickOption, "clickOption");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        j jVar = j.f226114e;
        if (clickOption != jVar) {
            linkedHashMap.put("status_edit_2ensure_panel_opt", Integer.valueOf(clickOption.f226118d));
        }
        AppCompatActivity activity = getActivity();
        TextStatusEditActivity textStatusEditActivity = activity instanceof TextStatusEditActivity ? (TextStatusEditActivity) activity : null;
        d1 d1Var = textStatusEditActivity != null ? textStatusEditActivity.f163664r1 : null;
        l[] lVarArr = new l[2];
        String str = d1Var != null ? d1Var.G : null;
        if (str == null) {
            str = "";
        }
        lVarArr[0] = new l("status_clipostid", str);
        String str2 = d1Var != null ? d1Var.f218984h : null;
        lVarArr[1] = new l("status_sessionid", str2 != null ? str2 : "");
        ((kq1.a) ((v) n0.c(v.class))).yc("status_edit_2ensure_panel", clickOption != jVar ? "view_clk" : "view_exp", c1.l(c1.j(lVarArr), linkedHashMap), 33629);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        v vVar = (v) n0.c(v.class);
        if (vVar != null) {
            kq1.a aVar = (kq1.a) vVar;
            aVar.Kd(getActivity(), this.f302900e.f339014d);
            aVar.ae(getActivity(), 12, 33629);
            aVar.da(getActivity(), new e(this));
        }
        AppCompatActivity activity = getActivity();
        TextStatusEditActivity textStatusEditActivity = activity instanceof TextStatusEditActivity ? (TextStatusEditActivity) activity : null;
        if (textStatusEditActivity != null) {
            View view = textStatusEditActivity.btnBack;
            if (view == null) {
                o.o("btnBack");
                throw null;
            }
            kq1.a aVar2 = (kq1.a) ((v) n0.c(v.class));
            aVar2.pe(view, "status_page_x");
            aVar2.ae(view, 40, 33629);
            AppCompatActivity activity2 = getActivity();
            TextStatusEditActivity textStatusEditActivity2 = activity2 instanceof TextStatusEditActivity ? (TextStatusEditActivity) activity2 : null;
            d1 d1Var = textStatusEditActivity2 != null ? textStatusEditActivity2.f163664r1 : null;
            q0 q0Var = q0.f327432d;
            l[] lVarArr = new l[2];
            String str = d1Var != null ? d1Var.G : null;
            if (str == null) {
                str = "";
            }
            lVarArr[0] = new l("status_clipostid", str);
            String str2 = d1Var != null ? d1Var.f218984h : null;
            lVarArr[1] = new l("status_sessionid", str2 != null ? str2 : "");
            Map mapL = c1.l(c1.j(lVarArr), q0Var);
            mapL.toString();
            aVar2.Xd(view, mapL);
        }
    }
}
