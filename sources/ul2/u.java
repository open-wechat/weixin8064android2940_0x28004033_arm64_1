package ul2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.List;
import nt0.kc;
import org.json.JSONArray;
import org.json.JSONObject;
import ph5.c0;
import rb2.z;
import wq4.ku2;

/* loaded from: classes7.dex */
public final class u {

    /* renamed from: a */
    public final MMActivity f374022a;

    /* renamed from: b */
    public final ku2 f374023b;

    /* renamed from: c */
    public final String f374024c;

    /* renamed from: d */
    public boolean f374025d;

    /* renamed from: e */
    public long f374026e;

    /* renamed from: f */
    public long f374027f;

    /* renamed from: g */
    public long f374028g;

    /* renamed from: h */
    public long f374029h;

    /* renamed from: i */
    public final List f374030i;

    /* renamed from: j */
    public final String f374031j;

    /* renamed from: k */
    public final JSONArray f374032k;

    public u(MMActivity context, ku2 wxaAdInfo) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(wxaAdInfo, "wxaAdInfo");
        this.f374022a = context;
        this.f374023b = wxaAdInfo;
        this.f374024c = "Finder.FinderLiveAdReporter";
        this.f374030i = c0.i("dismatch", "duplicate", "quality");
        this.f374031j = "good";
        this.f374032k = new JSONArray();
    }

    public final void a() {
        this.f374025d = true;
        this.f374026e = kc.c();
    }

    public final void b() {
        a();
        c(2020);
    }

    public final void c(int i16) {
        String str = this.f374024c;
        ku2 ku2Var = this.f374023b;
        try {
            String string = ku2Var.getString(5);
            if (string == null) {
                string = "";
            }
            JSONObject jSONObject = new JSONObject(string);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("weapp_extra_data");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            jSONObject.put("report_type", 2);
            jSONObject.put("report_link", ku2Var.getString(4));
            jSONObject.put("press_interval", 0);
            jSONObject.put("click_pos", i16);
            jSONObject.put("pos_x", 0);
            jSONObject.put("pos_y", 0);
            jSONObjectOptJSONObject.put("exp_time", this.f374027f);
            jSONObjectOptJSONObject.put("clk_time", kc.c());
            jSONObject.put("weapp_extra_data", jSONObjectOptJSONObject.toString());
            m2.j(str, "reportNormalAction " + i16, null);
            long j16 = this.f374029h;
            long j17 = this.f374028g;
            String string2 = jSONObject.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            new z(j16, j17, 1, string2).j().m(this.f374022a);
        } catch (Throwable th6) {
            m2.n(str, th6, "reportNormalAction " + i16, new Object[0]);
        }
    }
}
