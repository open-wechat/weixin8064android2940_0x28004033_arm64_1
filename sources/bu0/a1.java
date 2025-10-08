package bu0;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.LinkedList;
import nt0.g9;
import nt0.o9;
import org.json.JSONObject;
import r53.i3;
import wq4.tq5;
import wq4.yo5;

/* loaded from: classes7.dex */
public class a1 {

    /* renamed from: j */
    public static long f17782j = 0;

    /* renamed from: k */
    public static int f17783k = 0;

    /* renamed from: l */
    public static int f17784l = 9;

    /* renamed from: c */
    public ru0.e f17787c;

    /* renamed from: e */
    public final int f17789e;

    /* renamed from: i */
    public yo5 f17793i;

    /* renamed from: a */
    public String f17785a = null;

    /* renamed from: b */
    public int f17786b = 0;

    /* renamed from: d */
    public String f17788d = "";

    /* renamed from: f */
    public boolean f17790f = false;

    /* renamed from: g */
    public final ht4.x0 f17791g = new w0(this);

    /* renamed from: h */
    public final ru0.c f17792h = new x0(this);

    public a1() {
        this.f17789e = 10;
        int iO = x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).a().b(1, "BrandService", "continueLocationReportInterval"), 5);
        this.f17789e = iO;
        if (iO < 2) {
            this.f17789e = 2;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReportLocation", "reportLocation interval %d", Integer.valueOf(this.f17789e));
    }

    public static void c(String username, long j16) {
        long j17 = f17782j;
        int i16 = f17783k;
        int i17 = f17784l;
        j jVar = j.f17871a;
        kotlin.jvm.internal.o.g(username, "username");
        j.f17871a.a(6, username, null, null, null, j17, i16, Long.valueOf(j16), i17, (512 & 512) != 0 ? 0 : null);
    }

    public static void d(i8 i8Var, long j16, int i16, int i17) {
        int i18 = f17784l;
        j jVar = j.f17871a;
        if (i8Var == null || i8Var.J0() == 1) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).a(new h(i8Var, j16, i16, i17, i18));
    }

    public final void a(String str, int i16, int i17, float f16, float f17, int i18, LinkedList linkedList) {
        b(str, i16, i17, f16, f17, i18, linkedList, 0, null, null);
    }

    public final void b(String str, int i16, int i17, float f16, float f17, int i18, LinkedList linkedList, int i19, yo5 yo5Var, tq5 tq5Var) {
        String str2 = i17 == 3 ? "<event></event>" : String.format("<event><location><errcode>%d</errcode><data><latitude>%f</latitude><longitude>%f</longitude><precision>%d</precision></data></location></event>", Integer.valueOf(i17), Float.valueOf(f16), Float.valueOf(f17), Integer.valueOf(i18));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReportLocation", "doScene, info: %s", str2);
        rg0.j1.n().f345592b.g(new n2(str, i16, str2, linkedList, this.f17788d, i19, yo5Var, tq5Var));
    }

    public void e(yo5 yo5Var, String str) {
        int i16;
        if (yo5Var == null || (i16 = yo5Var.f415378f) <= 0) {
            return;
        }
        int iMin = Math.min(i16, 30);
        yo5Var.f415381i = 0;
        yo5Var.f415382m = 0;
        Cursor cursorG4 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().G4(str, iMin, 0L);
        while (cursorG4.moveToNext()) {
            i8 i8Var = new i8();
            i8Var.convertFrom(cursorG4);
            if (i8Var.J0() != 1) {
                if (i8Var.Z2()) {
                    yo5Var.f415382m++;
                } else {
                    o9 o9VarW = g9.w(i8Var.G);
                    if (o9VarW != null && o9VarW.f314365b == 3) {
                        yo5Var.f415381i++;
                    }
                }
            }
        }
        cursorG4.close();
    }

    public void f(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReportLocation", "Start report", null);
        this.f17785a = str;
        vj.o oVarB = z.b(str);
        if (oVarB == null) {
            return;
        }
        if (this.f17786b != 0) {
            g();
        }
        this.f17786b = 0;
        if (oVarB.Z0()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReportLocation", "need update contact %s", str);
            ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).Ia(str);
        }
        vj.n nVarK0 = oVarB.K0(false);
        if (nVarK0 == null) {
            return;
        }
        if (!nVarK0.n() || !oVarB.D0()) {
            if (!nVarK0.n() || oVarB.D0()) {
                return;
            }
            a(str, 11, 1, 0.0f, 0.0f, 0, null);
            return;
        }
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        this.f17787c = ru0.p.d();
        vj.n nVarK02 = oVarB.K0(false);
        JSONObject jSONObject = nVarK02.f383188a;
        if (jSONObject != null) {
            nVarK02.f383200m = x8.O(jSONObject.optString("ReportLocationType"), 0) == 2;
        }
        this.f17786b = nVarK02.f383200m ? 3 : 2;
        if (!com.tencent.mm.sdk.platformtools.l2.a() && !com.tencent.mm.sdk.platformtools.l2.b()) {
            a(str, 11, 2, 0.0f, 0.0f, 0, null);
            return;
        }
        ((ru0.p) this.f17787c).j(this.f17792h, true, this.f17786b != 2, false);
        com.tencent.mm.plugin.report.service.c1.e(3, 10);
    }

    public void g() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReportLocation", "Stop report", null);
        this.f17786b = 0;
        ru0.e eVar = this.f17787c;
        if (eVar != null) {
            ((ru0.p) eVar).k(this.f17792h);
        }
        if (rg0.j1.b().m()) {
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().e(this.f17791g);
        }
    }
}
