package com.tencent.mm.plugin.downloader_app.model;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader.model.j1;
import com.tencent.mm.plugin.downloader.model.t0;
import com.tencent.mm.plugin.downloader_app.ui.TaskItemView;
import com.tencent.mm.plugin.downloader_app.ui.TaskListView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.v3;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import gx.c2;
import gx.v1;
import hx.a2;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import tw4.e1;
import ys1.x0;

/* loaded from: classes9.dex */
public abstract class o {
    public static void a(Context context) {
        if (((ud0.i) ((ud0.l) bv4.n0.c(ud0.l.class))).fa(iw1.d0.clicfg_download_game_ignore_network, false) && w4.s(context)) {
            if ((w4.i(context) == 0) || !(context instanceof Activity)) {
                return;
            }
            v3.b((Activity) context, R.layout.d1_, R.raw.bottomsheet_icon_complain, context.getResources().getColor(R.color.f35394ao), context.getString(R.string.brp), 2000L);
        }
    }

    public static void b(Context context, q0 q0Var, boolean z16) {
        String strEncode;
        if (!z16) {
            vs1.a.b(10, vs1.a.a(q0Var.f91942c), q0Var.f91943d, 23, q0Var.f91945f, "", "");
        }
        if (context == null || q0Var == null) {
            return;
        }
        a aVar = new a();
        ks1.c cVar = q0Var.f91952m;
        aVar.f91871a = cVar.f293866d;
        aVar.f91872b = cVar.f293874o;
        aVar.f91874d = q0Var.f91945f;
        aVar.f91873c = q0Var.f91946g;
        aVar.f91877g = cVar.f293868f;
        aVar.f91878h = cVar.f293869g;
        aVar.f91876f = cVar.f293867e;
        aVar.f91879i = cVar.f293870h;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("DownloadInWidget", 1);
            jSONObject.put("OpInWidget", 1);
        } catch (JSONException unused) {
        }
        try {
            strEncode = URLEncoder.encode(jSONObject.toString(), ProtocolPackage.ServerEncoding);
        } catch (UnsupportedEncodingException unused2) {
            strEncode = null;
        }
        aVar.f91880j = strEncode;
        int i16 = z16 ? 6003 : 6002;
        aVar.f91881k = i16;
        ks1.c cVar2 = q0Var.f91952m;
        aVar.f91882l = cVar2.f293876q;
        aVar.f91884n = 1;
        aVar.f91885o = 1;
        aVar.f91890t = cVar2.f293877r;
        ns1.b.c(9, new ns1.c(aVar.f91874d, i16, -1L, "", null, 0));
        if (!w4.s(context)) {
            e1.D(context, context.getString(R.string.h7r), context.getString(R.string.h7s), context.getString(R.string.g8q), false, new h(aVar, null));
            return;
        }
        i iVar = new i(context, null);
        if (!x8.K0(aVar.f91871a)) {
            int iAa = ((ud0.i) ((ud0.l) bv4.n0.c(ud0.l.class))).aa(iw1.d0.clicfg_download_allow_not_wifi_apk_size, 80);
            long j16 = aVar.f91877g;
            boolean z17 = j16 > 0 && j16 <= ((long) ((iAa * 1024) * 1024));
            if (((ud0.i) ((ud0.l) bv4.n0.c(ud0.l.class))).fa(iw1.d0.clicfg_download_game_ignore_network, false)) {
                aVar.f91882l = w4.i(context) == 0;
                c(aVar, iVar);
                return;
            }
            if ((w4.i(context) == 0) || z17) {
                x.c(aVar.f91874d);
                aVar.f91882l = false;
                c(aVar, iVar);
            } else {
                a2 a2Var = (a2) bv4.n0.c(a2.class);
                j jVar = new j(iVar, aVar);
                ((c2) a2Var).getClass();
                j1.j(context, aVar, jVar);
            }
        }
    }

    public static long c(a aVar, ts1.b bVar) {
        long jB;
        if (!r0.b(aVar.f91874d)) {
            LinkedList linkedListC = r0.c();
            linkedListC.add(aVar.f91874d);
            p0.b(linkedListC, new k());
            r0.a(aVar.f91874d);
        }
        t0 t0Var = new t0(null);
        t0Var.f91787a = aVar.f91871a;
        t0Var.f91788b = aVar.f91872b;
        t0Var.f91790d = aVar.f91873c;
        t0Var.f91793g = aVar.f91874d;
        t0Var.f91791e = aVar.f91878h;
        t0Var.f91795i = aVar.f91883m;
        t0Var.f91796j = false;
        int i16 = aVar.f91884n;
        if (i16 == 0) {
            i16 = 1;
        }
        t0Var.f91792f = i16;
        String str = aVar.f91876f;
        t0Var.f91794h = str;
        t0Var.f91804r = true;
        t0Var.f91798l = aVar.f91881k;
        t0Var.f91803q = aVar.f91880j;
        t0Var.f91800n = aVar.f91882l;
        t0Var.f91808v = aVar.f91885o;
        t0Var.f91805s = aVar.f91888r;
        t0Var.f91806t = aVar.f91887q;
        t0Var.f91807u = aVar.f91886p;
        t0Var.f91797k = aVar.f91889s;
        t0Var.f91809w = aVar.f91890t;
        t0Var.f91810x = aVar.f91875e;
        String str2 = x8.K0(str) ? q7.b("gameDownload") + "/gameApk/" + (System.currentTimeMillis() + ".apk") : q7.b("gameDownload") + "/gameApk/" + str + "/" + (str.replace(".", "") + System.currentTimeMillis() + ".apk");
        m2.j("MicroMsg.DownloadPluginUtil", "gamelog.download, gamedownload, download apk path  = " + str2, null);
        t0Var.f91812z = str2;
        if (aVar.f91879i == 1) {
            ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
            jB = com.tencent.mm.plugin.downloader.model.r0.i().c(t0Var);
        } else {
            ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
            jB = com.tencent.mm.plugin.downloader.model.r0.i().b(t0Var);
        }
        m2.j("MicroMsg.DownloadPluginUtil", " add download task result:[%d], appid[%s]\uff0cdownloaerType[%d]", Long.valueOf(jB), aVar.f91874d, Integer.valueOf(aVar.f91879i));
        if (bVar != null) {
            if (!aVar.f91882l || w4.y(a3.f181960a)) {
                bVar.a(jB > 0 ? ts1.a.OK : ts1.a.FAIL, jB);
            } else {
                bVar.a(ts1.a.WAIT_FOR_WIFI, jB);
            }
        }
        if (aVar.f91882l && !w4.y(a3.f181960a)) {
            String str3 = aVar.f91874d;
            Iterator it = x.f91964e.iterator();
            while (it.hasNext()) {
                x0 x0Var = (x0) ((t) it.next());
                x0Var.getClass();
                int i17 = TaskListView.f92043l2;
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) x0Var.f439205a.getLayoutManager();
                int childCount = linearLayoutManager.getChildCount();
                for (int i18 = 0; i18 <= childCount; i18++) {
                    if (linearLayoutManager.getChildAt(i18) != null) {
                        View childAt = ((ViewGroup) linearLayoutManager.getChildAt(i18)).getChildAt(0);
                        if (childAt.getVisibility() == 0 && (childAt instanceof TaskItemView)) {
                            TaskItemView taskItemView = (TaskItemView) childAt;
                            if (taskItemView.B.f91945f.equals(str3)) {
                                m2.j("MicroMsg.TaskItemView", "onOrderWifiDownload, appId: %s", str3);
                                taskItemView.C = false;
                                taskItemView.post(new ys1.c0(taskItemView));
                            }
                        }
                    }
                }
            }
        }
        return jB;
    }

    public static boolean d(Context context, q0 q0Var) {
        os1.a aVarD = com.tencent.mm.plugin.downloader.model.m0.d(q0Var.f91945f);
        if (aVarD == null) {
            return false;
        }
        if (!w6.k(aVarD.field_filePath)) {
            e1.B(context, context.getString(R.string.hfx), context.getString(R.string.hfy), context.getString(R.string.f48633i23), context.getString(R.string.jq7), false, new c(context, q0Var), new d());
            return false;
        }
        rs1.l.a(aVarD.field_downloadId, false, null);
        vs1.a.b(10, vs1.a.a(q0Var.f91942c), q0Var.f91943d, 44, q0Var.f91945f, "", "");
        return true;
    }

    public static void e(os1.a aVar, q0 q0Var) {
        if (aVar != null) {
            ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
            com.tencent.mm.plugin.downloader.model.r0.i().t(aVar.field_downloadId);
        }
        vs1.a.b(11, vs1.a.a(q0Var.f91942c), q0Var.f91943d, 81, q0Var.f91945f, "", "");
    }

    public static void f(Context context, os1.a aVar, q0 q0Var, boolean z16, ts1.b bVar) throws JSONException, UnsupportedEncodingException {
        if (aVar != null) {
            String strDecode = aVar.field_extInfo;
            if (strDecode == null || !strDecode.contains("OpInWidget")) {
                JSONObject jSONObject = null;
                if (!x8.K0(strDecode)) {
                    try {
                        strDecode = URLDecoder.decode(strDecode, ProtocolPackage.ServerEncoding);
                    } catch (UnsupportedEncodingException unused) {
                    }
                    try {
                        jSONObject = new JSONObject(strDecode);
                    } catch (Exception unused2) {
                    }
                }
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                try {
                    jSONObject.put("OpInWidget", 1);
                } catch (JSONException unused3) {
                }
                try {
                    strDecode = URLEncoder.encode(jSONObject.toString(), ProtocolPackage.ServerEncoding);
                } catch (UnsupportedEncodingException unused4) {
                }
            }
            aVar.field_extInfo = strDecode;
            aVar.field_downloadType = 1;
            l lVar = new l(context, bVar);
            if (w4.s(context)) {
                boolean zFa = ((ud0.i) ((ud0.l) bv4.n0.c(ud0.l.class))).fa(iw1.d0.clicfg_download_game_ignore_network, false);
                if (zFa) {
                    x.c(aVar.field_appId);
                    g(aVar, w4.i(context) == 0, lVar);
                } else {
                    if (w4.i(context) == 0) {
                        x.c(aVar.field_appId);
                        g(aVar, false, lVar);
                    } else {
                        a2 a2Var = (a2) bv4.n0.c(a2.class);
                        long j16 = aVar.field_downloadId;
                        n nVar = new n(lVar, aVar);
                        ((c2) a2Var).getClass();
                        j1.h(context, j16, zFa, nVar);
                    }
                }
            } else {
                e1.D(context, context.getString(R.string.h7r), context.getString(R.string.h7s), context.getString(R.string.g8q), false, new m(aVar, lVar));
            }
            ns1.c cVar = new ns1.c();
            cVar.a(aVar);
            ns1.b.c(10, cVar);
        }
        if (z16) {
            vs1.a.b(10, vs1.a.a(q0Var.f91942c), q0Var.f91943d, 6, q0Var.f91945f, "", "");
        }
    }

    public static boolean g(os1.a aVar, boolean z16, ts1.b bVar) {
        if (!r0.b(aVar.field_appId)) {
            LinkedList linkedListC = r0.c();
            linkedListC.add(aVar.field_appId);
            p0.b(linkedListC, null);
            r0.a(aVar.field_appId);
        }
        aVar.field_showNotification = false;
        aVar.field_fromDownloadApp = true;
        aVar.field_downloadInWifi = z16;
        aVar.field_reserveInWifi = z16;
        com.tencent.mm.plugin.downloader.model.m0.k(aVar);
        ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        boolean zW = com.tencent.mm.plugin.downloader.model.r0.i().w(aVar.field_downloadId);
        if (bVar != null) {
            bVar.a(zW ? ts1.a.OK : ts1.a.FAIL, aVar.field_downloadId);
        }
        return zW;
    }
}
