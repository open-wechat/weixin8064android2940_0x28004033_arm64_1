package f64;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.TextStatusCliPostStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import e64.h2;
import e64.o1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.regex.Pattern;
import nt0.kc;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;

/* loaded from: classes10.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h2 f226129d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Long f226130e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f226131f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f226132g;

    public n(h2 h2Var, Long l16, String str, String str2) {
        this.f226129d = h2Var;
        this.f226130e = l16;
        this.f226131f = str;
        this.f226132g = str2;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        String str;
        String str2 = "iconid";
        TextStatusCliPostStruct textStatusCliPostStruct = new TextStatusCliPostStruct();
        h2 h2Var = this.f226129d;
        String str3 = h2Var.N;
        boolean z16 = x8.f182599a;
        if (str3 == null) {
            str3 = "";
        }
        textStatusCliPostStruct.f58229d = textStatusCliPostStruct.b("SessionID", str3, true);
        textStatusCliPostStruct.f58233f = h2Var.P;
        String str4 = h2Var.f219124d;
        if (str4 == null) {
            str4 = "";
        }
        textStatusCliPostStruct.f58231e = textStatusCliPostStruct.b("CliPostID", str4, true);
        textStatusCliPostStruct.f58235g = h2Var.f219127g;
        Long l16 = this.f226130e;
        textStatusCliPostStruct.f58239i = l16 != null ? l16.longValue() : 0L;
        textStatusCliPostStruct.f58241j = kc.c();
        String str5 = this.f226131f;
        if (str5 == null) {
            str5 = "";
        }
        textStatusCliPostStruct.f58243k = textStatusCliPostStruct.b("ExitTopicID", str5, true);
        String str6 = this.f226132g;
        if (str6 == null) {
            str6 = "";
        }
        textStatusCliPostStruct.f58245l = textStatusCliPostStruct.b("ExitTextStatusID", str6, true);
        StringBuilder sb6 = new StringBuilder();
        Iterator it = h2Var.f219129i.iterator();
        while (it.hasNext()) {
            String str7 = (String) it.next();
            if (sb6.length() > 0) {
                sb6.append(";");
            }
            sb6.append(str7);
        }
        textStatusCliPostStruct.f58237h = textStatusCliPostStruct.b("StatusIcons", sb6.toString(), true);
        textStatusCliPostStruct.f58247m = h2Var.f219133o;
        textStatusCliPostStruct.f58249n = h2Var.f219134p;
        textStatusCliPostStruct.f58251o = h2Var.f219137q;
        textStatusCliPostStruct.f58253p = h2Var.f219139r;
        textStatusCliPostStruct.f58255q = h2Var.f219141s;
        String str8 = h2Var.f219143t;
        if (str8 == null) {
            str8 = "";
        }
        textStatusCliPostStruct.f58257r = textStatusCliPostStruct.b("SourceID", str8, true);
        String str9 = h2Var.f219145u;
        if (str9 == null) {
            str9 = "";
        }
        textStatusCliPostStruct.f58259s = textStatusCliPostStruct.b("SourceActivityID", str9, true);
        String str10 = h2Var.f219147v;
        if (str10 == null) {
            str10 = "";
        }
        textStatusCliPostStruct.f58261t = textStatusCliPostStruct.b("SourceName", str10, true);
        String str11 = h2Var.f219149w;
        if (str11 == null) {
            str11 = "";
        }
        textStatusCliPostStruct.f58263u = textStatusCliPostStruct.b("SourceIcon", str11, true);
        textStatusCliPostStruct.f58265v = h2Var.f219151x;
        textStatusCliPostStruct.f58267w = h2Var.f219154y;
        textStatusCliPostStruct.f58269x = h2Var.f219157z;
        textStatusCliPostStruct.f58271y = h2Var.A;
        textStatusCliPostStruct.f58273z = h2Var.B;
        textStatusCliPostStruct.A = h2Var.C;
        textStatusCliPostStruct.B = h2Var.D;
        textStatusCliPostStruct.C = h2Var.E;
        textStatusCliPostStruct.E = h2Var.F;
        textStatusCliPostStruct.F = h2Var.G;
        textStatusCliPostStruct.G = h2Var.H;
        textStatusCliPostStruct.H = h2Var.I;
        textStatusCliPostStruct.I = h2Var.f219123J;
        textStatusCliPostStruct.f58225J = h2Var.K;
        textStatusCliPostStruct.K = h2Var.L;
        textStatusCliPostStruct.L = h2Var.M;
        textStatusCliPostStruct.P = h2Var.Q;
        textStatusCliPostStruct.Q = h2Var.R;
        textStatusCliPostStruct.R = 0L;
        textStatusCliPostStruct.S = h2Var.U;
        textStatusCliPostStruct.T = h2Var.V;
        textStatusCliPostStruct.D = h2Var.f219153x1;
        textStatusCliPostStruct.U = textStatusCliPostStruct.b("RefBackgroundUser", h2Var.X, true);
        textStatusCliPostStruct.V = textStatusCliPostStruct.b("RefBackgroundStatus", h2Var.Y, true);
        textStatusCliPostStruct.W = h2Var.S;
        textStatusCliPostStruct.X = textStatusCliPostStruct.b("ImgVideoMd5Orig", h2Var.T, true);
        textStatusCliPostStruct.Y = textStatusCliPostStruct.b("FinderPickerSessionId", h2Var.Z, true);
        textStatusCliPostStruct.M = h2Var.f219135p0;
        textStatusCliPostStruct.N = h2Var.f219152x0;
        textStatusCliPostStruct.O = textStatusCliPostStruct.b("FinalCustomTitle", h2Var.f219155y0, true);
        textStatusCliPostStruct.Z = h2Var.f219130l1;
        textStatusCliPostStruct.f58226a0 = h2Var.f219136p1;
        textStatusCliPostStruct.f58227b0 = h2Var.f219138q1;
        textStatusCliPostStruct.f58228c0 = h2Var.f219140r1;
        textStatusCliPostStruct.f58230d0 = h2Var.f219142s1;
        textStatusCliPostStruct.f58232e0 = h2Var.f219144t1;
        textStatusCliPostStruct.f58234f0 = textStatusCliPostStruct.b("FinalEmoticon", h2Var.f219146u1, true);
        textStatusCliPostStruct.f58236g0 = 2L;
        textStatusCliPostStruct.f58238h0 = 2L;
        textStatusCliPostStruct.f58240i0 = textStatusCliPostStruct.b("WeRunInfo", h2Var.f219148v1, true);
        textStatusCliPostStruct.f58242j0 = textStatusCliPostStruct.b("PaymentInfo", h2Var.f219150w1, true);
        textStatusCliPostStruct.f58246l0 = textStatusCliPostStruct.b("PostRecomIconID", p64.i.a().f(), true);
        textStatusCliPostStruct.f58248m0 = o.f226133a.c();
        textStatusCliPostStruct.f58250n0 = h2Var.f219156y1;
        textStatusCliPostStruct.f58252o0 = p64.i.a().x() ? h2Var.f219158z1 : 0L;
        p64.r rVar = p64.r.f325408a;
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator it5 = ((ArrayList) rVar.c()).iterator();
            while (it5.hasNext()) {
                t54.k kVar = (t54.k) it5.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("iconid", kVar.f361645d);
                o1 o1VarJ = p64.i.a().j(kVar.f361645d);
                jSONObject.put("icontype", o1VarJ != null ? o1VarJ.f219281g : 0);
                jSONObject.put("customtitle", kVar.f361646e);
                jSONArray.put(jSONObject);
            }
        } catch (Exception unused) {
        }
        String string = jSONArray.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        Pattern patternCompile = Pattern.compile(",");
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(string).replaceAll(";");
        kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
        textStatusCliPostStruct.f58254p0 = textStatusCliPostStruct.b("FreqIcons", strReplaceAll, true);
        textStatusCliPostStruct.f58256q0 = textStatusCliPostStruct.b("IconSelections", h2Var.A1, true);
        LinkedList CustomRecommendIconFromPicker = h2Var.G1;
        kotlin.jvm.internal.o.f(CustomRecommendIconFromPicker, "CustomRecommendIconFromPicker");
        JSONArray jSONArray2 = new JSONArray();
        try {
            Iterator it6 = CustomRecommendIconFromPicker.iterator();
            while (it6.hasNext()) {
                String str12 = (String) it6.next();
                Iterator it7 = it6;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(str2, str12);
                String str13 = str2;
                o1 o1VarJ2 = p64.i.a().j(str12);
                jSONObject2.put("icontype", o1VarJ2 != null ? o1VarJ2.f219281g : 0);
                jSONObject2.put("customtitle", "");
                jSONArray2.put(jSONObject2);
                it6 = it7;
                str2 = str13;
            }
            str = null;
        } catch (Exception e16) {
            str = null;
            m2.e("MicroMsg.TextStatus.tsReport", "getIconListReportJson: " + e16, null);
        }
        String string2 = jSONArray2.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        Pattern patternCompile2 = Pattern.compile(",");
        kotlin.jvm.internal.o.f(patternCompile2, "compile(...)");
        String strReplaceAll2 = patternCompile2.matcher(string2).replaceAll(";");
        kotlin.jvm.internal.o.f(strReplaceAll2, "replaceAll(...)");
        textStatusCliPostStruct.f58274z0 = textStatusCliPostStruct.b("RcmdIcons", strReplaceAll2, true);
        textStatusCliPostStruct.f58258r0 = h2Var.B1;
        String str14 = h2Var.C1;
        textStatusCliPostStruct.f58262t0 = textStatusCliPostStruct.b("EnterSceneInfo", str14 != null ? i0.s(str14, ',', ';', false, 4, null) : str, true);
        textStatusCliPostStruct.f58260s0 = h2Var.D1;
        textStatusCliPostStruct.f58268w0 = textStatusCliPostStruct.b("VisibilityRangeDetails", h2Var.E1, true);
        textStatusCliPostStruct.f58270x0 = h2Var.F1;
        if (l16 != null && l16.longValue() == 1) {
            textStatusCliPostStruct.f58272y0 = textStatusCliPostStruct.f58270x0 + 1;
        } else {
            textStatusCliPostStruct.f58272y0 = textStatusCliPostStruct.f58270x0;
        }
        textStatusCliPostStruct.k();
        String strN = textStatusCliPostStruct.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        m2.j("MicroMsg.TextStatus.tsReport", "report%s %s", 22219, i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
    }
}
