package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.channel.MMessageActV2;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelbiz.WXChannelStartLive;
import dz0.na;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.fo1;
import wq4.m86;

/* loaded from: classes9.dex */
public final class a8 {

    /* renamed from: a, reason: collision with root package name */
    public static final a8 f96521a = new a8();

    /* renamed from: b, reason: collision with root package name */
    public static final List f96522b = ph5.c0.i(1, 2, 7, 8, 9, 10, 11);

    public final void a(JSONObject jSONObject, String str, Intent intent) throws JSONException {
        String str2 = str;
        int i16 = jSONObject.getInt("liveEntryScene");
        boolean z16 = true;
        if (i16 == 15) {
            String string = jSONObject.getString("liveObjectExportId");
            if (string != null && string.length() != 0) {
                z16 = false;
            }
            if (z16) {
                intent.putExtra("KEY_PARAMS_DO_ACTION", 16);
                if (jSONObject.has("initDataFromGame")) {
                    intent.putExtra("KEY_PARAMS_DO_ACTION_PARAMS", jSONObject.optString("initDataFromGame"));
                }
                d(jSONObject, str, intent);
            }
            Intent intent2 = new Intent();
            if (jSONObject.has("initDataFromGame")) {
                intent.putExtra("KEY_PARAMS_DO_ACTION_PARAMS", jSONObject.optString("initDataFromGame"));
            }
            c(16, jSONObject, intent2);
            return;
        }
        switch (i16) {
            case 1:
                if (!((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Ie()) {
                    int i17 = xb5.i.f422278a;
                    intent.putExtra("KEY_AUTH_MODE", 2);
                    intent.putExtra("KEY_POST_LIVE_APPID", str2);
                    intent.putExtra("KEY_POST_LIVE_JSON", jSONObject.toString());
                    na naVar = (na) bv4.n0.c(na.class);
                    Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    ((j0) naVar).Rb(context, intent);
                    break;
                } else {
                    d(jSONObject, str, intent);
                    break;
                }
            case 2:
                try {
                    b3 b3Var = b3.f96532a;
                    String string2 = jSONObject.getString("ticket");
                    int i18 = jSONObject.getInt(ConstantsAPI.Token.WX_TOKEN_PLATFORMID_KEY);
                    String string3 = jSONObject.getString("gameUserId");
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderThirdPartyGameLiveUtil", "jumpGameAuthUI platformId:" + i18 + ", appid:" + str2 + ", gameUserId:" + string3 + ", ticket:" + string2, null);
                    m86 m86Var = new m86();
                    m86Var.set(0, str2 == null ? "" : str2);
                    m86Var.set(1, string2);
                    m86Var.set(2, Integer.valueOf(i18));
                    m86Var.set(3, string3);
                    intent.putExtra("KEY_FROM_THIRD_PARTY_SHARE", m86Var.toByteArray());
                    intent.putExtra("KEY_TICKET", string2);
                    intent.putExtra("KEY_APPID", str2);
                    intent.putExtra("KEY_FROM_SCAN", false);
                    na naVar2 = (na) bv4.n0.c(na.class);
                    Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    kotlin.jvm.internal.o.f(context2, "getContext(...)");
                    ((j0) naVar2).Rb(context2, intent);
                    break;
                } catch (Throwable unused) {
                    ah0.z.a(np2.b.f313277b, "AUTH_ERROR_1", false, null, null, false, false, null, 124, null);
                    if (str2 == null) {
                        str2 = "";
                    }
                    e(-1, str2);
                    return;
                }
            case 3:
                c(1, jSONObject, null);
                break;
            case 4:
                c(0, jSONObject, null);
                break;
            case 5:
                c(2, jSONObject, null);
                break;
            case 6:
                c(0, jSONObject, null);
                break;
            case 7:
                String string4 = jSONObject.getString("liveObjectExportId");
                if (string4 != null && string4.length() != 0) {
                    z16 = false;
                }
                if (!z16) {
                    c(3, jSONObject, null);
                    break;
                } else {
                    intent.putExtra("KEY_PARAMS_DO_ACTION", 3);
                    d(jSONObject, str, intent);
                    break;
                }
                break;
            case 8:
                intent.putExtra("KEY_PARAMS_DO_ACTION", 4);
                d(jSONObject, str, intent);
                break;
            case 9:
                String string5 = jSONObject.getString("liveObjectExportId");
                if (string5 != null && string5.length() != 0) {
                    z16 = false;
                }
                if (!z16) {
                    c(5, jSONObject, null);
                    break;
                } else {
                    intent.putExtra("KEY_PARAMS_DO_ACTION", 5);
                    d(jSONObject, str, intent);
                    break;
                }
                break;
            case 10:
                String string6 = jSONObject.getString("liveObjectExportId");
                if (string6 != null && string6.length() != 0) {
                    z16 = false;
                }
                if (!z16) {
                    c(6, jSONObject, null);
                    break;
                } else {
                    intent.putExtra("KEY_PARAMS_DO_ACTION", 6);
                    d(jSONObject, str, intent);
                    break;
                }
            case 11:
                String string7 = jSONObject.getString("liveObjectExportId");
                if (string7 != null && string7.length() != 0) {
                    z16 = false;
                }
                if (!z16) {
                    c(7, jSONObject, null);
                    break;
                } else {
                    intent.putExtra("KEY_PARAMS_DO_ACTION", 7);
                    d(jSONObject, str, intent);
                    break;
                }
                break;
            case 12:
                String string8 = jSONObject.getString("liveObjectExportId");
                if (string8 != null && string8.length() != 0) {
                    z16 = false;
                }
                if (!z16) {
                    c(11, jSONObject, null);
                    break;
                } else {
                    intent.putExtra("KEY_PARAMS_DO_ACTION", 11);
                    d(jSONObject, str, intent);
                    break;
                }
                break;
            default:
                b(10001, "error entry scene", str2);
                break;
        }
    }

    public final void b(int i16, String errMsg, String appid) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        kotlin.jvm.internal.o.g(appid, "appid");
        com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderThirdPartyGameLiveUtil", "fallback errMsg:" + errMsg + ", appid:" + appid, null);
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(com.tencent.mm.sdk.platformtools.a3.f181960a);
        r1Var.t(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.dgf));
        r1Var.g(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.dge));
        r1Var.a(true);
        r1Var.n(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f46478x1));
        r1Var.l(new y7(i16, appid));
        r1Var.o();
    }

    public final void c(int i16, JSONObject jSONObject, Intent intent) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderThirdPartyGameLiveUtil", "jumpGameLiveUI action:" + i16, null);
        String string = jSONObject.getString("liveObjectExportId");
        String strLc = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).lc(11, 8, 65);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String strE = np2.c.e(context);
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
        v52.p3.f378610a.i(i16, intent, string, 0L, strE, strLc, "");
    }

    public final void d(JSONObject json, String appid, Intent intent) {
        kotlin.jvm.internal.o.g(json, "json");
        kotlin.jvm.internal.o.g(appid, "appid");
        kotlin.jvm.internal.o.g(intent, "intent");
        String strOptString = json.optString("extraAntiInfo", "");
        int iOptInt = json.optInt(ConstantsAPI.Token.WX_TOKEN_PLATFORMID_KEY, 0);
        String strOptString2 = json.optString("gameUserId");
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderThirdPartyGameLiveUtil", "jumpGamePostUI platformId:" + iOptInt + ", gameUserId:" + strOptString2, null);
        i62.v vVar = new i62.v(appid, 0, false, null, false, null, 60, null);
        fo1 fo1Var = vVar.f267362u;
        fo1Var.set(7, 1);
        fo1Var.set(6, strOptString);
        fo1Var.set(8, Integer.valueOf(iOptInt));
        fo1Var.set(9, strOptString2);
        vVar.j().K(new z7(intent, appid, 0, strOptString, strOptString2, iOptInt));
    }

    public final void e(int i16, String appid) {
        kotlin.jvm.internal.o.g(appid, "appid");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderThirdPartyGameLiveUtil", "returnBack errCode:" + i16 + ", appid:" + appid, null);
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(appid);
        Bundle bundle = new Bundle();
        WXChannelStartLive.Resp resp = new WXChannelStartLive.Resp();
        resp.errCode = i16;
        resp.extMsg = "";
        if (mVarG == null) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderThirdPartyGameLiveUtil", "can not find app info", null);
            return;
        }
        resp.toBundle(bundle);
        MMessageActV2.Args args = new MMessageActV2.Args();
        args.targetPkgName = mVarG.field_packageName;
        args.bundle = bundle;
        args.flags = 268435456;
        com.tencent.mm.pluginsdk.model.app.k1.g(bundle);
        com.tencent.mm.pluginsdk.model.app.k1.h(bundle);
        MMessageActV2.send(com.tencent.mm.sdk.platformtools.a3.f181960a, args);
    }
}
