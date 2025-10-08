package com.tencent.mm.plugin.appbrand.app;

import android.content.Context;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.luggage.sdk.processes.LuggageServiceType;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.modelbiz.WXLaunchWxaRedirectingPage;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeSuspendingMainProcessTriggerCheckEvent;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.appbrand.jsapi.file.OpenFileRequest;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.WechatNativeExtraDataInvokeFunctionalPage;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.eu6;
import wq4.f96;
import wq4.fu6;

@cv4.b(dependencies = {h9.class})
/* loaded from: classes8.dex */
public class l extends bv4.w implements com.tencent.mm.plugin.appbrand.service.h4 {
    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public com.tencent.mm.plugin.appbrand.jsapi.j0 Ab(int i16) {
        return i.a(i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public Pair Bh(int i16) {
        return new Pair(com.tencent.mm.plugin.appbrand.appcache.p.a(i16), Integer.valueOf(R.drawable.f37626dc));
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public void I8() {
        AppBrandRuntimeSuspendingMainProcessTriggerCheckEvent.f70529g.a(false);
        a2.ya(n1.f70850g);
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public List J9() {
        return com.tencent.mm.plugin.appbrand.j0.da();
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public void M6(Context context, String str, String str2, String str3, boolean z16, String str4) {
        OpenFileRequest openFileRequest = new OpenFileRequest();
        openFileRequest.f76236d = str;
        openFileRequest.f76237e = str2;
        openFileRequest.f76238f = str3;
        openFileRequest.f76239g = z16;
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        Class<AppBrandProcessProxyUI> cls = (Class) com.tencent.mm.plugin.appbrand.ipc.d.f73986a.get(str4.replaceFirst(com.tencent.mm.sdk.platformtools.a3.f181961b, ""));
        if (cls == null) {
            cls = AppBrandProcessProxyUI.class;
        }
        AppBrandProcessProxyUI.N6(context, cls, openFileRequest, null, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public Pair Qc(Context context, WXLaunchWxaRedirectingPage.Req req, String str, String str2, String str3) throws JSONException {
        String string;
        String strOptString;
        WechatNativeExtraDataInvokeFunctionalPage wechatNativeExtraDataInvokeFunctionalPage;
        String str4;
        Uri uri = Uri.parse(str2);
        String queryParameter = uri.getQueryParameter("host_appid");
        boolean z16 = true;
        int iO = com.tencent.mm.sdk.platformtools.x8.O(uri.getQueryParameter("wxa_scene"), 1);
        AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
        appBrandLaunchReferrer.f72894d = 7;
        appBrandLaunchReferrer.f72895e = queryParameter;
        try {
            JSONObject jSONObject = new JSONObject(new JSONObject(str3).optString("invokeData"));
            string = jSONObject.getString("miniprogramAppID");
            strOptString = jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH, "__wx__/open-api-redirecting-page");
            jSONObject.put("invokeTicket", req.invokeTicket);
            jSONObject.put("wxa_scene", iO);
            jSONObject.put(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME, str);
            jSONObject.put("callbackActivity", req.callbackActivity);
            wechatNativeExtraDataInvokeFunctionalPage = new WechatNativeExtraDataInvokeFunctionalPage(null, null, null, null, false, 0, null, null, null, null, null, 0, null, null, 16383, null);
            wechatNativeExtraDataInvokeFunctionalPage.b(jSONObject);
            str4 = wechatNativeExtraDataInvokeFunctionalPage.f80661e;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandMixExportLogicService", "openWeappFunctionalPageByDeepLink, get JSONException %s", e16);
            string = "";
            strOptString = "__wx__/open-api-redirecting-page";
            wechatNativeExtraDataInvokeFunctionalPage = null;
            str4 = "";
        }
        if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(string) || wechatNativeExtraDataInvokeFunctionalPage == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandMixExportLogicService", "openWeappFunctionalPageByDeepLink invalid apiName(%s) miniprogramAppID(%s) transferBuffer(%s)", str4, string, str3);
            return Pair.create(-1, "Invalid transferJson");
        }
        j11.w0 w0Var = new j11.w0();
        w0Var.f275952b = string;
        w0Var.f275960f = strOptString;
        w0Var.f275967k = 1111;
        w0Var.f275968l = queryParameter + ":" + str4;
        w0Var.f275975s = appBrandLaunchReferrer;
        w0Var.f275965i = wechatNativeExtraDataInvokeFunctionalPage;
        w0Var.f275954c = wechatNativeExtraDataInvokeFunctionalPage.f80671r;
        HashMap map = com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi.c.f80702a;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi.b bVar = (com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi.b) com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi.c.f80702a.get(wechatNativeExtraDataInvokeFunctionalPage.f80661e);
        if (bVar == null) {
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.FunctionalDirectApiInterceptor", "intercept by directApi[" + bVar.b() + ']', null);
            bVar.c(wechatNativeExtraDataInvokeFunctionalPage, w0Var);
        }
        if (z16) {
            return Pair.create(0, "OK");
        }
        Objects.requireNonNull(str4);
        if (str4.endsWith("openUrl")) {
            ((nc0.d0) ((oc0.u) bv4.n0.c(oc0.u.class))).getClass();
            com.tencent.mm.xwebutil.r0.b("com.tencent.mm.intent.ACTION_START_TOOLS_PROCESS");
        }
        ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(context, w0Var);
        return Pair.create(0, "OK");
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public String Ua(String str, int i16, int i17, int i18) throws Throwable {
        if (ym5.l.e(str)) {
            return "";
        }
        String strD = com.tencent.mm.plugin.appbrand.jsapi.media.l7.d(str, i16, i17, i18);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        return strD == null ? "" : strD;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public String Y1(String str) {
        return com.tencent.mm.plugin.appbrand.l9.b(str);
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public void b7(String str, Parcelable parcelable) {
        com.tencent.mm.plugin.appbrand.ipc.j0.b(str, parcelable);
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public List ib() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("commLib/" + com.tencent.mm.plugin.appbrand.j0.f74029e);
        arrayList.add("commLib/" + com.tencent.mm.plugin.appbrand.j0.f74030f);
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.appbrand.service.i5.class);
        kotlin.jvm.internal.o.e(mVarC, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.appcache.predownload.export.WxaPkgStorageExportServiceImpl");
        for (com.tencent.mm.plugin.appbrand.appcache.predownload.export.c1 c1Var : ((com.tencent.mm.plugin.appbrand.appcache.predownload.export.f1) mVarC).aa()) {
            if (c1Var != null) {
                StringBuilder sb6 = new StringBuilder("firstParty/");
                sb6.append("_" + c1Var.f71383d.hashCode() + '_');
                arrayList.add(sb6.toString());
            }
        }
        return arrayList;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public void ng(com.tencent.mm.plugin.appbrand.service.r5 r5Var) {
        com.tencent.mm.plugin.appbrand.task.s0.B().O(LuggageServiceType.f29142e, r5Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public void p7(com.tencent.mm.plugin.appbrand.service.r5 r5Var) {
        com.tencent.mm.plugin.appbrand.task.s0.B().O(LuggageServiceType.f29143f, r5Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public String p8() {
        return h21.k0.a();
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public void s7() {
        int i16;
        List list;
        List list2;
        if (vc1.a.c() && vc1.a.b()) {
            ze(com.tencent.mm.plugin.appbrand.service.r5.f83601y);
        }
        ((rd5.t0) rd5.t0.f344539d).g(new j(this));
        int iOptInt = 0;
        int i17 = com.tencent.mm.plugin.appbrand.appusage.r0.a(false) ? 1 : 2;
        if (com.tencent.mm.plugin.appbrand.appusage.s0.f72151f) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEntranceReportLogic", "reportEntranceExposed", null);
            com.tencent.mm.plugin.appbrand.appusage.s0.a(2, i17, false);
        }
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        Pair pairC = jc3.i.ga().c(new nc3.c(43));
        Object obj = pairC.first;
        if (!((obj == null || (list2 = ((com.tencent.mm.plugin.newtips.model.q) obj).f143564f) == null || list2.size() <= 0 || pairC.second == null) ? false : true)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandNewTipsUpdate", "checkUpdateNewTips has none redDot data", null);
            return;
        }
        Object obj2 = pairC.second;
        if (obj2 != null) {
            i16 = ((f96) obj2).f398908u;
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandNewTipsUpdate", "newTipsInfo.second is null", null);
            i16 = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandNewTipsUpdate", "redDotTipsId:%d", Integer.valueOf(i16));
        Object obj3 = pairC.first;
        if (obj3 == null || (list = ((com.tencent.mm.plugin.newtips.model.q) obj3).f143564f) == null || list.size() <= 0) {
            kVar = null;
        } else {
            for (com.tencent.mm.plugin.newtips.model.k kVar : ((com.tencent.mm.plugin.newtips.model.q) pairC.first).f143564f) {
                if (kVar.field_tipId == i16 && i16 != 0) {
                    break;
                }
            }
            kVar = null;
        }
        if (kVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandNewTipsUpdate", "checkUpdateNewTips newTipsInfo is null", null);
            return;
        }
        String str = kVar.field_extInfo;
        if (!TextUtils.isEmpty(str)) {
            try {
                iOptInt = new JSONObject(str).optInt("msg_type", 0);
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandNewTipsUpdate", e16, "", new Object[0]);
            }
        }
        fu6 fu6Var = new fu6();
        fu6Var.f399410g = str;
        fu6Var.f399408e = kVar.field_uniqueId;
        fu6Var.f399407d = kVar.field_tipId;
        eu6 eu6Var = new eu6();
        eu6Var.f398523f = kVar.field_icon_url;
        eu6Var.f398522e = kVar.field_title;
        eu6Var.f398521d = kVar.field_showType;
        fu6Var.f399409f = eu6Var;
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().getClass();
        boolean zC = com.tencent.mm.plugin.newtips.model.e.c(kVar);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandNewTipsUpdate", "checkUpdateNewTips extInfo:%s, canShowRedDot:%b, unique_id:%s\uff0ctips_id:%d, title:%s, icon_url:%s, show_type:%d", str, Boolean.valueOf(zC), fu6Var.f399408e, Integer.valueOf(fu6Var.f399407d), kVar.field_title, kVar.field_icon_url, Integer.valueOf(kVar.field_showType));
        if (TextUtils.isEmpty(fu6Var.f399408e)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandNewTipsUpdate", "checkUpdateNewTips unique_id is empty", null);
            return;
        }
        if (zC && iOptInt == 1) {
            long j16 = jCurrentTimeMillis - com.tencent.mm.plugin.appbrand.appusage.h2.f72046a;
            long jLongValue = com.tencent.mm.plugin.appbrand.appusage.h2.f72048c;
            if (jLongValue <= 0) {
                jLongValue = ((Long) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_NEW_TIPS_UPDATE_INTERVAL_TIME_LONG, 60000L)).longValue();
                com.tencent.mm.plugin.appbrand.appusage.h2.f72048c = jLongValue;
            }
            if (j16 < jLongValue && kVar.field_uniqueId.equals(com.tencent.mm.plugin.appbrand.appusage.h2.f72047b)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandNewTipsUpdate", "checkUpdateNewTips interval:%d, lastUpdateUniqueId:%s, field_uniqueId:%s", Long.valueOf(jCurrentTimeMillis - com.tencent.mm.plugin.appbrand.appusage.h2.f72046a), com.tencent.mm.plugin.appbrand.appusage.h2.f72047b, kVar.field_uniqueId);
                return;
            }
            com.tencent.mm.plugin.appbrand.appusage.h2.f72046a = jCurrentTimeMillis;
            com.tencent.mm.plugin.appbrand.appusage.h2.f72047b = kVar.field_uniqueId;
            new com.tencent.mm.plugin.appbrand.appusage.g2(fu6Var, kVar).j();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public void w9(List list) {
        com.tencent.mm.plugin.appbrand.j0.f74028d.a(list);
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public void ze(com.tencent.mm.plugin.appbrand.service.r5 r5Var) {
        com.tencent.mm.plugin.appbrand.task.s0.B().O(LuggageServiceType.f29142e, r5Var);
    }
}
