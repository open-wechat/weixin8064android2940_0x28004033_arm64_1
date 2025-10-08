package n64;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.textstatus.ui.TextStatusDoWhatActivityV2;
import com.tencent.mm.ui.component.UIComponent;
import f64.h;
import f64.k;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.o;
import lq1.v;
import oh5.g;
import oh5.l;
import oh5.n;
import ph5.c1;
import ph5.q0;
import s44.d1;

/* loaded from: classes7.dex */
public final class e extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final String f309172d;

    /* renamed from: e, reason: collision with root package name */
    public k f309173e;

    /* renamed from: f, reason: collision with root package name */
    public final qq1.c f309174f;

    /* renamed from: g, reason: collision with root package name */
    public final g f309175g;

    /* renamed from: h, reason: collision with root package name */
    public h f309176h;

    /* renamed from: i, reason: collision with root package name */
    public LinkedList f309177i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f309172d = "MicroMsg.TextStatusPublishIconPickerReportUIC";
        this.f309173e = k.f226121g;
        this.f309174f = qq1.c.StatusPublishIconPickerPage;
        this.f309175g = oh5.h.a(new d(this));
        this.f309176h = new h(0, 0, 0, null, null, 31, null);
        this.f309177i = new LinkedList();
    }

    public final TextStatusDoWhatActivityV2 B3() {
        AppCompatActivity activity = getActivity();
        if (activity instanceof TextStatusDoWhatActivityV2) {
            return (TextStatusDoWhatActivityV2) activity;
        }
        return null;
    }

    public final d1 C3() {
        g gVar = this.f309175g;
        if (((d1) ((n) gVar).getValue()) != null) {
            return (d1) ((n) gVar).getValue();
        }
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2B3 = B3();
        if (textStatusDoWhatActivityV2B3 != null) {
            return textStatusDoWhatActivityV2B3.f163605o;
        }
        return null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        View tvOk;
        v vVar;
        TextView tvInputTips;
        v vVar2 = (v) n0.c(v.class);
        if (vVar2 != null) {
            kq1.a aVar = (kq1.a) vVar2;
            aVar.Kd(getActivity(), this.f309174f.f339014d);
            aVar.ae(getActivity(), 12, 33629);
            aVar.da(getActivity(), new a(this));
        }
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2B3 = B3();
        if (textStatusDoWhatActivityV2B3 != null) {
            View viewR6 = textStatusDoWhatActivityV2B3.R6();
            kq1.a aVar2 = (kq1.a) ((v) n0.c(v.class));
            aVar2.pe(viewR6, "status_page_x");
            aVar2.ae(viewR6, 40, 33629);
            d1 d1VarC3 = C3();
            q0 q0Var = q0.f327432d;
            l[] lVarArr = new l[2];
            String str = d1VarC3 != null ? d1VarC3.G : null;
            if (str == null) {
                str = "";
            }
            lVarArr[0] = new l("status_clipostid", str);
            String str2 = d1VarC3 != null ? d1VarC3.f218984h : null;
            lVarArr[1] = new l("status_sessionid", str2 != null ? str2 : "");
            Map mapL = c1.l(c1.j(lVarArr), q0Var);
            mapL.toString();
            aVar2.Xd(viewR6, mapL);
        }
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2B32 = B3();
        if (textStatusDoWhatActivityV2B32 != null && (tvInputTips = textStatusDoWhatActivityV2B32.S6().getTvInputTips()) != null) {
            kq1.a aVar3 = (kq1.a) ((v) n0.c(v.class));
            aVar3.pe(tvInputTips, "fill_in_status_word_button");
            aVar3.ae(tvInputTips, 32, 33629);
            aVar3.da(getActivity(), new b(this));
        }
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2B33 = B3();
        if (textStatusDoWhatActivityV2B33 == null || (tvOk = textStatusDoWhatActivityV2B33.S6().getTvOk()) == null || (vVar = (v) n0.c(v.class)) == null) {
            return;
        }
        kq1.a aVar4 = (kq1.a) vVar;
        aVar4.pe(tvOk, "custom_status_panel_confirm_btn");
        aVar4.Cd(tvOk, 160, new c(this));
    }
}
