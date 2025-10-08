package mh4;

import android.text.TextUtils;
import android.util.Base64;
import com.tencent.mm.plugin.appbrand.app.b8;
import com.tencent.mm.plugin.appbrand.service.q4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.xweb.WebView;
import java.math.BigInteger;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import org.xwalk.core.XWalkEnvironment;
import wq4.dx4;
import wq4.gm;
import wq4.pv5;
import wq4.px6;
import wq4.qx6;
import wq4.rx6;
import wq4.s66;
import wq4.sv3;
import wq4.t20;
import wq4.vx6;
import wq4.wx6;

/* loaded from: classes9.dex */
public class q1 extends a implements com.tencent.mm.network.l0 {

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f305268i;

    /* renamed from: m, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f305269m;

    /* renamed from: n, reason: collision with root package name */
    public final int f305270n;

    /* renamed from: o, reason: collision with root package name */
    public final int f305271o;

    /* renamed from: p, reason: collision with root package name */
    public wx6 f305272p;

    /* renamed from: q, reason: collision with root package name */
    public final vx6 f305273q;

    /* renamed from: r, reason: collision with root package name */
    public final l1 f305274r;

    /* renamed from: s, reason: collision with root package name */
    public long f305275s = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public q1(l1 l1Var) {
        String str;
        float f16;
        float f17;
        long j16;
        String str2;
        nt0.i2 i2VarE;
        this.f305274r = l1Var;
        String str3 = l1Var.f305195b;
        this.f305003e = str3;
        this.f305005g = l1Var.f305218y;
        this.f305004f = l1Var.f305196c;
        int i16 = l1Var.f305199f;
        this.f305002d = l1Var.f305210q;
        this.f305270n = l1Var.f305194a;
        this.f305006h = l1Var.f305219z;
        byte b16 = i16 >= 4001 && i16 <= 4500;
        s66 s66Var = null;
        if (x8.K0(str3) && b16 != true) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebSearch.NetSceneWebSearch", "keyword is unavailable", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.NetSceneWebSearch", "Constructors: keyword=%s", l1Var.f305195b);
        int i17 = l1Var.f305199f;
        this.f305271o = i17;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        if ((l1Var.f305212s == 1) == true) {
            lVar.f66577d = 2676;
            str = "/cgi-bin/mmux-bin/wxaapp/mmuxwxa_weappsearch";
        } else {
            int i18 = l1Var.A;
            if (i18 == 1) {
                lVar.f66577d = 1011;
                str = "/cgi-bin/mmsearch-bin/chatsearch";
            } else if (i18 == 3) {
                lVar.f66577d = 1532;
                str = "/cgi-bin/mmbiz-bin/usrmsg/aiscan_image_retrieval";
            } else if (l1Var.D) {
                lVar.f66577d = 4858;
                str = "/cgi-bin/mmsearch-bin/mmtagsearch";
            } else if (i17 == 123 || i17 == 125 || (1000 <= i17 && i17 <= 1500)) {
                lVar.f66577d = 11451;
                str = "/cgi-bin/mmsearch-bin/mmwebfindersearch";
            } else if (i17 >= 4001 && i17 <= 4500) {
                lVar.f66577d = 8704;
                str = "/cgi-bin/mmsearch-bin/circlesearch_retrieval";
            } else if (i17 < 4501 || i17 > 4600) {
                lVar.f66577d = 719;
                str = "/cgi-bin/micromsg-bin/mmwebsearch";
            } else {
                lVar.f66577d = 7775;
                str = "/cgi-bin/mmsearch-bin/mmwebpresentsearch";
            }
        }
        lVar.f66576c = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.NetSceneWebSearch", "NetSceneWebSearch cgi is:%s", str);
        if (l1Var.A == 3) {
            lVar.f66574a = new px6();
            lVar.f66575b = new qx6();
        } else {
            lVar.f66574a = new vx6();
            lVar.f66575b = new wx6();
        }
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f305269m = oVarA;
        if (l1Var.A == 3) {
            this.f305273q = new vx6();
        } else {
            this.f305273q = (vx6) oVarA.f66620a.f66594a;
        }
        vx6 vx6Var = this.f305273q;
        vx6Var.f412942e = l1Var.f305195b;
        vx6Var.f412941d = l1Var.f305194a;
        vx6Var.f412944g = l1Var.f305197d;
        vx6Var.f412946i = l2.i();
        vx6 vx6Var2 = this.f305273q;
        vx6Var2.f412943f = l1Var.f305196c;
        int i19 = l1Var.H;
        vx6Var2.f412945h = i19 == 0 ? com.tencent.mm.plugin.websearch.o1.a(0) : i19;
        vx6 vx6Var3 = this.f305273q;
        LinkedList linkedList = l1Var.f305198e;
        vx6Var3.f412947m = linkedList;
        vx6Var3.f412948n = l1Var.f305199f;
        vx6Var3.f412949o = l1Var.f305200g;
        vx6Var3.f412950p = l1Var.f305201h;
        vx6Var3.f412951q = l1Var.f305202i;
        vx6Var3.f412953s = l1Var.f305204k;
        vx6Var3.f412952r = l1Var.f305203j;
        vx6Var3.f412954t = l1Var.f305205l;
        LinkedList linkedList2 = l1Var.f305208o;
        vx6Var3.f412957w = linkedList2;
        if (!x8.L0(linkedList2)) {
            Iterator it = linkedList2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    str2 = null;
                    break;
                }
                t20 t20Var = (t20) it.next();
                if (t20Var != null && "parentSearchID".equals(t20Var.f410410d)) {
                    str2 = t20Var.f410412f;
                    break;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.NetSceneWebSearch", "parentSearchID=%s", str2);
            if (!x8.K0(str2) && (i2VarE = nt0.k2.d().e(str2)) != null) {
                String strF = i2VarE.f("extQueryInfo", "");
                if (!x8.K0(strF)) {
                    t20 t20Var2 = new t20();
                    t20Var2.f410410d = "extQueryInfo";
                    t20Var2.f410412f = strF;
                    linkedList2.add(t20Var2);
                }
            }
        }
        vx6 vx6Var4 = this.f305273q;
        vx6Var4.f412956v = l1Var.f305207n;
        vx6Var4.f412958x = l1Var.f305209p;
        vx6Var4.f412959y = l1Var.f305211r;
        vx6Var4.A = l1Var.f305215v;
        vx6Var4.F = oj.C() ? 1 : 0;
        this.f305273q.G = l2.g();
        vx6 vx6Var5 = this.f305273q;
        int i26 = this.f305271o;
        if (i26 == 79 || i26 == 80) {
            s66 s66Var2 = new s66();
            s66Var2.f409647f = 1;
            String str4 = l1Var.F;
            if (!TextUtils.isEmpty(str4)) {
                String[] strArrSplit = str4.split("#");
                if (i26 == 79) {
                    if (strArrSplit.length >= 2) {
                        s66Var2.f409645d = strArrSplit[0];
                        s66Var2.f409649h = strArrSplit[1];
                    }
                } else if (i26 == 80 && strArrSplit.length >= 3) {
                    s66Var2.f409645d = strArrSplit[0];
                    s66Var2.f409649h = strArrSplit[1];
                    s66Var2.f409646e = strArrSplit[2];
                }
                s66Var2.f409648g = l1Var.G;
                s66Var = s66Var2;
            }
        }
        vx6Var5.H = s66Var;
        if (l1Var.f305214u == null) {
            l1Var.f305214u = new rx6();
        }
        rx6 rx6Var = l1Var.f305214u;
        if (rx6Var.f409389e == null) {
            rx6Var.f409389e = new gm();
        }
        gm gmVar = l1Var.f305214u.f409389e;
        int i27 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDisplayMetrics().widthPixels;
        eg5.k kVar = XWalkEnvironment.f321767a;
        gmVar.f400043q = (WebView.getCurrentModuleWebCoreType() == com.tencent.xweb.f1.WV_KIND_PINUS && XWalkEnvironment.o() && XWalkEnvironment.f(TXLiveConstants.PUSH_EVT_ROOM_USERLIST)) != false ? XWalkEnvironment.f321774h : false ? Math.round(i27 / is4.a.g(com.tencent.mm.sdk.platformtools.a3.f181960a)) : Math.round(i27 / js4.e.f());
        int i28 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDisplayMetrics().widthPixels;
        int i29 = l1Var.f305214u.f409389e.f400043q;
        float f18 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDisplayMetrics().density;
        if (this.f305273q.f412946i != null) {
            gm gmVar2 = l1Var.f305214u.f409389e;
            ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
            gmVar2.f400041o = !ru0.p.d().f() ? 1 : 0;
            sv3 sv3Var = this.f305273q.f412946i;
            f16 = sv3Var.f410222d;
            f17 = sv3Var.f410223e;
        } else {
            l1Var.f305214u.f409389e.f400041o = 1;
            f16 = 0.0f;
            f17 = 0.0f;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.NetSceneWebSearch", "websearch location: longitude[%f], latitude[%f], isUsingCached[%d]", Float.valueOf(f16), Float.valueOf(f17), Integer.valueOf(l1Var.f305214u.f409389e.f400041o));
        if (!TextUtils.isEmpty(l1Var.f305217x)) {
            try {
                JSONObject jSONObject = new JSONObject(URLDecoder.decode(l1Var.f305217x));
                dx4 dx4Var = new dx4();
                dx4Var.f397723f = jSONObject.optString("city");
                dx4Var.f397722e = jSONObject.optString("country");
                dx4Var.f397725h = (float) jSONObject.optDouble("latitude");
                dx4Var.f397726i = (float) jSONObject.optDouble("longitude");
                dx4Var.f397721d = jSONObject.optString("poiId");
                dx4Var.f397724g = jSONObject.optString("poiName");
                String strOptString = jSONObject.optString("snsId");
                if (TextUtils.isEmpty(strOptString)) {
                    j16 = 0;
                } else {
                    long jLongValue = new BigInteger(strOptString).longValue();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchApiLogic", "seq %s to snsId %d ", strOptString, Long.valueOf(jLongValue));
                    j16 = jLongValue;
                }
                dx4Var.f397728n = j16;
                if (!TextUtils.isEmpty(dx4Var.f397721d)) {
                    this.f305273q.E = dx4Var;
                }
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebSearch.NetSceneWebSearch", e16, "", new Object[0]);
            }
        }
        rx6 rx6Var2 = l1Var.f305214u;
        if (rx6Var2 != null) {
            try {
                rx6Var2.f409390f = ((b8) ((q4) bv4.n0.c(q4.class))).da();
                this.f305273q.B = new com.tencent.mm.protobuf.g(l1Var.f305214u.toByteArray());
                rx6 rx6Var3 = l1Var.f305214u;
                long j17 = rx6Var3.f409388d;
                String str5 = rx6Var3.f409389e.f400033d;
            } catch (Exception unused) {
            }
        }
        if (l1Var.f305213t != null) {
            try {
                this.f305273q.f412960z = new com.tencent.mm.protobuf.g(l1Var.f305213t.toByteArray());
            } catch (Exception unused2) {
            }
        }
        Object[] objArr = new Object[7];
        objArr[0] = Boolean.valueOf(this.f305273q.f412946i != null);
        objArr[1] = Integer.valueOf(linkedList.size());
        objArr[2] = Integer.valueOf(l1Var.f305199f);
        objArr[3] = Integer.valueOf(l1Var.f305197d);
        objArr[4] = Integer.valueOf(this.f305270n);
        objArr[5] = Integer.valueOf(l1Var.f305201h);
        objArr[6] = Integer.valueOf(l1Var.f305210q);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.NetSceneWebSearch", "contains location = %b | matchUserSize=%d | scene=%d | businessType=%d | isHomePage=%b | sceneActionType=%d | webViewId=%d", objArr);
        if (this.f305273q.f412946i != null) {
            j50.x xVar = (j50.x) bv4.n0.c(j50.x.class);
            sv3 sv3Var2 = this.f305273q.f412946i;
            ((i50.u) xVar).aa(TXLiveConstants.PLAY_EVT_PLAY_PROGRESS, sv3Var2.f410222d, sv3Var2.f410223e, sv3Var2.f410224f);
        }
        if (l1Var.A == 3) {
            px6 px6Var = (px6) this.f305269m.f66620a.f66594a;
            HashMap map = new HashMap();
            map.put("action", "retrieval_by_req_key_circle_search");
            map.put("req_key", l1Var.B);
            map.put("req_business_buffer", Base64.encodeToString(this.f305273q.toByteArrayOrNull(), 2));
            px6Var.f407749d = new JSONObject(map).toString();
        }
        e2.g(4, l1Var.f305199f, l1Var.f305215v, l1Var.f305216w, l1Var.f305200g, l1Var.f305196c, l1Var.f305194a == 1, l1Var.f305218y, true, l1Var.f305195b, "", l1Var.f305197d);
    }

    @Override // mh4.a
    public String K() {
        wx6 wx6Var = this.f305272p;
        return wx6Var != null ? wx6Var.f413832f : "";
    }

    @Override // mh4.a
    public int L() {
        wx6 wx6Var = this.f305272p;
        if (wx6Var != null) {
            return wx6Var.f413830d;
        }
        return 0;
    }

    @Override // mh4.a
    public void M(LinkedList linkedList) {
        vx6 vx6Var = this.f305273q;
        vx6Var.f412947m = linkedList;
        pv5 pv5Var = new pv5();
        pv5Var.f407712d = linkedList.size();
        vx6Var.C = pv5Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f305275s = kc.c();
        e3.g(this.f305271o, 2, 0, 0, "");
        this.f305268i = u0Var;
        return dispatch(sVar, this.f305269m, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        l1 l1Var = this.f305274r;
        int i16 = l1Var.A;
        if (i16 == 1) {
            return 1011;
        }
        if (i16 == 3) {
            return 1532;
        }
        return l1Var.D ? 4858 : 719;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        int i19;
        String str2;
        int i26;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.NetSceneWebSearch", "onGYNetEnd netId %d | errType %d | errCode %d | errMsg %s useTime: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str, Long.valueOf(kc.a() - this.f305275s));
        boolean z16 = i17 == 0 && i18 == 0;
        int i27 = this.f305271o;
        l1 l1Var = this.f305274r;
        if (i17 != 0 || i18 != 0) {
            this.f305268i.onSceneEnd(i17, i18, str, this);
            e2.d(l1Var.f305199f, l1Var.f305215v, l1Var.f305216w, l1Var.f305200g, l1Var.f305196c, l1Var.f305194a == 1, l1Var.f305218y, z16, l1Var.f305195b, l1Var.f305197d);
            e3.g(i27, 3, i17, i18, "");
            return;
        }
        com.tencent.mm.protobuf.f fVar = this.f305269m.f66621b.f66604a;
        if (fVar instanceof qx6) {
            qx6 qx6Var = (qx6) fVar;
            wx6 wx6Var = new wx6();
            this.f305272p = wx6Var;
            wx6Var.setBaseResponse(qx6Var.getBaseResponse());
            this.f305272p.f413832f = qx6Var.f408575d;
        } else if (fVar instanceof wx6) {
            this.f305272p = (wx6) fVar;
        }
        if (this.f305272p != null) {
            int i28 = l1Var.f305199f;
            String str3 = l1Var.f305215v;
            String str4 = l1Var.f305216w;
            String str5 = l1Var.f305200g;
            int i29 = l1Var.f305196c;
            i19 = i27;
            i26 = 3;
            str2 = "";
            e2.d(i28, str3, str4, str5, i29, l1Var.f305194a == 1, l1Var.f305218y, z16, l1Var.f305195b, l1Var.f305197d);
            String str6 = this.f305272p.f413832f;
        } else {
            i19 = i27;
            str2 = "";
            i26 = 3;
        }
        this.f305268i.onSceneEnd(i17, i18, str, this);
        e3.g(i19, i26, i17, i18, str2);
    }
}
