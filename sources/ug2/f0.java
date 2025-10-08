package ug2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import dz0.d2;
import dz0.pa;
import g32.u4;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.p0;
import qb2.r9;
import qb2.t9;
import qb2.x9;
import qb2.y9;
import rg0.j1;
import sf2.j5;
import wq4.al2;
import wq4.p22;
import wq4.vc2;

/* loaded from: classes9.dex */
public abstract class f0 implements j5 {

    /* renamed from: d */
    public final p22 f372843d;

    /* renamed from: e */
    public final r9 f372844e;

    /* renamed from: f */
    public t9 f372845f;

    /* renamed from: g */
    public y9 f372846g;

    public f0(vc2 npsSurveyInfo, p22 container) {
        kotlin.jvm.internal.o.g(npsSurveyInfo, "npsSurveyInfo");
        kotlin.jvm.internal.o.g(container, "container");
        this.f372843d = container;
        try {
            this.f372844e = new r9(npsSurveyInfo);
        } catch (Exception e16) {
            this.f372844e = null;
            m2.e("FinderLiveQcPollActivityFeed", "init error: " + e16, null);
        }
        r9 r9Var = this.f372844e;
        this.f372845f = r9Var != null ? new t9(r9Var, null, 2, null) : null;
    }

    public final void a(Context context, int i16) {
        r9 r9Var;
        kotlin.jvm.internal.o.g(context, "context");
        try {
            t9 t9Var = this.f372845f;
            List listA = t9Var != null ? t9Var.a(Integer.valueOf(i16)) : p0.f327427d;
            if (listA.isEmpty()) {
                m2.s("FinderLiveQcPollActivityFeed", "createExtStatsFeed empty", null);
                return;
            }
            StringBuilder sb6 = new StringBuilder("commitActivity taskId: ");
            t9 t9Var2 = this.f372845f;
            sb6.append((t9Var2 == null || (r9Var = t9Var2.f334958a) == null) ? null : r9Var.f334871b);
            m2.j("FinderLiveQcPollActivityFeed", sb6.toString(), null);
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
            ((d2) ((pa) n0.c(pa.class))).getClass();
            j1.d().g(new u4(al2VarJ3, 18054, listA, (String) null));
            r9 r9Var2 = this.f372844e;
            this.f372845f = r9Var2 != null ? new t9(r9Var2, null, 2, null) : null;
            int i17 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.b(R.raw.check_mark_regular);
            b4Var.d(R.string.nlv);
            b4Var.c();
        } catch (Exception e16) {
            m2.e("FinderLiveQcPollActivityFeed", "commitActivity error: " + e16, null);
        }
    }

    public final void b(Context context, Iterable options) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(options, "options");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
        d05.z zVar2 = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        qh2.w wVar = (qh2.w) zVar2.a((AppCompatActivity) context).a(qh2.w.class);
        String string = al2VarJ3.getString(1);
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("select_options", ph5.n0.e0(options, "#", null, null, 0, null, d0.f372838d, 30, null));
        String string2 = jSONObject.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        wVar.D3(string, "square_nps_quest_unlike_half_screen", wk5.i0.r(string2, ",", ";", false));
    }

    public final void c(Context context) throws JSONException {
        x9 x9Var;
        List list;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
        d05.z zVar2 = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        qh2.w wVar = (qh2.w) zVar2.a((AppCompatActivity) context).a(qh2.w.class);
        String string = al2VarJ3.getString(1);
        JSONObject jSONObject = new JSONObject();
        y9 y9Var = this.f372846g;
        jSONObject.putOpt("options_list", (y9Var == null || (x9Var = y9Var.f335164c) == null || (list = x9Var.f335125e) == null) ? null : ph5.n0.e0(list, "#", null, null, 0, null, e0.f372841d, 30, null));
        String string2 = jSONObject.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        wVar.C3(null, string, "square_nps_quest_unlike_half_screen", wk5.i0.r(string2, ",", ";", false));
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return -1;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }
}
