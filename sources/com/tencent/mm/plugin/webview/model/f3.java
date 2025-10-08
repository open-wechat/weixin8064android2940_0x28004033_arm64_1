package com.tencent.mm.plugin.webview.model;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.channel.MMessageActV2;
import com.tencent.mm.opensdk.modelmsg.SendAuth;
import com.tencent.mm.opensdk.modelmsg.SendTdiAuth;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.bj6;
import wq4.d45;
import wq4.hj5;
import wq4.jj5;
import wq4.ug3;
import wq4.yi6;
import wq4.yl4;
import wq4.zi6;

/* loaded from: classes6.dex */
public class f3 {

    /* renamed from: a */
    public final Context f172835a;

    /* renamed from: b */
    public String f172836b;

    /* renamed from: c */
    public final String f172837c;

    /* renamed from: d */
    public final String f172838d;

    /* renamed from: e */
    public final String f172839e;

    /* renamed from: f */
    public boolean f172840f;

    /* renamed from: g */
    public final boolean f172841g;

    /* renamed from: h */
    public final String f172842h;

    /* renamed from: i */
    public com.tencent.mm.protobuf.g f172843i;

    public f3(Context context, boolean z16, String str, String str2) {
        this.f172841g = false;
        this.f172835a = context;
        this.f172841g = z16;
        this.f172836b = str;
        this.f172842h = str2;
    }

    public static void a(jj5 jj5Var, LinkedList linkedList) {
        if (n("snsapi_userinfo", jj5Var.f402442d) != null) {
            linkedList.add("snsapi_userinfo");
        } else if (n("snsapi_login", jj5Var.f402442d) != null) {
            linkedList.add("snsapi_login");
        } else {
            linkedList.add("group_sns_login");
        }
    }

    public static Boolean b(jj5 jj5Var, boolean z16) {
        LinkedList linkedList;
        com.tencent.mm.protobuf.g gVar = jj5Var.A;
        Object[] objArr = new Object[3];
        objArr[0] = Boolean.valueOf(gVar != null && gVar.f181696a.length > 0);
        objArr[1] = Boolean.valueOf(jj5Var.B);
        objArr[2] = Boolean.valueOf(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOauthUtil", "gameBuffer is not empty = %s, have gameCenter page = %s, isFromQRCodeScan = %s", objArr);
        if (gVar != null && gVar.f181696a.length > 0 && jj5Var.B) {
            ug3 ug3Var = new ug3();
            try {
                ug3Var.parseFrom(gVar.g());
                LinkedList linkedList2 = ug3Var.f411588d;
                if (linkedList2 != null && !linkedList2.isEmpty()) {
                    zi6 zi6Var = ug3Var.f411590f;
                    if (zi6Var == null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOauthUtil", "interface config is null!", null);
                        return Boolean.FALSE;
                    }
                    yi6 yi6Var = zi6Var.f416046e;
                    if (yi6Var != null && (linkedList = yi6Var.f415260d) != null && !linkedList.isEmpty()) {
                        bj6 bj6Var = ug3Var.f411590f.f416045d;
                        if (bj6Var != null && !x8.K0(bj6Var.f395618f) && !x8.K0(ug3Var.f411590f.f416045d.f395619g) && !x8.K0(ug3Var.f411590f.f416045d.f395617e)) {
                            return Boolean.TRUE;
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOauthUtil", "interface_config title is not enough", null);
                        return Boolean.FALSE;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOauthUtil", "interface_config body is empty", null);
                    return Boolean.FALSE;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOauthUtil", "grant info list is empty!", null);
                return Boolean.FALSE;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDKOauthUtil", "parse proto fail, %s", e16.getMessage());
            }
        }
        return Boolean.FALSE;
    }

    public static jj5 c(d45 d45Var) {
        if (d45Var == null) {
            return null;
        }
        jj5 jj5Var = new jj5();
        jj5Var.BaseResponse = d45Var.BaseResponse;
        jj5Var.f402446h = false;
        jj5Var.f402447i = false;
        jj5Var.f402450o = true;
        jj5Var.f402448m = false;
        jj5Var.f402442d = d45Var.f397083e;
        jj5Var.f402443e = d45Var.f397085g;
        jj5Var.f402444f = d45Var.f397086h;
        jj5Var.f402445g = "";
        jj5Var.f402449n = d45Var.f397087i;
        jj5Var.f402451p = d45Var.f397088m;
        jj5Var.f402452q = d45Var.f397089n;
        jj5Var.f402453r = d45Var.f397090o;
        jj5Var.f402454s = d45Var.f397091p;
        jj5Var.f402455t = d45Var.f397092q;
        jj5Var.f402460y = d45Var.f397093r;
        jj5Var.C = d45Var.f397094s;
        jj5Var.A = d45Var.f397096u;
        jj5Var.B = d45Var.f397097v;
        return jj5Var;
    }

    public static void g(final Activity activity) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOauthUtil", "delayFish activity: " + activity, null);
        activity.overridePendingTransition(R.anim.p, R.anim.p);
        rd5.u0 u0Var = rd5.t0.f344539d;
        Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.webview.model.f3$$a
            @Override // java.lang.Runnable
            public final void run() {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOauthUtil", "delayFish activity done", null);
                activity.finish();
            }
        };
        long j16 = eo.h.c(28) ? 10L : 500L;
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(runnable, j16, false);
    }

    public static String l(LinkedList linkedList) {
        Iterator it = linkedList.iterator();
        String str = "";
        while (it.hasNext()) {
            str = str + ((String) it.next()) + ", ";
        }
        return str;
    }

    public static boolean m(jj5 jj5Var) {
        LinkedList linkedList = new LinkedList(jj5Var.f402442d);
        Iterator it = jj5Var.f402442d.iterator();
        while (true) {
            boolean z16 = true;
            boolean z17 = false;
            if (!it.hasNext()) {
                break;
            }
            yl4 yl4Var = (yl4) it.next();
            if (yl4Var != null) {
                if (!"snsapi_friend".equals(yl4Var.f415316d) && !"snsapi_wxaapp_info".equals(yl4Var.f415316d)) {
                    z16 = false;
                }
                z17 = z16;
            }
            if (z17 || p(yl4Var)) {
                linkedList.remove(yl4Var);
            }
        }
        return linkedList.size() != 0;
    }

    public static yl4 n(String str, LinkedList linkedList) {
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            yl4 yl4Var = (yl4) it.next();
            if (str.equals(yl4Var.f415316d)) {
                return yl4Var;
            }
        }
        return null;
    }

    public static boolean p(yl4 yl4Var) {
        if (yl4Var == null) {
            return false;
        }
        return "snsapi_userinfo".equals(yl4Var.f415316d) || "snsapi_login".equals(yl4Var.f415316d) || "group_sns_login".equals(yl4Var.f415316d);
    }

    public void d(int i16, SendAuth.Options options, String str, int i17, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOauthUtil", "dealWithCancel", null);
        boolean z17 = this.f172841g;
        Context context = this.f172835a;
        if (z17) {
            rg0.j1.d().g(new l1(2, this.f172842h, null, 0));
            ((MMActivity) context).finish();
            return;
        }
        String strK = k(this.f172836b);
        rg0.j1.d().g(new n1(2, this.f172836b, this.f172839e, strK, null, 0, this.f172837c, this.f172843i, str, i17, z16));
        SendAuth.Resp resp = new SendAuth.Resp();
        resp.transaction = this.f172838d;
        resp.errCode = i16;
        resp.lang = "zh_CN";
        resp.country = "";
        if (x8.K0(resp.state)) {
            resp.state = this.f172839e;
        }
        h(strK, resp, options);
        ((MMActivity) context).finish();
    }

    public void e(e3 e3Var, String str, SendAuth.Options options) {
        SendAuth.Resp resp;
        String strB = e3Var.b();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOauthUtil", "dealWithLoginCallback url : %s", strB);
        String strK = k(this.f172836b);
        String queryParameter = null;
        if (x8.K0(strK)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDKOauthUtil", "dealWithLoginCallback pkg nil", null);
            return;
        }
        boolean zEquals = str.trim().equals("snsapi_wxaapp_info");
        if (e3Var.c() == null || e3Var.c().f181696a.length <= 0) {
            resp = new SendAuth.Resp();
        } else {
            SendTdiAuth.Resp resp2 = new SendTdiAuth.Resp(Bundle.EMPTY);
            resp2.tdiAuthBuffer = e3Var.c().g();
            resp = resp2;
        }
        resp.transaction = this.f172838d;
        resp.lang = "zh_CN";
        resp.country = "";
        Uri uri = !x8.K0(strB) ? Uri.parse(strB) : null;
        if (uri != null) {
            queryParameter = uri.getQueryParameter("code");
            resp.state = uri.getQueryParameter("state");
            resp.errStr = uri.getQueryParameter(TPReportKeys.PlayerStep.PLAYER_REASON);
        } else {
            resp.state = this.f172839e;
        }
        if (!x8.K0(queryParameter) || zEquals) {
            if ((queryParameter != null ? queryParameter : "").toLowerCase().equals("authdeny")) {
                resp.errCode = -4;
            } else {
                resp.errCode = 0;
                if (zEquals) {
                    resp.authResult = true;
                } else {
                    resp.code = queryParameter;
                }
            }
        } else {
            resp.errCode = -1;
        }
        if (!zEquals) {
            resp.url = strB;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOauthUtil", "dealWithLoginCallback, pkg:%s code:%s errCode:%d state:%s type:%d", strK, resp.code, Integer.valueOf(resp.errCode), resp.state, Integer.valueOf(resp.getType()));
        h(strK, resp, options);
        ((MMActivity) this.f172835a).finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(android.content.Context r13, com.tencent.mm.plugin.webview.model.e3 r14, java.lang.String r15, int r16, java.lang.String r17, int r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, com.tencent.mm.opensdk.modelmsg.SendAuth.Options r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.model.f3.f(android.content.Context, com.tencent.mm.plugin.webview.model.e3, java.lang.String, int, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, com.tencent.mm.opensdk.modelmsg.SendAuth$Options, boolean):void");
    }

    public final void h(String str, SendAuth.Resp resp, SendAuth.Options options) {
        if (this.f172840f) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOauthUtil", "doCallback has callback", null);
            return;
        }
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOauthUtil", "doCallback pkg is empty", null);
            return;
        }
        this.f172840f = true;
        Bundle bundle = new Bundle();
        resp.toBundle(bundle);
        com.tencent.mm.pluginsdk.model.app.k1.g(bundle);
        MMessageActV2.Args args = new MMessageActV2.Args();
        args.targetPkgName = str;
        args.bundle = bundle;
        if (options != null && !x8.K0(options.callbackClassName)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOauthUtil", "doCallback options.callbackClassName:" + options.callbackClassName, null);
            args.targetClassName = options.callbackClassName;
            args.flags = options.callbackFlags;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOauthUtil", "doCallback pkg:" + str, null);
        MMessageActV2.send(this.f172835a, args);
    }

    public void i(int i16, LinkedList linkedList, int i17, String str, com.tencent.mm.protobuf.g gVar, boolean z16) {
        StringBuilder sb6 = new StringBuilder();
        for (int i18 = 0; i18 < linkedList.size(); i18++) {
            sb6.append((String) linkedList.get(i18));
            sb6.append(",");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOauthUtil", "doQRCodeOauthAuthorizeConfirm selectedScopes: %s", sb6.toString());
        rg0.j1.d().g(new l1(i16, str, linkedList, i17, gVar, z16));
    }

    public void j(int i16, LinkedList linkedList, int i17, String str, int i18, com.tencent.mm.protobuf.g gVar, Boolean bool, boolean z16) {
        StringBuilder sb6 = new StringBuilder();
        for (int i19 = 0; i19 < linkedList.size(); i19++) {
            sb6.append((String) linkedList.get(i19));
            sb6.append(",");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOauthUtil", "doSDKOauthAuthorizeConfirm selectedScopes: %s, isOption1:%b", sb6.toString(), Boolean.valueOf(z16));
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        String str3 = this.f172836b;
        rg0.j1.d().g(new n1(i16, str3, this.f172839e, k(str3), linkedList, i17, this.f172837c, this.f172843i, str, i18, gVar, bool, z16));
    }

    public final String k(String str) {
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarI = com.tencent.mm.pluginsdk.model.app.w.i(str, false, false);
        if (mVarI != null) {
            return mVarI.field_packageName;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SDKOauthUtil", "dealWithCancel getAppInfo null; appid: %s", str);
        return null;
    }

    public final boolean o(int i16) {
        if (i16 == 1 || i16 == 2 || i16 == 7 || i16 == 8) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDKOauthUtil", "isNetworkAvailable false, errType = " + i16, null);
            return false;
        }
        if (com.tencent.mm.sdk.platformtools.w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDKOauthUtil", "isNetworkAvailable false, not connected", null);
        return false;
    }

    public void q(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var, SendAuth.Options options) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOauthUtil", "onQRCodeOauthAuthorizeConfirmEnd errType:%d errCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        Context context = this.f172835a;
        if (i16 == 0 && i17 == 0) {
            ((MMActivity) context).finish();
        } else if (o(i16)) {
            s(str, options);
        } else {
            s(context.getString(R.string.l8c), options);
        }
    }

    public void r(Context context, String str, int i16, String str2, int i17, String str3, String str4, int i18, int i19, String str5, com.tencent.mm.modelbase.n1 n1Var, SendAuth.Options options, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOauthUtil", "onSDKOauthAuthorizeConfirmEnd errType:%d errCode:%d", Integer.valueOf(i18), Integer.valueOf(i19));
        if (i18 != 0 || i19 != 0) {
            if (o(i18)) {
                s(str5, options);
                return;
            } else {
                s(this.f172835a.getString(R.string.l8c), options);
                return;
            }
        }
        n1 n1Var2 = (n1) n1Var;
        hj5 resp = (hj5) n1Var2.f172959d.f66621b.f66604a;
        String strH = ym5.l.h(new LinkedList(n1Var2.f172962g), ",");
        kotlin.jvm.internal.o.g(resp, "resp");
        f(context, new c3(resp), str, i16, str2, i17, str3, str4, strH, options, z16);
    }

    public final void s(String str, SendAuth.Options options) {
        Context context = this.f172835a;
        tw4.e1.s(context, str, context.getString(R.string.l8b), new j3(this, str, options));
    }

    public f3(Context context, String str, String str2, String str3, String str4) {
        this.f172841g = false;
        this.f172835a = context;
        this.f172836b = str;
        this.f172838d = str2;
        this.f172839e = str3;
        this.f172840f = false;
        this.f172837c = str4;
    }
}
