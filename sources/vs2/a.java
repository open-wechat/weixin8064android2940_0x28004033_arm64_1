package vs2;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.FTSMainUI;
import com.tencent.mm.plugin.fts.ui.widget.s;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import dj.d0;
import dj.e0;
import dj.w;
import ej.i;
import ej.m;
import kotlin.jvm.internal.o;
import mh4.l0;
import mh4.y1;
import ns2.g;
import oh5.f0;
import oh5.n;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ts2.d;

/* loaded from: classes9.dex */
public final class a implements l0 {

    /* renamed from: a */
    public final /* synthetic */ AppCompatActivity f385882a;

    /* renamed from: b */
    public final /* synthetic */ c f385883b;

    public a(AppCompatActivity appCompatActivity, c cVar) {
        this.f385882a = appCompatActivity;
        this.f385883b = cVar;
    }

    @Override // mh4.l0
    public void a() throws JSONException {
        AppCompatActivity appCompatActivity = this.f385882a;
        FTSMainUI fTSMainUI = appCompatActivity instanceof FTSMainUI ? (FTSMainUI) appCompatActivity : null;
        if (fTSMainUI == null) {
            return;
        }
        ns2.a aVar = g.f314029p;
        ts2.a aVar2 = aVar.a(fTSMainUI).f314030d.f323647e;
        if (aVar2.f366783f) {
            g gVarA = aVar.a(fTSMainUI);
            String str = aVar2.f366778a;
            o.f(str, "getHotword(...)");
            int i16 = aVar2.f366779b;
            int i17 = aVar2.f366780c;
            String str2 = aVar2.f366782e;
            o.f(str2, "getNavBarParms(...)");
            String str3 = aVar2.f366781d;
            o.f(str3, "getExtParams(...)");
            gVarA.S3(str, i16, i17, str2, str3);
        }
    }

    @Override // mh4.l0
    public y1 b() {
        AppCompatActivity appCompatActivity = this.f385882a;
        FTSMainUI fTSMainUI = appCompatActivity instanceof FTSMainUI ? (FTSMainUI) appCompatActivity : null;
        boolean z16 = false;
        if (fTSMainUI == null) {
            return new y1(false, "");
        }
        c1 c1VarA = z.f207384a.a(fTSMainUI).a(g.class);
        o.f(c1VarA, "get(...)");
        g gVar = (g) c1VarA;
        d dVar = gVar.f314030d.f323650h;
        if (gVar.O3() && dVar.f366791b) {
            m mVar = (m) ((n) gVar.f314038o).getValue();
            String str = mVar != null ? mVar.f221725a : null;
            if (!(str == null || str.length() == 0)) {
                z16 = true;
            }
        }
        String str2 = dVar.f366790a;
        o.f(str2, "getAdTitle(...)");
        return new y1(z16, str2);
    }

    @Override // mh4.l0
    public y1 c() {
        AppCompatActivity appCompatActivity = this.f385882a;
        FTSMainUI fTSMainUI = appCompatActivity instanceof FTSMainUI ? (FTSMainUI) appCompatActivity : null;
        boolean z16 = false;
        if (fTSMainUI == null) {
            return new y1(false, "");
        }
        c1 c1VarA = z.f207384a.a(fTSMainUI).a(g.class);
        o.f(c1VarA, "get(...)");
        g gVar = (g) c1VarA;
        ts2.c cVar = gVar.f314030d.f323651i;
        if (gVar.O3() && cVar.f366789f) {
            z16 = true;
        }
        String str = cVar.f366784a;
        o.f(str, "getHotword(...)");
        return new y1(z16, str);
    }

    @Override // mh4.l0
    public JSONObject d() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        AppCompatActivity appCompatActivity = this.f385882a;
        FTSMainUI fTSMainUI = appCompatActivity instanceof FTSMainUI ? (FTSMainUI) appCompatActivity : null;
        if (fTSMainUI == null) {
            return jSONObject;
        }
        c1 c1VarA = z.f207384a.a(fTSMainUI).a(g.class);
        o.f(c1VarA, "get(...)");
        ((g) c1VarA).J3(jSONObject);
        return jSONObject;
    }

    @Override // mh4.l0
    public void e(String key, String value) throws JSONException {
        f0 f0Var;
        o.g(key, "key");
        o.g(value, "value");
        AppCompatActivity appCompatActivity = this.f385882a;
        FTSMainUI fTSMainUI = appCompatActivity instanceof FTSMainUI ? (FTSMainUI) appCompatActivity : null;
        if (fTSMainUI == null) {
            return;
        }
        c1 c1VarA = z.f207384a.a(fTSMainUI).a(g.class);
        o.f(c1VarA, "get(...)");
        com.tencent.mm.plugin.fts.ui.widget.n nVar = ((g) c1VarA).f314031e;
        if (nVar != null) {
            if (o.b(key, "isAISearchVisible")) {
                nVar.K = Boolean.parseBoolean(value);
            } else if (o.b(key, "isYuanbaoVisible")) {
                boolean z16 = Boolean.parseBoolean(value);
                nVar.L = z16;
                s sVar = nVar.f129962y;
                if (z16) {
                    sVar.getClass();
                } else {
                    m mVarA = sVar.a();
                    if (mVarA != null) {
                        ((w) ((i) n0.c(i.class))).sa(mVarA.f221725a, e0.f211826h, new hj.b(d0.f211820h));
                        f0Var = f0.f319900a;
                    } else {
                        f0Var = null;
                    }
                    if (f0Var == null) {
                        m2.e("MicroMsg.FTS.FTSActionBarAISearchViewModel", "[reportYBSwitchOff] adInfo is null, report failed.", null);
                    }
                }
            }
            nVar.q(nVar.f129958J);
        }
    }

    @Override // mh4.l0
    public int f() {
        p10.c cVar;
        AppCompatActivity appCompatActivity = this.f385882a;
        FTSMainUI fTSMainUI = appCompatActivity instanceof FTSMainUI ? (FTSMainUI) appCompatActivity : null;
        if (fTSMainUI == null) {
            p10.c cVar2 = p10.c.f323652e;
            return 0;
        }
        c1 c1VarA = z.f207384a.a(fTSMainUI).a(g.class);
        o.f(c1VarA, "get(...)");
        p10.b bVar = ((g) c1VarA).f314030d;
        if (!bVar.f323651i.f366789f || bVar.a() <= 0) {
            boolean z16 = bVar.f323647e.f366783f;
            cVar = (!z16 || bVar.f323645c <= 0) ? (z16 || bVar.f323646d == 1) ? p10.c.f323653f : p10.c.f323652e : p10.c.f323654g;
        } else {
            cVar = p10.c.f323655h;
        }
        return cVar.f323657d;
    }

    @Override // mh4.l0
    public JSONArray g() {
        AppCompatActivity appCompatActivity = this.f385882a;
        FTSMainUI fTSMainUI = appCompatActivity instanceof FTSMainUI ? (FTSMainUI) appCompatActivity : null;
        if (fTSMainUI == null) {
            return new JSONArray();
        }
        c1 c1VarA = z.f207384a.a(fTSMainUI).a(g.class);
        o.f(c1VarA, "get(...)");
        return ((g) c1VarA).N3();
    }

    @Override // mh4.l0
    public AppCompatActivity getActivity() {
        return this.f385883b.getActivity();
    }

    @Override // mh4.l0
    public void h() {
        AppCompatActivity appCompatActivity = this.f385882a;
        FTSMainUI fTSMainUI = appCompatActivity instanceof FTSMainUI ? (FTSMainUI) appCompatActivity : null;
        if (fTSMainUI == null) {
            return;
        }
        fTSMainUI.U.a();
        this.f385883b.E3();
    }

    @Override // mh4.l0
    public int i() {
        return R.id.pi0;
    }

    @Override // mh4.l0
    public boolean j() {
        AppCompatActivity appCompatActivity = this.f385882a;
        FTSMainUI fTSMainUI = appCompatActivity instanceof FTSMainUI ? (FTSMainUI) appCompatActivity : null;
        if (fTSMainUI == null) {
            return false;
        }
        c1 c1VarA = z.f207384a.a(fTSMainUI).a(g.class);
        o.f(c1VarA, "get(...)");
        return ((g) c1VarA).O3();
    }

    @Override // mh4.l0
    public JSONObject k() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        AppCompatActivity appCompatActivity = this.f385882a;
        FTSMainUI fTSMainUI = appCompatActivity instanceof FTSMainUI ? (FTSMainUI) appCompatActivity : null;
        if (fTSMainUI == null) {
            return jSONObject;
        }
        c1 c1VarA = z.f207384a.a(fTSMainUI).a(g.class);
        o.f(c1VarA, "get(...)");
        ((g) c1VarA).K3(jSONObject);
        return jSONObject;
    }
}
