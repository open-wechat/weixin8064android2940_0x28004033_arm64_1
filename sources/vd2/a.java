package vd2;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import b32.h;
import bv4.m;
import bv4.n0;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import nt0.kc;
import nz.q;
import org.json.JSONObject;
import qb2.fd;
import qb2.nc;
import ux1.i;
import vh0.g;
import wd2.e6;
import wk5.i0;
import xd2.n;
import yc2.h0;
import yc2.h4;
import yc2.k3;
import yc2.m3;
import yc2.o2;
import yc2.p0;
import yc2.q3;
import yc2.s1;
import yc2.t3;
import yc2.y1;
import zd2.c6;
import zd2.e;
import zd2.t4;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class a extends e {

    /* renamed from: f, reason: collision with root package name */
    public int f380969f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(tb2.e liveContext) {
        super(liveContext);
        o.g(liveContext, "liveContext");
        this.f380969f = 0;
    }

    public final void A3(int i16, String str, String str2, boolean z16, Map actionResult) {
        String strR;
        String str3;
        Object objX;
        String strJ;
        int i17;
        String str4;
        g gVar;
        String string;
        o.g(actionResult, "actionResult");
        m2.j("Finder.LiveReportSlice", "reportJoinLive exitLive:" + z16 + " joinStatus:" + this.f380969f, null);
        if (z16) {
            p0 p0Var = (p0) n0.c(p0.class);
            n nVar = nc.D;
            Map mapDa = p0Var.da(nVar != null ? nVar.f422715k : null);
            if (((HashMap) mapDa).isEmpty()) {
                string = null;
            } else {
                try {
                    JSONObject jSONObject = new JSONObject();
                    HashMap map = (HashMap) mapDa;
                    for (String str5 : map.keySet()) {
                        jSONObject.putOpt(str5, (String) map.get(str5));
                    }
                    string = jSONObject.toString();
                } catch (Throwable th6) {
                    m2.s("Finder.LiveReportSlice", "err:" + th6.getMessage(), null);
                }
            }
            if (this.f380969f == 1) {
                ((p0) n0.c(p0.class)).f434205e = ((x0) business(x0.class)).f444317q.getLong(0);
                ((p0) n0.c(p0.class)).f434208h = ((x0) business(x0.class)).f444313m;
                p0 p0Var2 = (p0) n0.c(p0.class);
                ((h0) n0.c(h0.class)).getClass();
                p0Var2.f434211m = h0.f433913i.I.f434696d;
                p0 p0Var3 = (p0) n0.c(p0.class);
                String strT = i0.t(((x0) business(x0.class)).f444322v, ",", ";", false, 4, null);
                p0Var3.getClass();
                p0Var3.f434221s = strT;
                m mVarC = n0.c(p0.class);
                o.f(mVarC, "getService(...)");
                q3 q3Var = q3.Q2;
                ((mz.m) ((q) n0.c(q.class))).getClass();
                p0.Ma((p0) mVarC, q3Var, string, 0L, "", ex1.a.f224471n, string, null, null, 196, null);
                m mVarC2 = n0.c(p0.class);
                o.f(mVarC2, "getService(...)");
                p0 p0Var4 = (p0) mVarC2;
                k0 k0Var = nc.f334687d;
                Context context = k0Var != null ? k0Var.getContext() : null;
                t3 t3Var = t3.f434554i;
                ((mz.m) ((q) n0.c(q.class))).getClass();
                p0.Qe(p0Var4, context, t3Var, null, true, ex1.a.f224471n, 4, null);
                this.f380969f = 0;
                return;
            }
            return;
        }
        if (this.f380969f == 2) {
            k0 k0Var2 = nc.f334687d;
            Context context2 = k0Var2 != null ? k0Var2.getContext() : null;
            if (context2 instanceof Activity) {
                o.g(context2, "context");
                z zVar = z.f207384a;
                if (!(context2 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                c1 c1VarA = zVar.a((AppCompatActivity) context2).a(e6.class);
                o.f(c1VarA, "get(...)");
                e6 e6Var = (e6) c1VarA;
                String strB3 = e6Var.B3(str2);
                try {
                    JSONObject jSONObject2 = strB3.length() == 0 ? new JSONObject() : new JSONObject(i0.r(strB3, ";", ",", false));
                    jSONObject2.put("entrance_gmsg_id", e6Var.f390860o);
                    String string2 = jSONObject2.toString();
                    o.f(string2, "toString(...)");
                    strR = i0.r(string2, ",", ";", false);
                } catch (Exception e16) {
                    m2.j(e6Var.f390852d, "append GmsgId err: " + e16.getMessage(), null);
                    str3 = strB3;
                }
            } else {
                strR = str2;
            }
            str3 = strR;
            p0 p0Var5 = (p0) n0.c(p0.class);
            tb2.e liveData = this.f443727d;
            q3 q3Var2 = q3.f434349e;
            p0Var5.getClass();
            o.g(liveData, "liveData");
            kc.c();
            p0Var5.f434204d = ((x0) liveData.a(x0.class)).f444317q.getInteger(4) * 1000;
            p0Var5.f434205e = ((x0) liveData.a(x0.class)).f444317q.getLong(0);
            String str6 = ((v0) liveData.a(v0.class)).f444185n;
            p0Var5.f434206f = str6;
            i iVar = ux1.o.f376758a;
            o.g(str6, "<set-?>");
            List list = ((t4) liveData.a(t4.class)).f444085f;
            o.f(list, "<get-msgList>(...)");
            synchronized (list) {
                objX = ph5.n0.X(list);
            }
            fd fdVar = (fd) objX;
            if (fdVar == null || (strJ = fdVar.j()) == null) {
                strJ = "";
            }
            p0Var5.f434207g = strJ;
            p0Var5.f434208h = ((x0) liveData.a(x0.class)).f444313m;
            ((mz.m) ((q) n0.c(q.class))).getClass();
            String str7 = ex1.a.f224471n;
            if (str7 == null) {
                str7 = "";
            }
            p0Var5.f434209i = str7;
            m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "FinderLiveCommentScene get " + p0Var5.f434209i + " when reportJoinLive", null);
            ((h0) n0.c(h0.class)).getClass();
            h4 h4Var = h0.f433913i;
            p0Var5.f434211m = h4Var.I.f434696d;
            ((h0) n0.c(h0.class)).getClass();
            p0Var5.f434212n = h4Var.l(p0Var5.f434206f);
            m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "reportJoinLive: commentScene=" + p0Var5.f434209i + ", isPrivate=" + p0Var5.f434212n, null);
            boolean z17 = ((c6) liveData.a(c6.class)).f443648i;
            boolean zA3 = ((c6) liveData.a(c6.class)).A3();
            if (!(z17 && zA3) && z17) {
                m3 m3Var = m3.f434128e;
            } else {
                m3 m3Var2 = m3.f434128e;
            }
            ((x0) liveData.a(x0.class)).f444317q.getInteger(2);
            p0Var5.f434214p = p0Var5.ma(p0Var5.f434205e);
            String str8 = ((x0) liveData.a(x0.class)).f444322v;
            p0Var5.f434221s = str8 != null ? i0.r(str8, ",", ";", false) : "";
            p0Var5.f434225u = 0;
            p0Var5.f434227v = 0;
            p0Var5.f434229w = 0;
            p0Var5.f434231x = 0;
            p0Var5.f434234y = 0;
            p0Var5.f434237z = 0;
            p0Var5.A.clear();
            p0Var5.B = 0;
            p0Var5.C = 0;
            p0Var5.D = 0;
            p0Var5.E = 0;
            p0Var5.F = 0;
            p0Var5.I = 0;
            k3 k3Var = (i16 == 1 || i16 != 2) ? k3.f434063e : k3.f434064f;
            p0Var5.Z = k3Var;
            if (b32.g.h(h.f11556a, p0Var5.f434206f, null, false, false, 14, null)) {
                y1[] y1VarArr = y1.f434703d;
                i17 = 1;
            } else {
                y1[] y1VarArr2 = y1.f434703d;
                i17 = 0;
            }
            p0Var5.G = i17;
            p0Var5.H = i17;
            p0Var5.f434203J = false;
            p0Var5.M = p0Var5.f434214p;
            p0Var5.N = 0L;
            p0Var5.P = 0L;
            p0Var5.Q = 0L;
            zd2.a aVar = p0Var5.S;
            m2.j(aVar.f443560a, "reset", null);
            aVar.f443561b = 0L;
            aVar.f443562c = 0L;
            zd2.a aVar2 = p0Var5.T;
            m2.j(aVar2.f443560a, "reset", null);
            aVar2.f443561b = 0L;
            aVar2.f443562c = 0L;
            zd2.a aVar3 = p0Var5.U;
            m2.j(aVar3.f443560a, "reset", null);
            aVar3.f443561b = 0L;
            aVar3.f443562c = 0L;
            p0Var5.R = false;
            p0Var5.V = false;
            p0Var5.W = "";
            p0Var5.X = s1.f434493e;
            p0Var5.Y = false;
            p0Var5.f434215p0 = 0L;
            p0Var5.f434232x0 = 0L;
            p0Var5.f434235y0 = 0L;
            p0Var5.f434210l1 = 0L;
            p0Var5.f434216p1 = 0;
            p0Var5.E1 = false;
            p0Var5.F1 = "";
            p0Var5.f434218q1 = false;
            p0Var5.f434220r1 = true;
            p0Var5.f434228v1 = false;
            p0Var5.f434230w1 = false;
            p0Var5.f434233x1 = o2.f434192g;
            p0Var5.f434222s1 = 0;
            p0Var5.f434224t1 = 0;
            p0Var5.f434226u1.clear();
            p0Var5.G1 = false;
            p0Var5.D1 = false;
            p0Var5.J1 = false;
            ux1.o.f376763f = null;
            ux1.o.f376764g = 0;
            m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "HABBYGE-MALI, reportJoinLive, liveId=" + p0Var5.f434205e + ", feedId=" + p0Var5.f434208h, null);
            JSONObject jSONObject3 = new JSONObject();
            vh0.i iVar2 = ((x0) liveData.a(x0.class)).f444319s;
            jSONObject3.put("birate", (iVar2 == null || (gVar = iVar2.f381704b) == null) ? 0 : gVar.a());
            if (actionResult.isEmpty()) {
                str4 = "";
            } else {
                try {
                    JSONObject jSONObject4 = new JSONObject();
                    for (String str9 : actionResult.keySet()) {
                        jSONObject4.put(str9, (String) actionResult.get(str9));
                    }
                    String string3 = jSONObject4.toString();
                    o.f(string3, "toString(...)");
                    str4 = string3;
                } catch (Throwable unused) {
                }
            }
            p0.Ma(p0Var5, q3Var2, str4, 0L, jSONObject3.toString(), str, str3, null, "", 68, null);
            this.f380969f = 0;
        }
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        this.f380969f = 0;
    }
}
