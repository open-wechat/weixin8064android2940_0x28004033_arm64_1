package go3;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.app.p7;
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.feature.emoji.api.w6;
import com.tencent.mm.feature.emoji.t3;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.feature.textstatus.StatusThirdShareFeatureService;
import com.tencent.mm.plugin.scanner.model.OfflineScanContext;
import com.tencent.mm.plugin.scanner.ui.BaseScanUI;
import com.tencent.mm.pluginsdk.ui.tools.c5;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.na;
import g32.q5;
import g32.s5;
import gl.d4;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TimerTask;
import pp2.f5;
import pp2.ib;
import tw4.u7;
import v52.p3;
import v52.y4;
import wq4.a04;
import wq4.b12;
import wq4.b51;
import wq4.et3;
import wq4.fj;
import wq4.j51;
import wq4.jz2;
import wq4.k12;
import wq4.mx3;
import wq4.nh5;
import wq4.nk5;
import wq4.oh5;
import wq4.ok5;
import wq4.q70;
import wq4.re3;
import wq4.rz2;
import wq4.vr2;
import wq4.vs5;
import wq4.xl5;
import wq4.y35;
import wq4.yl5;
import wq4.zg0;

/* loaded from: classes9.dex */
public class p implements com.tencent.mm.modelbase.u0, com.tencent.mm.plugin.qrcode.model.m, l {
    public static final String I = "https://" + w9.a(R.string.fye) + "/qr/";

    /* renamed from: J */
    public static final String f254983J = "https://" + w9.a(R.string.fye) + "/sjt/qr";
    public String A;
    public String B;
    public String C;
    public int D;
    public String E;
    public de5.c F;
    public TimerTask G;
    public boolean H;

    /* renamed from: d */
    public WeakReference f254984d;

    /* renamed from: e */
    public int f254985e;

    /* renamed from: f */
    public String f254986f;

    /* renamed from: g */
    public String f254987g;

    /* renamed from: h */
    public int f254988h;

    /* renamed from: i */
    public int f254989i;

    /* renamed from: m */
    public String f254990m;

    /* renamed from: n */
    public boolean f254991n;

    /* renamed from: o */
    public boolean f254992o;

    /* renamed from: p */
    public int f254993p;

    /* renamed from: q */
    public boolean f254994q;

    /* renamed from: r */
    public Bundle f254995r;

    /* renamed from: s */
    public q70 f254996s;

    /* renamed from: t */
    public int f254997t;

    /* renamed from: u */
    public ProgressDialog f254998u;

    /* renamed from: v */
    public wn3.h f254999v;

    /* renamed from: w */
    public com.tencent.mm.plugin.scanner.view.s f255000w;

    /* renamed from: x */
    public final Map f255001x;

    /* renamed from: y */
    public final String f255002y;

    /* renamed from: z */
    public int f255003z;

    public p() {
        this.f254992o = false;
        this.f254993p = -1;
        this.f254994q = false;
        this.f254998u = null;
        this.f254999v = null;
        this.f255000w = null;
        this.f255001x = new HashMap();
        this.f255002y = null;
        this.F = null;
        this.G = null;
        this.H = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBarStringHandler", "onResume", null);
        rg0.j1.d().a(106, this);
        rg0.j1.d().a(233, this);
        rg0.j1.d().a(i31.i.CTRL_INDEX, this);
        rg0.j1.d().a(r41.e.CTRL_INDEX, this);
        rg0.j1.d().a(3512, this);
        rg0.j1.d().a(7424, this);
        rg0.j1.d().a(5900, this);
        rg0.j1.d().a(6277, this);
        rg0.j1.d().a(6963, this);
    }

    public static void c(p pVar, com.tencent.mm.modelbase.n1 scene) {
        pVar.getClass();
        kotlin.jvm.internal.o.g(scene, "scene");
        if (scene.getType() == 233 || scene.getType() == 106 || scene.getType() == 1061) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBarStringHandler", "OfflineScan onCancelScene processOfflineScan: %b, offlineScanNetworkType: %d", Boolean.valueOf(pVar.f254991n), Integer.valueOf(pVar.f254993p));
            com.tencent.mm.plugin.scanner.model.o0 o0Var = com.tencent.mm.plugin.scanner.model.o0.f149673a;
            String str = pVar.f254986f;
            String str2 = pVar.f254990m;
            int i16 = pVar.f254992o ? 2 : 1;
            boolean z16 = pVar.f254991n;
            o0Var.a(str, str2, i16, z16 ? pVar.f254993p : 3, z16 ? 1 : 0, pVar.f255002y);
        }
    }

    public static int i(int i16) {
        if (i16 == 30 || i16 == 37 || i16 == 38 || i16 == 40) {
            return 13;
        }
        if (i16 == 4 || i16 == 47) {
            return 12;
        }
        return i16 == 34 ? 24 : 0;
    }

    public static boolean u(int i16) {
        return i16 == 2 || i16 == 4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean A(z40.l r12) {
        /*
            r11 = this;
            r0 = r12
            p53.q1 r0 = (p53.q1) r0
            boolean r0 = r0.f324457f
            r1 = 0
            if (r0 == 0) goto L9
            return r1
        L9:
            java.lang.ref.WeakReference r0 = r11.f254984d
            if (r0 == 0) goto L14
            java.lang.Object r0 = r0.get()
            android.content.Context r0 = (android.content.Context) r0
            goto L15
        L14:
            r0 = 0
        L15:
            if (r0 != 0) goto L18
            return r1
        L18:
            p53.q1 r12 = (p53.q1) r12
            wq4.uj5 r12 = r12.K()
            int r2 = r12.f411680q
            boolean r2 = com.tencent.mm.storage.d3.C3(r2)
            if (r2 == 0) goto Lbf
            wq4.i70 r2 = r12.C
            if (r2 == 0) goto Lbf
            java.lang.String r2 = r2.f401387e
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r2 != 0) goto Lbf
            wq4.i70 r12 = r12.C
            java.lang.String r12 = r12.f401387e
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r12)
            r3 = 1
            if (r2 == 0) goto L3e
            goto L56
        L3e:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> L56
            r2.<init>(r12)     // Catch: org.json.JSONException -> L56
            java.lang.String r12 = "BindWxaInfo"
            org.json.JSONObject r12 = r2.optJSONObject(r12)     // Catch: org.json.JSONException -> L56
            if (r12 == 0) goto L56
            java.lang.String r2 = "openWxaByBizQRCode"
            int r12 = r12.optInt(r2, r1)     // Catch: org.json.JSONException -> L56
            if (r12 <= 0) goto L56
            r12 = r3
            goto L57
        L56:
            r12 = r1
        L57:
            if (r12 == 0) goto Lbf
            int r12 = r11.D
            if (r12 <= 0) goto L5e
            goto L64
        L5e:
            int r12 = r11.f254985e
            int r12 = r11.v(r12)
        L64:
            java.lang.String r2 = r11.f254986f
            int r4 = r11.f254985e
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Object[] r12 = new java.lang.Object[]{r2, r4, r12}
            java.lang.String r2 = "MicroMsg.QBarStringHandler"
            java.lang.String r4 = "getA8Key text:%s, mQBarStringSource: %s, sceneValue: %s"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r12)
            java.lang.Class<q20.j> r12 = q20.j.class
            bv4.m r12 = bv4.n0.c(r12)
            q20.j r12 = (q20.j) r12
            java.lang.String r5 = r11.f254986f
            r6 = 0
            r7 = 43
            r8 = 0
            r9 = 0
            byte[] r10 = new byte[r1]
            r4 = r12
            p20.u r4 = (p20.u) r4
            q20.k r12 = r4.da(r5, r6, r7, r8, r9, r10)
            java.util.Map r1 = r11.f255001x
            r2 = r12
            com.tencent.mm.modelbase.n1 r2 = (com.tencent.mm.modelbase.n1) r2
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            java.util.HashMap r1 = (java.util.HashMap) r1
            r1.put(r2, r4)
            com.tencent.mm.modelbase.s1 r1 = rg0.j1.d()
            r1.g(r2)
            android.app.ProgressDialog r1 = r11.f254998u
            if (r1 == 0) goto Laf
            r1.dismiss()
        Laf:
            r1 = 2131773502(0x7f10483e, float:1.9178393E38)
            java.lang.String r0 = r0.getString(r1)
            go3.l0 r1 = new go3.l0
            r1.<init>(r11, r12)
            r11.B(r0, r1)
            return r3
        Lbf:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: go3.p.A(z40.l):boolean");
    }

    public final void B(String str, com.tencent.mm.plugin.scanner.view.r rVar) {
        if (this.f255000w == null || !this.f254994q) {
            C(str, rVar);
            return;
        }
        e();
        this.G = new h2(this.f255000w, new b0(this), rVar);
        this.F = ((rd5.t0) rd5.t0.f344539d).j(this.G, 500L);
    }

    public final void C(String str, com.tencent.mm.plugin.scanner.view.r rVar) {
        ProgressDialog progressDialog = this.f254998u;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        WeakReference weakReference = this.f254984d;
        Context context = weakReference != null ? (Context) weakReference.get() : null;
        if (context == null) {
            return;
        }
        this.f254998u = tw4.e1.P(context, "", str, true, true, new m0(this, rVar));
    }

    public final void a(Activity activity, int i16, String str, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBarStringHandler", "start search contact %s", str);
        z40.k kVar = (z40.k) bv4.n0.c(z40.k.class);
        int i17 = u(i16) ? 2 : 1;
        ((y40.l) kVar).getClass();
        p53.q1 q1Var = new p53.q1(str, i17, 5, z16);
        ((HashMap) this.f255001x).put(q1Var, 1);
        rg0.j1.d().g(q1Var);
        t tVar = new t(this, q1Var);
        if (activity != null) {
            if (!z16 || !this.H) {
                B(activity.getString(R.string.i_b), tVar);
                return;
            }
            String string = activity.getString(R.string.i_b);
            com.tencent.mm.plugin.scanner.view.s sVar = this.f255000w;
            if (sVar == null || !this.f254994q) {
                C(string, tVar);
            } else {
                this.H = true;
                ((BaseScanUI) sVar).n7(true, false, tVar);
            }
        }
    }

    public final void b(Activity activity, String str, q20.k kVar) {
        nk5 nk5Var;
        int i16 = kVar != null ? ((rz2) ((com.tencent.mm.modelsimple.j0) kVar).f67210e.f66620a.f66594a).f409411o : 0;
        q70 q70Var = this.f254996s;
        int i17 = (q70Var == null || (nk5Var = q70Var.f408079d) == null) ? 0 : nk5Var.f405721d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBarStringHandler", "start search contact %s, searchOpenIMContactScene: %d, getA8KeyScene: %s", str, Integer.valueOf(i17), Integer.valueOf(i16));
        o60.b0 b0Var = (o60.b0) bv4.n0.c(o60.b0.class);
        q70 q70Var2 = this.f254996s;
        nk5 nk5Var2 = q70Var2 != null ? q70Var2.f408079d : null;
        ((n60.k) b0Var).getClass();
        ox0.e0 e0Var = new ox0.e0(str, false, i17, i16, nk5Var2);
        ((HashMap) this.f255001x).put(e0Var, 1);
        rg0.j1.d().g(e0Var);
        u uVar = new u(this, e0Var);
        if (activity != null) {
            if (!this.H) {
                B(activity.getString(R.string.i_b), uVar);
                return;
            }
            String string = activity.getString(R.string.i_b);
            com.tencent.mm.plugin.scanner.view.s sVar = this.f255000w;
            if (sVar == null || !this.f254994q) {
                C(string, uVar);
            } else {
                this.H = true;
                ((BaseScanUI) sVar).n7(true, false, uVar);
            }
        }
    }

    public void d() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBarStringHandler", "cancel Deal", null);
        this.f254986f = null;
        WeakReference weakReference = this.f254984d;
        if (weakReference != null) {
            weakReference.clear();
            this.f254984d = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBarStringHandler", "onPause", null);
        rg0.j1.d().s(106, this);
        rg0.j1.d().s(233, this);
        rg0.j1.d().s(i31.i.CTRL_INDEX, this);
        rg0.j1.d().s(r41.e.CTRL_INDEX, this);
        rg0.j1.d().s(3512, this);
        rg0.j1.d().s(7424, this);
        rg0.j1.d().s(5900, this);
        rg0.j1.d().s(6277, this);
        rg0.j1.d().s(6963, this);
    }

    public final void e() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBarStringHandler", "cancelLoading", null);
        com.tencent.mm.plugin.scanner.view.s sVar = this.f255000w;
        if (sVar != null) {
            ((BaseScanUI) sVar).n7(false, false, null);
        }
        ProgressDialog progressDialog = this.f254998u;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f254998u.dismiss();
        }
        de5.c cVar = this.F;
        if (cVar != null) {
            cVar.cancel(false);
        }
        TimerTask timerTask = this.G;
        if (timerTask != null) {
            timerTask.cancel();
        }
    }

    public final void f(Activity activity, String str, int i16, int i17, int i18, String str2, boolean z16, int i19) {
        int iV;
        int i26;
        String str3;
        int i27;
        int i28;
        int i29;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        nk5 nk5Var;
        String str12;
        String string;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBarStringHandler", "continue get a8key", null);
        if (i18 > 0) {
            iV = i18;
        } else {
            iV = this.D;
            if (iV <= 0) {
                iV = v(this.f254985e);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBarStringHandler", "getA8Key text:%s, mQBarStringSource: %s, sceneValue: %s", str, Integer.valueOf(this.f254985e), Integer.valueOf(iV));
        Bundle bundle = this.f254995r;
        if (bundle != null) {
            int i36 = bundle.getInt("stat_geta8key_msg_scene", 0);
            String string2 = this.f254995r.getString("stat_send_msg_user");
            String string3 = this.f254995r.getString("stat_msg_id");
            int i37 = this.f254995r.getInt("stat_scene", 0);
            String string4 = this.f254995r.getString("stat_scene_note");
            String string5 = this.f254995r.getString("weapp_username");
            String strReplace = !x8.K0(string3) ? string3.replace("msg_", "").replace("sns_", "") : "";
            String string6 = this.f254995r.getString("stat_chat_talker_username");
            String string7 = this.f254995r.getString("wxappPathWithQuery");
            String string8 = this.f254995r.getString("stat_url");
            if (str2 == null) {
                str12 = string8;
                string = this.f254995r.getString("stat_app_id");
            } else {
                str12 = string8;
                string = str2;
            }
            i26 = 0;
            str3 = string;
            str9 = string2;
            str10 = strReplace;
            i28 = i37;
            i29 = this.f254995r.getInt("geta8key_init_request_id", 0);
            str5 = string4;
            str7 = string7;
            str6 = str12;
            i27 = i36;
            str8 = string5;
            str4 = string6;
        } else {
            i26 = 0;
            str3 = str2;
            i27 = 0;
            i28 = 0;
            i29 = 0;
            str4 = "";
            str5 = str4;
            str6 = str5;
            str7 = str6;
            str8 = str7;
            str9 = str8;
            str10 = str9;
        }
        byte[] bArr = new byte[i26];
        ((p20.u) ((q20.j) bv4.n0.c(q20.j.class))).getClass();
        com.tencent.mm.modelsimple.j0 j0Var = new com.tencent.mm.modelsimple.j0(str, i26);
        com.tencent.mm.modelbase.o oVar = j0Var.f67210e;
        rz2 rz2Var = (rz2) oVar.f66620a.f66594a;
        rz2Var.f409403d = 2;
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = str;
        oh5Var.f406578e = true;
        rz2Var.f409408i = oh5Var;
        rz2Var.f409411o = iV;
        rz2Var.f409412p = str4;
        rz2Var.G = str9;
        rz2Var.H = str10;
        rz2Var.f409415s = 0;
        rz2Var.f409419w = i16;
        rz2Var.f409420x = i17;
        rz2Var.f409421y = i19;
        oh5 oh5Var2 = new oh5();
        oh5Var2.f406577d = str3;
        oh5Var2.f406578e = true;
        rz2Var.f409405f = oh5Var2;
        nh5 nh5Var = new nh5();
        nh5Var.d(bArr);
        rz2Var.B = nh5Var;
        jz2 jz2Var = new jz2();
        jz2Var.f402758g = i27;
        jz2Var.f402760i = i28;
        jz2Var.f402761m = str5;
        jz2Var.f402759h = str8 != null ? str8 : "";
        try {
            rz2Var.M = yy0.j1.a(jz2Var.toByteArray());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneGetA8Key", e16, "GetA8KeyClientParam byteArrayToSKBuffer", new Object[0]);
        }
        x8.l(bArr);
        int iA = com.tencent.mm.ui.k2.a(this.f254985e);
        ((rz2) oVar.f66620a.f66594a).D = iA;
        if (str6 != null && str6.startsWith("http")) {
            ((rz2) oVar.f66620a.f66594a).C = str6;
        }
        com.tencent.mm.modelbase.m mVar = oVar.f66620a;
        ((rz2) mVar.f66594a).I = str7;
        int i38 = i29;
        if (i38 != 0) {
            jz2 jz2Var2 = new jz2();
            jz2Var2.f402757f = i38;
            try {
                ((rz2) mVar.f66594a).M = yy0.j1.a(jz2Var2.toByteArray());
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneGetA8Key", e17, "GetA8KeyClientParam byteArrayToSKBuffer", new Object[0]);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBarStringHandler", "getA8Key currentUrl:%s, qBarScene: %d, wxaPathWithQuery: %s, appId=%s, initReqId=%d", str6, Integer.valueOf(iA), str7, str3, Integer.valueOf(i38));
        ((HashMap) this.f255001x).put(j0Var, 1);
        rg0.j1.d().g(j0Var);
        ProgressDialog progressDialog = this.f254998u;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        B(activity != null ? activity.getString(R.string.hq_) : com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.hq_), new d0(this, j0Var));
        if (i18 == 4 || i18 == 34) {
            vn3.c.f385091a.b(str, i18, null);
            return;
        }
        if (i18 != 0) {
            vn3.c cVar = vn3.c.f385091a;
            q70 q70Var = this.f254996s;
            if (q70Var != null) {
                nk5Var = q70Var.f408079d;
                str11 = str;
            } else {
                str11 = str;
                nk5Var = null;
            }
            cVar.b(str11, i18, nk5Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:485:0x06cf  */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20, types: [android.os.Bundle, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46, types: [android.os.Bundle, ee4.a] */
    /* JADX WARN: Type inference failed for: r3v47 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g(android.app.Activity r33, java.lang.String r34, int r35, int r36, java.lang.String r37, int r38, int r39, wn3.h r40, com.tencent.mm.plugin.scanner.view.s r41, android.os.Bundle r42, boolean r43, int r44, boolean r45, com.tencent.qbar.ScanIdentifyReportInfo r46, wq4.q70 r47) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 2341
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: go3.p.g(android.app.Activity, java.lang.String, int, int, java.lang.String, int, int, wn3.h, com.tencent.mm.plugin.scanner.view.s, android.os.Bundle, boolean, int, boolean, com.tencent.qbar.ScanIdentifyReportInfo, wq4.q70):void");
    }

    public void h(Activity activity, String str, int i16, String str2, int i17, int i18, wn3.h hVar, com.tencent.mm.plugin.scanner.view.s sVar, Bundle bundle, boolean z16, int i19, boolean z17) {
        g(activity, str, i16, v(i16), str2, i17, i18, hVar, sVar, bundle, z16, i19, z17, null, null);
    }

    public Context j() {
        WeakReference weakReference = this.f254984d;
        if (weakReference != null) {
            return (Context) weakReference.get();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0187  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean k(wq4.uj5 r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 560
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: go3.p.k(wq4.uj5):boolean");
    }

    public final boolean l(ok5 ok5Var) {
        String str = ok5Var.f406625d;
        e();
        WeakReference weakReference = this.f254984d;
        Context context = weakReference != null ? (Context) weakReference.get() : null;
        boolean z16 = x8.f182599a;
        if ((str == null ? "" : str).length() <= 0) {
            if (context != null) {
                co.a.makeText(context, R.string.iar, 0).show();
            }
            return false;
        }
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        int i16 = this.f254985e != 1 ? 30 : 45;
        Intent intent = new Intent();
        vj.p.b(intent, ok5Var, i16);
        if (d3VarN != null && !d3VarN.u2()) {
            intent.putExtra("Contact_IsLBSFriend", true);
        }
        if (com.tencent.mm.storage.d3.d4(str)) {
            intent.putExtra("key_add_contact_desc_wording_id", ok5Var.f406638t);
            intent.putExtra("key_save_contact", true);
        }
        if (context != null) {
            ((p7) com.tencent.mm.plugin.scanner.h1.a()).i(intent, context);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[6];
            objArr[0] = 2;
            objArr[1] = Integer.valueOf(this.f255003z);
            objArr[2] = Integer.valueOf(this.f254985e);
            objArr[3] = this.A;
            objArr[4] = this.f254986f;
            String str2 = this.B;
            objArr[5] = str2 != null ? str2 : "";
            g0Var.c(14268, objArr);
        }
        return true;
    }

    public final boolean m(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBarStringHandler", "[isPayCode] check, qBarString\uff1a%s", str);
        return str.startsWith("weixin://wxpay/bizpayurl") || str.startsWith("https://wx.tenpay.com/f2f") || str.startsWith("wxp://f2f") || str.startsWith("https://payapp.wechatpay.cn/qr/") || str.startsWith("wxhb://f2f") || str.startsWith("wxp://wbf2f") || str.startsWith("m") || str.startsWith(I) || str.startsWith("n") || str.startsWith(f254983J) || str.startsWith("https://payapp.wechatpay.cn/sjt/qr/") || str.startsWith("weixin://wxpay/pcpayurl");
    }

    public final void n(Activity activity, String str) {
        s44.i1 i1Var = new s44.i1(null);
        i1Var.f219007f = str;
        i1Var.f219008g = true;
        i1Var.f219009h = 11;
        int iV = this.D;
        if (iV <= 0) {
            iV = v(this.f254985e);
        }
        i1Var.f219010i = iV;
        this.f254998u = tw4.e1.Q(activity, activity.getString(R.string.yv), activity.getString(R.string.i_b), true, true, new c0(this, ((StatusThirdShareFeatureService) ((ja0.g0) bv4.n0.c(ja0.g0.class))).ya(activity, i1Var, new a0(this, activity))));
    }

    public final void o(boolean z16) {
        p(z16, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Resources.NotFoundException, UnsupportedEncodingException {
        wn3.h hVar;
        String queryParameter;
        String queryParameter2;
        int i18;
        boolean z16;
        String string;
        int i19;
        String queryParameter3;
        Bundle bundle;
        Bundle bundle2;
        int i26;
        int i27;
        Object[] objArr = new Object[4];
        objArr[0] = n1Var != 0 ? Integer.valueOf(n1Var.getType()) : null;
        objArr[1] = Integer.valueOf(i16);
        objArr[2] = Integer.valueOf(i17);
        objArr[3] = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBarStringHandler", "onSceneEnd type: %s, errType = [%s] errCode = [%s] errMsg = [%s]", objArr);
        if (n1Var == 0) {
            Object[] objArr2 = new Object[1];
            objArr2[0] = Boolean.valueOf(n1Var == 0);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.QBarStringHandler", "onSceneEnd() scene is null [%s]", objArr2);
            wn3.h hVar2 = this.f254999v;
            if (hVar2 != null) {
                hVar2.a(2, null);
                return;
            }
            return;
        }
        Map map = this.f255001x;
        HashMap map2 = (HashMap) map;
        if (!map2.containsKey(n1Var)) {
            if (!(n1Var instanceof w6)) {
                com.tencent.mm.sdk.platformtools.m2.d("MicroMsg.QBarStringHandler", "not my scene, don't care it");
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.d("MicroMsg.QBarStringHandler", "emotion scan scene");
        }
        map2.remove(n1Var);
        e();
        if (n1Var.getType() == 372 && i16 == 4 && i17 == -2034) {
            Object objDa = ((p20.u) ((q20.j) bv4.n0.c(q20.j.class))).da(((ox0.e0) ((o60.v) n1Var)).M(), null, 50, 0, 0, new byte[0]);
            rg0.j1.i();
            com.tencent.mm.modelbase.n1 n1Var2 = (com.tencent.mm.modelbase.n1) objDa;
            rg0.j1.n().b().g(n1Var2);
            map2.put(n1Var2, 1);
            return;
        }
        WeakReference weakReference = this.f254984d;
        Activity context = weakReference != null ? (Activity) weakReference.get() : null;
        if (i16 == 4 && i17 == -4) {
            if (context != null) {
                tw4.e1.o(context, R.string.hq4, R.string.yv, false, new e0(this));
                return;
            }
            return;
        }
        if (i16 == 4 && i17 == -200223) {
            if (context != null) {
                String string2 = context.getResources().getString(R.string.hq5);
                String string3 = context.getResources().getString(R.string.yv);
                if (!str.isEmpty()) {
                    string2 = str;
                }
                tw4.e1.F(context, string2, string3, false, new f0(this));
                return;
            }
            return;
        }
        if (i16 == 4 && i17 == -200224) {
            if (context != null) {
                tw4.e1.o(context, R.string.hq3, R.string.yv, false, new g0(this));
                return;
            }
            return;
        }
        if (i16 == 4 && (i17 == -200227 || i17 == -200228 || i17 == -200229 || i17 == -200230 || (i17 == -5002 && n1Var.getType() == 6277))) {
            if (context != null) {
                String string4 = context.getResources().getString(R.string.hpv);
                String string5 = context.getResources().getString(R.string.yv);
                if (!str.isEmpty()) {
                    string4 = str;
                }
                tw4.e1.F(context, string4, string5, false, new h0(this));
                return;
            }
            return;
        }
        boolean z17 = this.f254994q;
        o oVar = o.f254968a;
        com.tencent.mm.plugin.scanner.model.o0 o0Var = com.tencent.mm.plugin.scanner.model.o0.f149673a;
        String string6 = "";
        if (z17 && oVar.a(i16, i17, n1Var)) {
            if (this.f254991n) {
                if (context != null) {
                    String showMsg = context.getString(R.string.i_r);
                    kotlin.jvm.internal.o.g(showMsg, "showMsg");
                    tw4.e1.x(context, showMsg, "", context.getString(R.string.vj), null);
                    return;
                }
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.QBarStringHandler", "dealQBarString onSceneEnd overtime and deal with offline");
            wn3.h hVar3 = this.f254999v;
            if (hVar3 != null) {
                hVar3.a(7, null);
            }
            if (context != null) {
                oVar.b(new OfflineScanContext(this.f255002y, context, 2, this.f254986f, this.f254985e, this.f254988h, this.f254989i, this.f254990m, this.f254992o, this.f254995r), context.getString(R.string.i_t), true);
                o0Var.a(this.f254986f, this.f254990m, this.f254992o ? 2 : 1, 2, 0, this.f255002y);
                return;
            }
            return;
        }
        if (t(i16, i17, str)) {
            wn3.h hVar4 = this.f254999v;
            if (hVar4 != null) {
                hVar4.a(0, null);
                return;
            }
            return;
        }
        if (i16 == 4 && i17 == -2004) {
            if (context != null) {
                tw4.e1.i(context, R.string.hpn, R.string.yv);
            }
            wn3.h hVar5 = this.f254999v;
            if (hVar5 != null) {
                hVar5.a(1, null);
                return;
            }
            return;
        }
        if (i16 != 0 || i17 != 0) {
            Activity activity = context;
            if (activity != null) {
                if (i17 != -200419 || x8.K0(str)) {
                    String strG = x8.G(str);
                    if (x8.K0(strG)) {
                        strG = activity.getString(R.string.fdr, Integer.valueOf(i16), Integer.valueOf(i17));
                    }
                    co.a.makeText(activity, strG, 0).show();
                } else {
                    tw4.e1.F(activity, str, activity.getString(R.string.yv), false, new DialogInterface.OnClickListener() { // from class: go3.p$$a
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i28) {
                            wn3.h hVar6 = this.f255004d.f254999v;
                            if (hVar6 != null) {
                                hVar6.a(1, null);
                            }
                        }
                    });
                }
            }
            wn3.h hVar6 = this.f254999v;
            if (hVar6 != null) {
                hVar6.a(1, null);
                return;
            }
            return;
        }
        if (n1Var.getType() == 233 || n1Var.getType() == 106 || n1Var.getType() == 1061) {
            if (!(n1Var.getType() == 106 && ((p53.q1) ((z40.l) n1Var)).L()) && !this.f254991n) {
                o0Var.a(this.f254986f, this.f254990m, this.f254992o ? 2 : 1, 4, 0, this.f255002y);
            }
        }
        if (n1Var.getType() == 106) {
            z40.l lVar = (z40.l) n1Var;
            if (A(lVar)) {
                return;
            }
            p53.q1 q1Var = (p53.q1) lVar;
            if (!k(q1Var.K())) {
                wn3.h hVar7 = this.f254999v;
                if (hVar7 != null) {
                    hVar7.a(1, null);
                    return;
                }
                return;
            }
            if (this.f254999v != null) {
                Bundle bundle3 = new Bundle();
                bundle3.putString("geta8key_fullurl", yy0.j1.g(q1Var.K().f411670d));
                i27 = 4;
                bundle3.putInt("geta8key_action_code", 4);
                p(true, bundle3);
            } else {
                i27 = 4;
            }
            x(i27);
            return;
        }
        if (n1Var.getType() == 372) {
            ok5 ok5VarL = ((ox0.e0) ((o60.v) n1Var)).L();
            if (!l(ok5VarL)) {
                wn3.h hVar8 = this.f254999v;
                if (hVar8 != null) {
                    hVar8.a(1, null);
                    return;
                }
                return;
            }
            if (this.f254999v != null) {
                Bundle bundle4 = new Bundle();
                bundle4.putString("geta8key_fullurl", ok5VarL.f406625d);
                i26 = 4;
                bundle4.putInt("geta8key_action_code", 4);
                p(true, bundle4);
            } else {
                i26 = 4;
            }
            x(i26);
            return;
        }
        if (n1Var.getType() == 5900) {
            fj fjVar = (fj) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).a();
            com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.QBarStringHandler", "#MMFunc_BizFinderLiveQrCode err_code=" + fjVar.f399111e + " verify_ok=" + fjVar.f399110d + " url=" + fjVar.f399113g);
            if (fjVar.f399111e == 0 && fjVar.f399110d) {
                if (context == null || !((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).da(context, "android.permission.RECORD_AUDIO", 26, null, null)) {
                    return;
                }
                ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Qd(context, new di5.a() { // from class: go3.p$$b
                    @Override // di5.a
                    public final Object invoke() {
                        this.f255005d.p(true, null);
                        return null;
                    }
                }, true);
                return;
            }
            if (!TextUtils.isEmpty(fjVar.f399113g)) {
                Intent intent = new Intent();
                intent.putExtra("rawUrl", fjVar.f399113g);
                intent.putExtra("showShare", false);
                intent.putExtra("hide_option_menu", true);
                intent.putExtra("isWebwx", false);
                oq4.l.i(context, "webview", ".ui.tools.WebViewUI", intent);
            } else if (context != null) {
                u7.m(context, context.getResources().getString(R.string.iae));
            }
            o(true);
            return;
        }
        if (n1Var.getType() == 3512) {
            j51 j51Var = (j51) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).a();
            if (j51Var.getList(1).size() > 0) {
                Intent intent2 = new Intent();
                intent2.putExtra("finder_username", ((FinderContact) j51Var.getList(1).get(0)).getUsername());
                intent2.putExtra("key_from_comment_scene", 10);
                intent2.putExtra("key_enter_profile_type", 3);
                intent2.putExtra("key_finder_teen_mode_check", true);
                intent2.putExtra("key_finder_teen_mode_scene", 6);
                intent2.putExtra("key_finder_teen_mode_user_name", ((FinderContact) j51Var.getList(1).get(0)).getNickname());
                intent2.putExtra("key_finder_teen_mode_user_id", ((FinderContact) j51Var.getList(1).get(0)).getUsername());
                String strKd = ((dz0.w6) ((f5) bv4.n0.c(f5.class))).Kd(n1Var);
                if (!TextUtils.isEmpty(strKd)) {
                    intent2.putExtra("key_promotion_token", strKd);
                    com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.QBarStringHandler", "[FinderGetUserResponse]  promotionToken" + strKd);
                }
                if (((y35) j51Var.getCustom(2)) != null) {
                    lf0.g gVar = new lf0.g();
                    try {
                        gVar.o("qrcodeType", ((y35) j51Var.getCustom(2)).getInteger(0));
                        if (!TextUtils.isEmpty(strKd)) {
                            gVar.h("distribution", strKd);
                        }
                        intent2.putExtra("key_udf_kv", gVar.toString());
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.QBarStringHandler", "[FinderGetUserResponse] err.msg = " + e16.getMessage());
                    }
                }
                int i28 = ((FinderContact) j51Var.getList(1).get(0)).getUsername().equals(((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(context)) ? 33 : 32;
                int i29 = this.f255003z;
                if (i29 == 0) {
                    i19 = 22;
                } else if (i29 == 1) {
                    intent2.putExtra("report_scene", 1);
                    i19 = 2;
                } else if (i29 == 2) {
                    intent2.putExtra("report_scene", 2);
                    i19 = 3;
                } else if (i29 != 3) {
                    i19 = 0;
                } else {
                    intent2.putExtra("report_scene", 3);
                    i19 = 4;
                }
                ((dz0.w6) ((f5) bv4.n0.c(f5.class))).Rb(i19, 16, i28, intent2);
                if (context != null) {
                    try {
                        queryParameter3 = Uri.parse(this.f254986f).getQueryParameter("notice");
                        if (queryParameter3 == null) {
                            queryParameter3 = "";
                        }
                    } catch (Exception e17) {
                        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.QBarStringHandler", e17.getMessage());
                        queryParameter3 = null;
                    }
                    intent2.putExtra("KEY_FINDER_PROFILE_UI_AFTER_SHOW_NOTICE_LIST", true);
                    intent2.putExtra("KEY_FINDER_PROFILE_UI_REF_PAGE_TYPE", "fenxiao_scan");
                    intent2.putExtra("KEY_FINDER_PROFILE_UI_REQUEST_LIST_POSITION", queryParameter3);
                    Intent intent3 = context.getIntent();
                    if (intent3 != null) {
                        intent2.putExtra("key_from_user_name", intent3.getStringExtra("stat_send_msg_user"));
                        intent2.putExtra("from_user", intent3.getStringExtra("stat_chat_talker_username"));
                    }
                    if (x8.K0(intent2.getStringExtra("key_from_user_name")) && (bundle2 = this.f254995r) != null) {
                        intent2.putExtra("key_from_user_name", bundle2.getString("stat_send_msg_user"));
                    }
                    if (x8.K0(intent2.getStringExtra("from_user")) && (bundle = this.f254995r) != null) {
                        intent2.putExtra("from_user", bundle.getString("stat_chat_talker_username"));
                    }
                    ((f5) bv4.n0.c(f5.class)).getClass();
                    b32.a1.f11528a.t(context, intent2);
                }
                o(true);
                return;
            }
            return;
        }
        if (n1Var.getType() == 6277) {
            vr2 vr2Var = (vr2) ((b51) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).a()).getCustom(1);
            if (vr2Var != null) {
                Intent intent4 = new Intent();
                long j16 = vr2Var.getLong(1);
                intent4.putExtra("key_activity_id", j16);
                com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.QBarStringHandler", "[FinderGetTopicInfoResponse] topicId:" + oh3.w2.a(j16));
                if (context != null) {
                    ((f5) bv4.n0.c(f5.class)).getClass();
                    ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Yg(context, intent4);
                    return;
                }
                return;
            }
            return;
        }
        if (n1Var.getType() == 6963) {
            vs5 vs5Var = ((re3) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).a()).f408990f;
            if (vs5Var != null) {
                Intent intent5 = new Intent();
                intent5.putExtra("KEY_SYNC_POST_LOADING", true);
                intent5.putExtra("key_finder_post_id", "${MMKernel.account().uinString}_${Util.nowMilliSecond()}");
                try {
                    intent5.putExtra("ShootComposingUI.KEY_PREVIEW_ONLY_TEMPLATE", vs5Var.toByteArray());
                } catch (IOException unused) {
                }
                intent5.putExtra("KEY_FINDER_TARGET_TEMPLATE_ID", vs5Var.f412800f);
                intent5.putExtra("KEY_FINDER_TARGET_TEMPLATE_TYPE", 3);
                String str2 = vs5Var.f412800f;
                com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.QBarStringHandler", "[open shootComposing]  template_name: " + vs5Var.f412802h + "template_id" + vs5Var.f412800f);
                intent5.putExtra("key_ref_feed_id", str2);
                intent5.putExtra("ShootComposingUI.KEY_PREVIEW_ONLY", true);
                intent5.putExtra("key_finder_post_router", 2);
                intent5.putExtra("key_finder_post_from", 19);
                intent5.putExtra("KEY_FINDER_MJ_PUBLISHER_SHOW_MOVIE_COMPOSING_ENTRANCE", true);
                ((f5) bv4.n0.c(f5.class)).getClass();
                kotlin.jvm.internal.o.g(context, "context");
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).ae(context, intent5);
                o(true);
                return;
            }
            return;
        }
        if (n1Var.getType() != 7424) {
            if (n1Var.getType() != 233) {
                Activity activity2 = context;
                if (n1Var.getType() == 666) {
                    if (i16 != 0 || i17 != 0) {
                        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.QBarStringHandler", "jump emotion detail failed.");
                        return;
                    }
                    if (n1Var instanceof w6) {
                        vj.c0 c0Var = new vj.c0(x8.s1(((et3) ((ou0.k) ((w6) n1Var)).f322478e.f66621b.f66604a).f398500d));
                        c0Var.d(14);
                        c0Var.e(11);
                        p6 p6Var = (p6) bv4.n0.c(p6.class);
                        if (p6Var == null) {
                            com.tencent.mm.sdk.platformtools.m2.d("MicroMsg.QBarStringHandler", "emoticon liteapp service not found");
                            return;
                        }
                        ((t3) p6Var).aa(activity2, c0Var);
                        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.QBarStringHandler", "[oneliang]NetSceneScanEmoji onSceneEnd.");
                        o(true);
                        return;
                    }
                    return;
                }
                return;
            }
            q20.k kVar = (q20.k) n1Var;
            com.tencent.mm.modelsimple.j0 j0Var = (com.tencent.mm.modelsimple.j0) kVar;
            String strS = j0Var.S();
            this.f254987g = strS;
            Bundle bundle5 = new Bundle();
            bundle5.putString("geta8key_fullurl", strS);
            bundle5.putInt("geta8key_action_code", j0Var.N());
            x(j0Var.N());
            w(j0Var.N());
            int iV = this.D;
            if (iV <= 0) {
                iV = v(this.f254985e);
            }
            int i36 = iV;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBarStringHandler", "handleGetA8KeyRedirect, sceneValue: %s", Integer.valueOf(i36));
            Activity context2 = context;
            boolean zB = com.tencent.mm.plugin.qrcode.model.o.b(this, kVar, new j0(this), this.f254986f, i36, this.f254985e, new k0(this), this.f254995r, this.f254991n);
            if (!zB && j0Var.N() == 4) {
                if (context2 != null) {
                    a(context2, this.f254985e, strS, true);
                    return;
                }
                return;
            }
            if (!zB && j0Var.N() == 48) {
                com.tencent.mm.plugin.scanner.model.f0 f0Var = new com.tencent.mm.plugin.scanner.model.f0(strS);
                map2.put(f0Var, 1);
                rg0.j1.d().g(f0Var);
                return;
            }
            if (!zB && j0Var.N() == 29) {
                if (context2 != null) {
                    b(context2, strS, kVar);
                    return;
                }
                return;
            }
            if (!zB && j0Var.N() == 37) {
                if (context2 != null) {
                    y(context2, strS);
                    return;
                }
                return;
            }
            if (!zB && j0Var.N() == 57) {
                if (context2 != null) {
                    q(context2, strS);
                    return;
                }
                return;
            }
            if (!zB && j0Var.N() == 59) {
                if (context2 != null) {
                    s(context2, strS);
                    return;
                }
                return;
            }
            if (!zB && j0Var.N() == 53) {
                if (context2 != null) {
                    r(context2, strS);
                    return;
                }
                return;
            }
            if (!zB && j0Var.N() == 45) {
                com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.QBarStringHandler", "GameLive, qbar:" + this.f254986f);
                try {
                    queryParameter2 = Uri.parse(this.f254986f).getQueryParameter("ticket_s");
                } catch (Throwable unused2) {
                    queryParameter2 = "";
                }
                if (x8.K0(queryParameter2)) {
                    return;
                }
                Intent intent6 = new Intent();
                intent6.putExtra("KEY_TICKET", queryParameter2);
                intent6.putExtra("KEY_FROM_SCAN", true);
                ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).getClass();
                kotlin.jvm.internal.o.g(context2, "context");
                ((com.tencent.mm.plugin.finder.assist.j0) ((na) bv4.n0.c(na.class))).Rb(context2, intent6);
                return;
            }
            if (!zB && j0Var.N() == 46) {
                com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.QBarStringHandler", "jumpLiveUIAndDoAction, qbar:" + this.f254986f);
                try {
                    queryParameter = Uri.parse(this.f254986f).getQueryParameter(d4.COL_ID);
                } catch (Throwable unused3) {
                    queryParameter = "";
                }
                if (x8.K0(queryParameter)) {
                    return;
                }
                String strLc = ((dz0.w6) ((f5) bv4.n0.c(f5.class))).lc(11, 8, 65);
                String strSa = ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(context2);
                ((dz0.w6) ((f5) bv4.n0.c(f5.class))).Jd();
                p3.f378610a.i(1, null, queryParameter, 0L, strSa, strLc, "");
                return;
            }
            if (!zB && j0Var.N() == 47) {
                Object[] objArr3 = new Object[2];
                objArr3[0] = Boolean.valueOf(context2 != null);
                objArr3[1] = this.f254986f;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBarStringHandler", "jumpSetStatus, cnotnull:%s qbar:%s", objArr3);
                if (context2 != null) {
                    n(context2, this.f254986f);
                    return;
                }
                return;
            }
            if (!zB && j0Var.N() == 49) {
                Object[] objArr4 = new Object[2];
                objArr4[0] = Boolean.valueOf(context2 != null);
                objArr4[1] = this.f254986f;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBarStringHandler", "jump to quick set ringtone, cnotnull:%s qbar:%s", objArr4);
                ((p80.m0) ((q80.a1) bv4.n0.c(q80.a1.class))).getClass();
                kotlin.jvm.internal.o.g(context2, "context");
                tl3.u.f365573f.b(context2, 4);
                return;
            }
            if (!zB && j0Var.N() == 41) {
                Intent intent7 = new Intent();
                intent7.putExtra("key_qrcode_string", strS);
                oq4.l.i(context2, "account", ".friend.ui.RecoverAccountUI1", intent7);
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBarStringHandler", "scene geta8key, redirect result = [%s]", Boolean.valueOf(zB));
                if (zB || (hVar = this.f254999v) == null) {
                    return;
                }
                hVar.a(1, null);
                return;
            }
        }
        k12 k12Var = (k12) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).a();
        if (k12Var.getInteger(1) == 1) {
            if (k12Var.getInteger(4) != 1 || k12Var.getByteString(6) == null) {
                string = "";
            } else {
                try {
                    xl5 xl5Var = (xl5) new xl5().parseFrom(k12Var.getByteString(6).g());
                    string = xl5Var.getString(1);
                    try {
                        string6 = xl5Var.getString(2);
                    } catch (Exception unused4) {
                    }
                } catch (Exception unused5) {
                }
            }
            if (string6 == null || string6.isEmpty()) {
                string6 = ((dz0.w6) ((f5) bv4.n0.c(f5.class))).Md(n1Var);
            }
            Intent intent8 = new Intent();
            if (string != null && !string.isEmpty()) {
                intent8.putExtra("KEY_FINDER_PROFILE_UI_AFTER_SHOW_NOTICE_LIST", true);
                intent8.putExtra("KEY_FINDER_PROFILE_UI_REQUEST_LIST_POSITION", string);
                if (string6 != null && !string6.isEmpty()) {
                    intent8.putExtra("KEY_FINDER_PROFILE_UI_REF_PAGE_TYPE", "fenxiao_scan");
                }
            }
            intent8.putExtra("finder_username", k12Var.getString(2));
            intent8.putExtra("key_from_comment_scene", 10);
            intent8.putExtra("key_enter_profile_type", 3);
            intent8.putExtra("key_enter_qrcode", this.f254987g);
            intent8.putExtra("key_finder_teen_mode_check", true);
            intent8.putExtra("key_finder_teen_mode_scene", 6);
            if (((FinderObject) k12Var.getCustom(3)) != null && ((FinderObject) k12Var.getCustom(3)).getNickname() != null) {
                intent8.putExtra("key_finder_teen_mode_user_name", ((FinderObject) k12Var.getCustom(3)).getNickname());
            }
            intent8.putExtra("key_finder_teen_mode_user_id", k12Var.getString(2));
            if (!TextUtils.isEmpty(string6)) {
                intent8.putExtra("key_promotion_token", string6);
                com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.QBarStringHandler", "[FinderGetUserResponse]  promotionToken" + string6);
            }
            int i37 = k12Var.getString(2).equals(((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(context)) ? 33 : 32;
            int i38 = this.f255003z;
            ((dz0.w6) ((f5) bv4.n0.c(f5.class))).Rb(i38 != 0 ? i38 != 1 ? i38 != 2 ? i38 != 3 ? 0 : 4 : 3 : 2 : 22, 16, i37, intent8);
            if (context != null) {
                ((f5) bv4.n0.c(f5.class)).getClass();
                b32.a1.f11528a.t(context, intent8);
            }
            o(true);
            return;
        }
        if (k12Var.getInteger(1) == 2) {
            i18 = 3;
        } else {
            if (k12Var.getInteger(1) != 3) {
                if (k12Var.getInteger(1) == 4) {
                    if (context == null || this.f254987g == null) {
                        return;
                    }
                    ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).vb(context, this.f254987g);
                    o(true);
                    return;
                }
                if (k12Var.getInteger(1) == 5) {
                    if (context == null || ((FinderJumpInfo) k12Var.getCustom(5)) == null) {
                        return;
                    }
                    ((f5) bv4.n0.c(f5.class)).getClass();
                    FinderJumpInfo info = (FinderJumpInfo) k12Var.getCustom(5);
                    kotlin.jvm.internal.o.g(info, "info");
                    y42.t2 t2Var = y42.t2.f429717a;
                    y42.l0 l0Var = new y42.l0(info);
                    l0Var.f429624n = 0;
                    y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
                    o(true);
                    return;
                }
                if (k12Var.getInteger(1) == 7) {
                    if (k12Var.getInteger(4) == 1 && k12Var.getByteString(6) != null) {
                        try {
                            string6 = ((xl5) new xl5().parseFrom(k12Var.getByteString(6).g())).getString(1);
                        } catch (Exception unused6) {
                        }
                    }
                    Intent intent9 = new Intent();
                    if (string6 != null && !string6.isEmpty()) {
                        intent9.putExtra("KEY_FINDER_PROFILE_UI_AFTER_SHOW_NOTICE_LIST", true);
                        intent9.putExtra("KEY_FINDER_PROFILE_UI_REQUEST_LIST_POSITION", string6);
                    }
                    ((f5) bv4.n0.c(f5.class)).getClass();
                    String authorFinderUsername = k12Var.getString(2);
                    kotlin.jvm.internal.o.g(context, "context");
                    kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
                    ((com.tencent.mm.plugin.finder.assist.j0) ((na) bv4.n0.c(na.class))).gf(context, intent9, authorFinderUsername);
                    return;
                }
                if (k12Var.getInteger(1) == 8) {
                    if (k12Var.getInteger(4) == 1 && k12Var.getByteString(6) != null) {
                        try {
                            string6 = ((xl5) new xl5().parseFrom(k12Var.getByteString(6).g())).getString(1);
                        } catch (Exception unused7) {
                        }
                    }
                    Intent intent10 = new Intent();
                    if (string6 != null && !string6.isEmpty()) {
                        intent10.putExtra("KEY_FINDER_PROFILE_UI_AFTER_SHOW_NOTICE_LIST", true);
                        intent10.putExtra("KEY_FINDER_PROFILE_UI_REQUEST_LIST_POSITION", string6);
                    }
                    intent10.putExtra("key_member_inlet_source", 10);
                    ((f5) bv4.n0.c(f5.class)).getClass();
                    String authorFinderUsername2 = k12Var.getString(2);
                    kotlin.jvm.internal.o.g(context, "context");
                    kotlin.jvm.internal.o.g(authorFinderUsername2, "authorFinderUsername");
                    ((com.tencent.mm.plugin.finder.assist.j0) ((na) bv4.n0.c(na.class))).zf(context, intent10, authorFinderUsername2);
                    return;
                }
                if (k12Var.getInteger(1) != 6 || k12Var.getByteString(6) == null) {
                    return;
                }
                try {
                    yl5 yl5Var = (yl5) new yl5().parseFrom(k12Var.getByteString(6).g());
                    com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.QBarStringHandler", "livePageInfo err_code:" + yl5Var.getInteger(0) + ", source:" + yl5Var.getInteger(2) + ", biz_enable:" + yl5Var.getBoolean(3) + ", biz_qrcode_url:" + yl5Var.getString(4));
                    if (yl5Var.getInteger(0) != 0) {
                        tw4.e1.F(context, x8.K0(yl5Var.getString(1)) ? context.getString(R.string.k2u) : yl5Var.getString(1), context.getString(R.string.yv), false, new i0(this));
                        return;
                    }
                    if (yl5Var.getBoolean(3)) {
                        com.tencent.mm.plugin.scanner.model.f0 f0Var2 = new com.tencent.mm.plugin.scanner.model.f0(yl5Var.getString(4));
                        ((HashMap) map).put(f0Var2, 1);
                        rg0.j1.d().g(f0Var2);
                        return;
                    } else {
                        if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).da(context, "android.permission.RECORD_AUDIO", 26, null, null)) {
                            ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Qd(context, new di5.a() { // from class: go3.p$$d
                                @Override // di5.a
                                public final Object invoke() {
                                    this.f255007d.p(true, null);
                                    return null;
                                }
                            }, true);
                            return;
                        }
                        return;
                    }
                } catch (Exception e18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.QBarStringHandler", e18, "StartLivePage", new Object[0]);
                    return;
                }
            }
            i18 = 3;
        }
        FinderObject finderObject = (FinderObject) k12Var.getCustom(i18);
        Intent intent11 = new Intent();
        intent11.putExtra("KEY_ENTER_LIVE_QRCODE_URL", this.f254987g);
        if (finderObject == null || finderObject.getLiveInfo() == null) {
            if (context != null) {
                if (k12Var.getInteger(1) == 3) {
                    context.getIntent().putExtra("FunctionGuideAction", k12Var.getInteger(4));
                }
                if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).da(context, "android.permission.RECORD_AUDIO", 26, null, null)) {
                    z16 = true;
                    ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Qd(context, new di5.a() { // from class: go3.p$$c
                        @Override // di5.a
                        public final Object invoke() {
                            this.f255006d.p(true, null);
                            return null;
                        }
                    }, true);
                }
            }
            o(z16);
        }
        if (k12Var.getInteger(1) == i18) {
            intent11.putExtra("FunctionGuideAction", k12Var.getInteger(4));
        }
        intent11.putExtra("ScanScene", k12Var.getInteger(7));
        long id6 = finderObject.getId();
        String objectNonceId = finderObject.getObjectNonceId() != null ? finderObject.getObjectNonceId() : "";
        if (finderObject.getLiveInfo().getString(3) != null) {
            finderObject.getLiveInfo().getString(3);
        }
        if (((b12) finderObject.getLiveInfo().getCustom(9)) != null) {
            ((b12) finderObject.getLiveInfo().getCustom(9)).getInteger(0);
        }
        String strLc2 = ((dz0.w6) ((f5) bv4.n0.c(f5.class))).lc(40, 2, 65);
        ((dz0.w6) ((f5) bv4.n0.c(f5.class))).kh(finderObject, "FinderLiveSelectGoFlag");
        if (finderObject.getUsername() == ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(context)) {
            ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Ta(intent11, context, id6, Long.valueOf(finderObject.getLiveInfo().getLong(0)), objectNonceId, "", strLc2, finderObject.getSessionBuffer(), "");
        } else if (((v52.f1) ((zb5.e0) bv4.n0.c(zb5.e0.class))).aa(com.tencent.mm.sdk.platformtools.a3.b(), true)) {
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).da(strLc2);
            ArrayList arrayList = new ArrayList();
            arrayList.add(finderObject);
            zg0 zg0Var = new zg0();
            zg0Var.set(0, strLc2);
            zg0Var.set(1, "");
            zg0Var.set(2, Boolean.FALSE);
            zg0Var.set(3, -1);
            zg0Var.set(4, -1);
            zg0Var.set(5, 1);
            zg0Var.set(6, new mx3());
            ((mx3) zg0Var.getCustom(6)).set(1, 194);
            ((mx3) zg0Var.getCustom(6)).set(5, finderObject);
            zg0Var.set(7, new a04());
            ((a04) zg0Var.getCustom(7)).set(7, Boolean.TRUE);
            if (((y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).ya(finderObject.getLiveInfo())) {
                ((y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).aa(intent11, com.tencent.mm.sdk.platformtools.a3.b(), id6, finderObject.getLiveInfo().getLong(0), finderObject.getUsername(), objectNonceId, "", strLc2, false);
            } else {
                ((v52.f1) ((zb5.e0) bv4.n0.c(zb5.e0.class))).ma(com.tencent.mm.sdk.platformtools.a3.b(), intent11, arrayList, 0, zg0Var, null);
            }
        }
        z16 = true;
        o(z16);
    }

    public final void p(boolean z16, Bundle bundle) {
        if (this.f254999v != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("key_scan_qr_code_result", z16);
            this.f254999v.a(3, bundle);
        }
    }

    public final void q(Activity activity, String shortUrl) {
        ((dz0.w6) ((f5) bv4.n0.c(f5.class))).getClass();
        kotlin.jvm.internal.o.g(shortUrl, "shortUrl");
        q5 q5Var = new q5(shortUrl);
        ((HashMap) this.f255001x).put(q5Var, 1);
        rg0.j1.d().g(q5Var);
        this.f254998u = tw4.e1.Q(activity, activity.getString(R.string.yv), activity.getString(R.string.i_b), true, true, new x(this, q5Var));
    }

    public final void r(Activity activity, String qrUrl) {
        ((dz0.w6) ((f5) bv4.n0.c(f5.class))).getClass();
        kotlin.jvm.internal.o.g(qrUrl, "qrUrl");
        ib ibVar = new ib(qrUrl);
        ((HashMap) this.f255001x).put(ibVar, 1);
        rg0.j1.d().g(ibVar);
        this.f254998u = tw4.e1.Q(activity, activity.getString(R.string.yv), activity.getString(R.string.i_b), true, true, new w(this, ibVar));
    }

    public final void s(Activity activity, String shortUrl) {
        ((dz0.w6) ((f5) bv4.n0.c(f5.class))).getClass();
        kotlin.jvm.internal.o.g(shortUrl, "shortUrl");
        c22.c cVar = new c22.c(shortUrl);
        ((HashMap) this.f255001x).put(cVar, 1);
        rg0.j1.d().g(cVar);
        this.f254998u = tw4.e1.Q(activity, activity.getString(R.string.yv), activity.getString(R.string.i_b), true, true, new y(this, cVar));
    }

    public final boolean t(int i16, int i17, String str) {
        WeakReference weakReference = this.f254984d;
        Context context = weakReference != null ? (Context) weakReference.get() : null;
        if (i16 != 1) {
            if (i16 != 2) {
                return false;
            }
            if (context != null) {
                co.a.makeText(context, context.getString(R.string.wu), 1).show();
            }
            return true;
        }
        if (context != null) {
            if (rg0.j1.d().n()) {
                rg0.j1.d().m();
            } else if (com.tencent.mm.network.v2.a(context)) {
                c5.a(context);
            } else {
                co.a.makeText(context, context.getString(R.string.fcf, 1, Integer.valueOf(i17)), 1).show();
            }
        }
        return true;
    }

    public final int v(int i16) {
        if (i16 == 1) {
            return 34;
        }
        if (i16 == 0) {
            return 4;
        }
        return i16 == 3 ? 42 : 30;
    }

    public final void w(int i16) {
        if (j() instanceof BaseScanUI) {
            int i17 = ((BaseScanUI) j()).f149850w1;
            if (i17 != 1) {
                i17 = 2;
            }
            com.tencent.mm.plugin.scanner.model.l2.o(i16, 1, i17, ((BaseScanUI) j()).f149848v1, ((BaseScanUI) j()).R);
        }
    }

    public final void x(int i16) throws UnsupportedEncodingException {
        String strEncode;
        Bundle bundle = this.f254995r;
        if (bundle != null) {
            String string = bundle.getString("stat_url");
            int i17 = this.f255003z;
            if ((i17 == 6 || i17 == 0) && !x8.K0(string)) {
                String strEncode2 = "";
                if (string == null) {
                    string = "";
                }
                try {
                    strEncode = URLEncoder.encode(string, rv.f32703b);
                    try {
                        String str = this.f254986f;
                        if (str == null) {
                            str = "";
                        }
                        strEncode2 = URLEncoder.encode(str, rv.f32703b);
                    } catch (UnsupportedEncodingException e16) {
                        e = e16;
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.QBarStringHandler", e, "", new Object[0]);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13329, strEncode, strEncode2, Integer.valueOf(i16));
                    }
                } catch (UnsupportedEncodingException e17) {
                    e = e17;
                    strEncode = "";
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13329, strEncode, strEncode2, Integer.valueOf(i16));
            }
        }
    }

    public final void y(Activity activity, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBarStringHandler", "search finder contact %s", str);
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        ((dz0.w6) ((f5) bv4.n0.c(f5.class))).getClass();
        s5 s5Var = new s5(arrayList);
        ((HashMap) this.f255001x).put(s5Var, 1);
        rg0.j1.d().g(s5Var);
        this.f254998u = tw4.e1.Q(activity, activity.getString(R.string.yv), activity.getString(R.string.i_b), true, true, new v(this, s5Var));
    }

    public void z(boolean z16) {
        if (!z16) {
            p(true, null);
            return;
        }
        wn3.h hVar = this.f254999v;
        if (hVar != null) {
            hVar.a(1, null);
        }
    }

    public p(String str) {
        this();
        this.f255002y = str;
    }
}
