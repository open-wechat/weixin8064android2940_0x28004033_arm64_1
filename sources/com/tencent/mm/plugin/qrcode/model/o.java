package com.tencent.mm.plugin.qrcode.model;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.util.SparseIntArray;
import b32.a1;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GetA8KeyRedirectEvent;
import com.tencent.mm.autogen.events.OnSearchSearchBoxCtrlInfoChangedEvent;
import com.tencent.mm.modelsimple.j0;
import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;
import com.tencent.mm.plugin.appbrand.service.c5;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.bn;
import dl.cf;
import dz0.w6;
import go3.p;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import mh4.l2;
import mx0.f0;
import mx0.z;
import ox0.y1;
import pp2.f5;
import sb0.e3;
import tb0.u0;
import v55.n0;
import wq4.k4;
import wq4.nh5;
import wq4.sz2;
import wq4.yy2;
import yy0.j1;

/* loaded from: classes9.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    public static final n0 f145750a = new n0(new k());

    /* renamed from: b, reason: collision with root package name */
    public static IListener f145751b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final SparseIntArray f145752c = new b();

    /* renamed from: d, reason: collision with root package name */
    public static final SparseIntArray f145753d = new c();

    /* renamed from: e, reason: collision with root package name */
    public static final SparseIntArray f145754e = new d();

    public static int a(int i16) {
        if (i16 == 30 || i16 == 37 || i16 == 38 || i16 == 40) {
            return 13;
        }
        if (i16 == 4 || i16 == 47) {
            return 12;
        }
        if (i16 == 34) {
            return 24;
        }
        return i16 == 39 ? 5 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:202:0x07ff  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x097b  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x09bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b(com.tencent.mm.plugin.qrcode.model.m r26, q20.k r27, android.content.DialogInterface.OnClickListener r28, java.lang.String r29, int r30, int r31, java.lang.Runnable r32, android.os.Bundle r33, boolean r34) {
        /*
            Method dump skipped, instructions count: 3208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.qrcode.model.o.b(com.tencent.mm.plugin.qrcode.model.m, q20.k, android.content.DialogInterface$OnClickListener, java.lang.String, int, int, java.lang.Runnable, android.os.Bundle, boolean):boolean");
    }

    public static void c(Context context, String str, String str2, int i16, Runnable runnable) {
        Intent intent = new Intent();
        intent.putExtra("feed_short_url", str);
        intent.putExtra("tab_type", 9);
        int i17 = 1;
        if (i16 != 0) {
            if (i16 == 1) {
                i17 = 2;
            } else {
                p.u(i16);
                i17 = 0;
            }
        }
        intent.putExtra("KEY_SCAN_TYPE", i17);
        intent.putExtra("KEY_SCAN_EXPORT_URL", str2);
        intent.getIntExtra("report_scene", 2000);
        ((w6) ((f5) bv4.n0.c(f5.class))).Rb(40, 2, 40, intent);
        intent.putExtra("key_need_related_list", false);
        ((f5) bv4.n0.c(f5.class)).getClass();
        a1.f11528a.w(context, intent, false);
        if (runnable != null) {
            new q3(Looper.getMainLooper()).postDelayed(runnable, 200L);
        }
    }

    public static boolean d(Context context, String str, int i16, int i17, Bundle bundle, Bundle bundle2, int i18, boolean z16, n nVar) {
        m2.j("MicroMsg.scanner.GetA8KeyRedirect", "processAppBrandFullURL, fullURL: " + str, null);
        Uri uri = Uri.parse(str);
        if (uri.getQueryParameter("search_query") == null || uri.getQueryParameter("search_query").length() <= 0) {
            int iO = x8.O(uri.getQueryParameter("wxa_open_scene"), -1);
            if (iO > 0) {
                m2.j("MicroMsg.scanner.GetA8KeyRedirect", "processAppBrandFullURL, override scene:%d from wxa_open_scene", Integer.valueOf(iO));
            } else {
                iO = (x8.O(uri.getQueryParameter("qr_type4wxa"), 0) == 2 ? f145754e : i17 != 22 ? f145752c : f145753d).get(i16);
            }
            if (bundle != null) {
                if (i18 == 37) {
                    bundle.putInt("stat_geta8key_msg_scene", 37);
                } else if (i18 == 38) {
                    bundle.putInt("stat_geta8key_msg_scene", 38);
                } else {
                    bundle.putInt("stat_geta8key_msg_scene", 0);
                }
            }
            int i19 = z16 ? 1374 : iO;
            n0 n0Var = f145750a;
            if (((Boolean) n0Var.b()).booleanValue()) {
                IListener iListener = f145751b;
                if (iListener != null) {
                    iListener.dead();
                    f145751b = null;
                }
                ((h91.n) ((c5) bv4.n0.c(c5.class))).da(context, str, i19, bundle, bundle2, new l(nVar));
            } else {
                ((h91.n) ((c5) bv4.n0.c(c5.class))).da(context, str, i19, bundle, bundle2, null);
            }
            if (!((Boolean) n0Var.b()).booleanValue()) {
                ((p) ((h) nVar).f145746a).z(false);
            }
            return true;
        }
        String queryParameter = uri.getQueryParameter("search_query");
        String queryParameter2 = uri.getQueryParameter("appid");
        String queryParameter3 = uri.getQueryParameter("search_extInfo");
        int iO2 = x8.O(uri.getQueryParameter("debug"), 0);
        int iO3 = x8.O(uri.getQueryParameter(ProviderConstants.API_COLNAME_FEATURE_VERSION), 0);
        OnSearchSearchBoxCtrlInfoChangedEvent onSearchSearchBoxCtrlInfoChangedEvent = new OnSearchSearchBoxCtrlInfoChangedEvent();
        bn bnVar = onSearchSearchBoxCtrlInfoChangedEvent.f51928g;
        bnVar.f212429a = 1;
        bnVar.f212430b = queryParameter2;
        bnVar.f212431c = iO2;
        bnVar.f212432d = iO3;
        bnVar.f212433e = queryParameter3;
        onSearchSearchBoxCtrlInfoChangedEvent.e();
        ((e3) ((u0) bv4.n0.c(u0.class))).getClass();
        Intent intentA = l2.a();
        intentA.putExtra("ftsbizscene", 99999);
        intentA.putExtra("ftsQuery", queryParameter);
        intentA.putExtra("ftsqrcodestring", str);
        ((e3) ((u0) bv4.n0.c(u0.class))).getClass();
        Map mapB = l2.b(300, false, 262144);
        HashMap map = (HashMap) mapB;
        map.put("query", queryParameter);
        u0 u0Var = (u0) bv4.n0.c(u0.class);
        int iD1 = x8.D1((String) map.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), 0);
        ((e3) u0Var).getClass();
        String strF = l2.f(iD1);
        map.put("sessionid", strF);
        ((e3) ((u0) bv4.n0.c(u0.class))).getClass();
        intentA.putExtra("rawUrl", l2.e(mapB, 0));
        intentA.putExtra("key_session_id", strF);
        oq4.l.j(a3.f181960a, "webview", ".ui.tools.fts.MMFTSWebViewUI", intentA, null);
        ((p) ((h) nVar).f145746a).z(false);
        return true;
    }

    public static void e(m mVar, String str, Runnable runnable) {
        OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest = new OpenIMKefuStartConversationRequest();
        openIMKefuStartConversationRequest.f68086e = System.currentTimeMillis();
        openIMKefuStartConversationRequest.f68087f = 1;
        p pVar = (p) mVar;
        openIMKefuStartConversationRequest.f68085d = pVar.j();
        k4 k4Var = new k4();
        openIMKefuStartConversationRequest.f68090i = k4Var;
        k4Var.f402867d = str;
        k4Var.f402868e = str;
        openIMKefuStartConversationRequest.f68098t = true;
        openIMKefuStartConversationRequest.f68094p = true;
        openIMKefuStartConversationRequest.f68095q = openIMKefuStartConversationRequest.f68085d.getString(R.string.hez);
        openIMKefuStartConversationRequest.f68089h = f0.a(openIMKefuStartConversationRequest.f68087f);
        openIMKefuStartConversationRequest.f68096r = true;
        Intent intent = new Intent();
        openIMKefuStartConversationRequest.f68101w = intent;
        intent.putExtra("key_result_receiver", new OpenCustomerServiceChatResultReceiver(q3.createFreeHandler(Looper.getMainLooper()), pVar, runnable));
        ((y1) ((z) bv4.n0.c(z.class))).da(openIMKefuStartConversationRequest);
    }

    public static void f(m mVar, int i16, String str, int i17) {
        Context contextJ = mVar != null ? ((p) mVar).j() : null;
        if (contextJ == null) {
            return;
        }
        GetA8KeyRedirectEvent getA8KeyRedirectEvent = new GetA8KeyRedirectEvent();
        cf cfVar = getA8KeyRedirectEvent.f51721g;
        cfVar.f212489a = i16;
        cfVar.f212490b = str;
        cfVar.f212491c = new WeakReference(contextJ);
        Bundle bundle = new Bundle();
        bundle.putInt("pay_channel", i17);
        cfVar.f212492d = bundle;
        getA8KeyRedirectEvent.f181874d = new a(getA8KeyRedirectEvent, mVar);
        getA8KeyRedirectEvent.b(Looper.myLooper());
    }

    public static void g(Intent intent, q20.k kVar, Bundle bundle) {
        j0 j0Var = (j0) kVar;
        yy2 yy2Var = ((sz2) j0Var.f67210e.f66621b.f66604a).f410304m;
        com.tencent.mm.modelbase.o oVar = j0Var.f67210e;
        if (yy2Var != null) {
            JsapiPermissionWrapper jsapiPermissionWrapper = new JsapiPermissionWrapper();
            nh5 nh5Var = ((sz2) oVar.f66621b.f66604a).f410313v;
            byte[] bArrD = null;
            if (nh5Var != null) {
                try {
                    bArrD = j1.d(nh5Var);
                } catch (Exception unused) {
                }
            }
            jsapiPermissionWrapper.f181715d = bArrD;
            intent.putExtra("scan_jspermission", jsapiPermissionWrapper);
        }
        intent.putExtra("scan_general_ctrl", new GeneralControlWrapper(((sz2) oVar.f66621b.f66604a).f410304m));
        if (bundle != null) {
            intent.putExtra("geta8key_init_request_id", bundle.getInt("geta8key_init_request_id", 0));
            intent.putExtra("serverMsgID", String.valueOf(bundle.getLong("serverMsgID", 0L)));
            intent.putExtra("geta8key_username", bundle.getString("geta8key_username", ""));
            intent.putExtra("msgUsername", bundle.getString("msgUsername", ""));
            intent.putExtra("KMsgType", bundle.getInt("KMsgType", 0));
            intent.putExtra("KAppMsgType", bundle.getInt("KAppMsgType", 0));
        }
    }
}
