package c35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.MultiSelectContactsReportStruct;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class s0 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f19432d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f19433e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f19434f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f19435g;

    /* renamed from: h, reason: collision with root package name */
    public int f19436h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f19437i;

    /* renamed from: m, reason: collision with root package name */
    public int f19438m;

    /* renamed from: n, reason: collision with root package name */
    public int f19439n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f19440o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        oh5.h.a(new r0(this));
        this.f19432d = oh5.h.a(new q0(this));
        this.f19433e = oh5.h.a(new o0(this));
        this.f19434f = oh5.h.a(new p0(this));
        this.f19435g = oh5.h.a(new n0(this));
        this.f19440o = new ArrayList();
    }

    public static final MultiSelectContactsReportStruct I3(s0 s0Var, int i16, int i17, int i18) {
        int iIntValue = ((Number) ((oh5.n) s0Var.f19434f).getValue()).intValue();
        String str = (String) ((oh5.n) s0Var.f19432d).getValue();
        kotlin.jvm.internal.o.f(str, "<get-sessionId>(...)");
        MultiSelectContactsReportStruct multiSelectContactsReportStruct = new MultiSelectContactsReportStruct();
        multiSelectContactsReportStruct.f56448e = 1;
        multiSelectContactsReportStruct.f56449f = i16;
        multiSelectContactsReportStruct.f56450g = iIntValue;
        multiSelectContactsReportStruct.f56451h = multiSelectContactsReportStruct.b("friend_selector_page_sessionid", str, true);
        multiSelectContactsReportStruct.f56453j = i17;
        multiSelectContactsReportStruct.f56454k = i18;
        return multiSelectContactsReportStruct;
    }

    public static final void J3(s0 s0Var, int i16, int i17) {
        kz2.q qVar = kz2.q.f294672a;
        int iIntValue = ((Number) ((oh5.n) s0Var.f19433e).getValue()).intValue();
        int iIntValue2 = ((Number) ((oh5.n) s0Var.f19434f).getValue()).intValue();
        String str = (String) ((oh5.n) s0Var.f19432d).getValue();
        kotlin.jvm.internal.o.f(str, "<get-sessionId>(...)");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("bottom_panel_omit_cnt", s0Var.f19438m);
        jSONObject.put("if_extend_panel", s0Var.f19437i ? 1 : 0);
        jSONObject.put("half_panel_omit_cnt", s0Var.f19439n);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        int i18 = s0Var.f19436h;
        oh5.g gVar = s0Var.f19435g;
        qVar.a(i16, 1, iIntValue, iIntValue2, str, string, i18, 0, ((Number) ((oh5.n) gVar).getValue()).intValue(), i17 + ((Number) ((oh5.n) gVar).getValue()).intValue());
        ArrayList arrayList = s0Var.f19440o;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((MultiSelectContactsReportStruct) it.next()).f56447d = i16;
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            MultiSelectContactsReportStruct multiSelectContactsReportStruct = (MultiSelectContactsReportStruct) it5.next();
            multiSelectContactsReportStruct.k();
            String strN = multiSelectContactsReportStruct.n();
            kotlin.jvm.internal.o.f(strN, "toShowString(...)");
            m2.j("MicroMsg.SelectContactReporter", "report%s %s", 29308, wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null) {
            baseMvvmActivityC3.setActionbarColor(getResources().getColor(R.color.BW_93));
        }
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new m0(this));
        }
    }
}
