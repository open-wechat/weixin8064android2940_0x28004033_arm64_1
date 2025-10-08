package vt0;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.modelappbrand.LaunchParamsOptional;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchModeParams;
import com.tencent.mm.plugin.appbrand.service.m5;
import com.tencent.mm.plugin.appbrand.service.z4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import dl.jx;
import h21.b5;
import h21.m3;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class f {
    public static void a(StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent, rn0.q qVar) {
        String string;
        if (startAppBrandUIFromOuterEvent == null || qVar == null) {
            return;
        }
        rn0.a aVar = (rn0.a) qVar.x(rn0.a.class);
        if (aVar != null && !x8.K0(aVar.f347181u)) {
            startAppBrandUIFromOuterEvent.f52195g.F = aVar.f347181u;
        }
        if (aVar != null) {
            boolean z16 = aVar.f347183w;
            jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
            try {
                new JSONObject();
                string = new JSONObject().put("isPrivateMessage", z16).toString();
            } catch (JSONException e16) {
                m2.n("MicroMsg.WeAppPrivateMessageNativeExtraData", e16, "", new Object[0]);
                string = "{}";
            }
            jxVar.G = string;
        }
        com.tencent.mm.pluginsdk.ui.tools.g0 g0Var = (com.tencent.mm.pluginsdk.ui.tools.g0) qVar.x(com.tencent.mm.pluginsdk.ui.tools.g0.class);
        if (g0Var == null || x8.K0(g0Var.f181190k)) {
            return;
        }
        startAppBrandUIFromOuterEvent.f52195g.f213351p = g0Var.f181190k;
    }

    public static void b(StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent, rn0.q qVar) {
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        jxVar.f213343h = qVar.f347434h2;
        jxVar.f213336a = qVar.f347430g2;
        jxVar.f213337b = qVar.f347426f2;
        int i16 = qVar.f347494w2;
        jxVar.f213338c = i16;
        jxVar.f213347l = qVar.f347442j2;
        jxVar.f213344i = qVar.f347498x2;
        jxVar.f213350o.f66313h = qVar.f347474r2;
        jxVar.f213348m = i16 != 0;
    }

    public static void c(String str, b5 b5Var, rn0.q qVar) {
        if (!TextUtils.isEmpty(str)) {
            try {
                ((m5) bv4.n0.c(m5.class)).z3(str);
            } catch (Exception unused) {
            }
        }
        ((rd5.t0) rd5.t0.f344539d).a(new e(b5Var, qVar));
    }

    public static void d(rn0.q qVar, StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent) {
        rn0.a aVar = (rn0.a) qVar.x(rn0.a.class);
        if (aVar == null || x8.K0(aVar.P)) {
            return;
        }
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        jxVar.f213355t = aVar.P;
        if (jxVar.f213350o == null) {
            jxVar.f213350o = new LaunchParamsOptional();
        }
        jxVar.f213350o.f66314i = new AppBrandLaunchModeParams("subpackage");
    }

    public static boolean e(rn0.q qVar, b5 b5Var) {
        boolean zB;
        if (b5Var == null) {
            rn0.a aVar = (rn0.a) qVar.x(rn0.a.class);
            zB = aVar != null ? g.b(aVar.f347179s, 16) : false;
            m2.j("MicroMsg.AppBrand.api-message.AppBrandCommonApi", "[showFinancialLicenseFlag] attrs is null, get showFinancialLicenseFlag flag from AppContentAppBrandPiece showFinancialLicenseFlag:%b", Boolean.valueOf(zB));
        } else {
            rn0.a aVar2 = (rn0.a) qVar.x(rn0.a.class);
            if (b5Var.F0() == null || qVar.f347498x2 <= b5Var.F0().f73023d || aVar2 == null) {
                zB = g.b(b5Var.D0() != null ? b5Var.D0().f258306s : 0, 16);
            } else {
                boolean zB2 = g.b(aVar2.f347179s, 16);
                m2.j("MicroMsg.AppBrand.api-message.AppBrandCommonApi", "[showFinancialLicenseFlag] appbrandVersion:%d, appVersion:%d", Integer.valueOf(qVar.f347498x2), Integer.valueOf(b5Var.F0().f73023d));
                zB = zB2;
            }
            m2.j("MicroMsg.AppBrand.api-message.AppBrandCommonApi", "[showFinancialLicenseFlag] use attrs:%b", Boolean.valueOf(zB));
        }
        return zB;
    }

    public static boolean f(rn0.q qVar, b5 b5Var) {
        boolean zB;
        rn0.a aVar = (rn0.a) qVar.x(rn0.a.class);
        if (b5Var == null) {
            zB = aVar != null ? g.b(aVar.f347178r, 1) : false;
            m2.j("MicroMsg.AppBrand.api-message.AppBrandCommonApi", "[isShowFlagshipTag] attrs is null, get showFlagshipFlag from AppContentAppBrandPiece showFlagshipFlag:%b", Boolean.valueOf(zB));
        } else {
            if (b5Var.F0() == null || qVar.f347498x2 <= b5Var.F0().f73023d || aVar == null) {
                zB = g.b(b5Var.D0() != null ? b5Var.D0().f258305r : 0, 1);
            } else {
                boolean zB2 = g.b(aVar.f347178r, 1);
                m2.j("MicroMsg.AppBrand.api-message.AppBrandCommonApi", "[isShowFlagshipTag] appbrandVersion:%d, appVersion:%d", Integer.valueOf(qVar.f347498x2), Integer.valueOf(b5Var.F0().f73023d));
                zB = zB2;
            }
            m2.j("MicroMsg.AppBrand.api-message.AppBrandCommonApi", "[isShowFlagshipTag] use attrs:%b", Boolean.valueOf(zB));
        }
        if (zB) {
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.wxapp_flagship_store, 0) == 1) {
                return true;
            }
        }
        return false;
    }

    public static boolean g(rn0.q qVar, b5 b5Var) {
        boolean zB;
        if (b5Var == null) {
            rn0.a aVar = (rn0.a) qVar.x(rn0.a.class);
            zB = aVar != null ? g.b(aVar.f347176p, 16) : false;
            m2.j("MicroMsg.AppBrand.api-message.AppBrandCommonApi", "[wantShowRelievedBuyFlag] attrs is null, get showRelievedBuyFlag flag from AppContentAppBrandPiece showRelievedBuyFlag:%b", Boolean.valueOf(zB));
        } else {
            rn0.a aVar2 = (rn0.a) qVar.x(rn0.a.class);
            if (b5Var.F0() == null || qVar.f347498x2 <= b5Var.F0().f73023d || aVar2 == null) {
                zB = g.b(b5Var.D0() != null ? b5Var.D0().f258304q : 0, 16);
            } else {
                boolean zB2 = g.b(aVar2.f347176p, 16);
                m2.j("MicroMsg.AppBrand.api-message.AppBrandCommonApi", "[wantShowRelievedBuyFlag] appbrandVersion:%d, appVersion:%d", Integer.valueOf(qVar.f347498x2), Integer.valueOf(b5Var.F0().f73023d));
                zB = zB2;
            }
            m2.j("MicroMsg.AppBrand.api-message.AppBrandCommonApi", "[wantShowRelievedBuyFlag] use attrs:%b", Boolean.valueOf(zB));
        }
        if (!zB) {
            return false;
        }
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.relievedbuy, 0) != 1) {
            return false;
        }
        rn0.a aVar3 = (rn0.a) qVar.x(rn0.a.class);
        return aVar3 != null ? aVar3.f347177q : false;
    }

    public static void h(Context context, String str, String str2, boolean z16, rn0.q qVar, Bundle bundle) {
        String str3;
        String str4;
        StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        jxVar.f213341f = context;
        b(startAppBrandUIFromOuterEvent, qVar);
        a(startAppBrandUIFromOuterEvent, qVar);
        int i16 = bundle.getInt("chat_type", -1);
        if (d3.g4(str)) {
            jxVar.f213339d = TXLiteAVCode.WARNING_SPEAKER_DEVICE_EMPTY;
            jxVar.f213340e = qVar.f347446k2 + ":" + str;
        } else {
            jxVar.f213339d = z16 ? 1008 : 1007;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            if (z16) {
                str3 = ":" + str2;
            } else {
                str3 = "";
            }
            sb6.append(str3);
            sb6.append(":");
            sb6.append(qVar.f347446k2);
            sb6.append(":");
            sb6.append(i16);
            jxVar.f213340e = sb6.toString();
            int i17 = bundle.getInt("stat_scene", 0);
            if (i17 == 2 || i17 == 1) {
                b5 b5VarDa = ((m3) ((z4) bv4.n0.c(z4.class))).da(qVar.f347430g2);
                boolean zG = g(qVar, b5VarDa);
                boolean zF = f(qVar, b5VarDa);
                boolean zE = e(qVar, b5VarDa);
                StringBuilder sb7 = new StringBuilder();
                sb7.append(jxVar.f213340e);
                sb7.append(":");
                sb7.append(zG ? 1 : 0);
                if (z16) {
                    str4 = "";
                } else {
                    str4 = ":" + str2;
                }
                sb7.append(str4);
                sb7.append(":");
                sb7.append(zF ? 1 : 0);
                sb7.append(":");
                sb7.append(zE ? 1 : 0);
                jxVar.f213340e = sb7.toString();
            }
        }
        jxVar.f213359x = bundle;
        jxVar.f213352q = i16;
        jxVar.f213353r = bundle.getString("chatroom_username", "");
        jxVar.f213354s = bundle.getString("chat_username", "");
        jxVar.f213356u = bundle.getString("stat_msg_id", "");
        jxVar.f213358w = bundle.getInt("stat_geta8key_msg_scene", 0);
        jxVar.f213357v = bundle.getString("stat_geta8key_msg_username", "");
        d(qVar, startAppBrandUIFromOuterEvent);
        startAppBrandUIFromOuterEvent.e();
    }

    public static void i(String str, String str2, int i16, String str3, rn0.q qVar, Bundle bundle) {
        StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
        b(startAppBrandUIFromOuterEvent, qVar);
        a(startAppBrandUIFromOuterEvent, qVar);
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        jxVar.f213339d = i16;
        b5 b5VarDa = ((m3) ((z4) bv4.n0.c(z4.class))).da(qVar.f347430g2);
        boolean zG = g(qVar, b5VarDa);
        boolean zF = f(qVar, b5VarDa);
        boolean zE = e(qVar, b5VarDa);
        if (i16 == 1074) {
            jxVar.f213340e = String.format("%s:%s:%s:%s:%s:%s", str, qVar.f347423f, qVar.f347426f2, Integer.valueOf(zG ? 1 : 0), Integer.valueOf(zF ? 1 : 0), Integer.valueOf(zE ? 1 : 0));
            jxVar.D = str3;
        } else if (i16 == 1157) {
            jxVar.f213340e = String.format("%s:%s:%s:%s:%s:%s:%s", str, qVar.f347423f, str2 == null ? "" : str2, qVar.f347426f2, Integer.valueOf(zG ? 1 : 0), Integer.valueOf(zF ? 1 : 0), Integer.valueOf(zE ? 1 : 0));
            jxVar.D = str3;
        } else if (i16 == 1073) {
            jxVar.f213340e = (zG ? 1 : 0) + ":" + (zF ? 1 : 0) + ":" + (zE ? 1 : 0);
        }
        jxVar.f213359x = bundle;
        jxVar.f213352q = bundle.getInt("chat_type", -1);
        jxVar.f213353r = bundle.getString("chatroom_username", "");
        jxVar.f213354s = bundle.getString("chat_username", "");
        jxVar.f213356u = bundle.getString("stat_msg_id", "");
        jxVar.f213358w = bundle.getInt("stat_geta8key_msg_scene", 0);
        jxVar.f213357v = bundle.getString("stat_geta8key_msg_username", "");
        d(qVar, startAppBrandUIFromOuterEvent);
        startAppBrandUIFromOuterEvent.e();
    }

    public static void j(String str, String str2, boolean z16, rn0.q qVar, Bundle bundle) {
        if (TextUtils.isEmpty(qVar.f347450l2)) {
            m2.e("MicroMsg.AppBrand.api-message.AppBrandCommonApi", "visitFromPageWithShareTicketAppMessage shareKey isEmpty, transform to normal visit, talkerUsername[%s] msgUsername[%s] groupChat[%b]", str, str2, Boolean.valueOf(z16));
            h(null, str, str2, z16, qVar, bundle);
            return;
        }
        StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
        b(startAppBrandUIFromOuterEvent, qVar);
        a(startAppBrandUIFromOuterEvent, qVar);
        int i16 = bundle.getInt("chat_type", -1);
        boolean zG4 = d3.g4(str);
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        if (zG4) {
            jxVar.f213339d = TXLiteAVCode.WARNING_SPEAKER_DEVICE_EMPTY;
            jxVar.f213340e = qVar.f347446k2 + ":" + str;
        } else {
            jxVar.f213339d = 1044;
            jxVar.f213340e = qVar.f347446k2 + ":" + i16 + ":" + str;
            int i17 = bundle.getInt("stat_scene", 0);
            if (i17 == 2 || i17 == 1) {
                b5 b5VarDa = ((m3) ((z4) bv4.n0.c(z4.class))).da(qVar.f347430g2);
                jxVar.f213340e += ":" + (g(qVar, b5VarDa) ? 1 : 0) + ":" + (f(qVar, b5VarDa) ? 1 : 0) + ":" + (e(qVar, b5VarDa) ? 1 : 0);
            }
        }
        jxVar.getClass();
        jxVar.getClass();
        LaunchParamsOptional launchParamsOptional = jxVar.f213350o;
        launchParamsOptional.f66310e = qVar.f347450l2;
        launchParamsOptional.f66309d = str;
        jxVar.f213352q = i16;
        jxVar.f213353r = bundle.getString("chatroom_username", "");
        jxVar.f213354s = str;
        jxVar.f213356u = bundle.getString("stat_msg_id", "");
        jxVar.f213358w = bundle.getInt("stat_geta8key_msg_scene", 0);
        jxVar.f213357v = bundle.getString("stat_geta8key_msg_username", "");
        jxVar.f213359x = bundle;
        d(qVar, startAppBrandUIFromOuterEvent);
        startAppBrandUIFromOuterEvent.e();
    }
}
