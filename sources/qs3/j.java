package qs3;

import android.content.Intent;
import android.util.LruCache;
import bv4.n0;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.lite.logic.z0;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.l0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.rtmp.TXLiveConstants;
import kotlin.Result;
import kotlin.ResultKt;
import mx3.s1;
import nt0.kc;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class j {

    /* renamed from: c, reason: collision with root package name */
    public static JSONObject f339565c;

    /* renamed from: e, reason: collision with root package name */
    public static long f339567e;

    /* renamed from: a, reason: collision with root package name */
    public static final j f339563a = new j();

    /* renamed from: b, reason: collision with root package name */
    public static final LruCache f339564b = new LruCache(10);

    /* renamed from: d, reason: collision with root package name */
    public static String f339566d = "";

    public static final void a(String key) {
        SnsMethodCalculate.markStartTimeMs("cleanOldVangogh", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        kotlin.jvm.internal.o.g(key, "key");
        try {
            synchronized (f339563a) {
                try {
                } finally {
                    SnsMethodCalculate.markEndTimeMs("cleanOldVangogh", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
                }
            }
            com.tencent.mm.plugin.sns.storage.k0 k0Var = new com.tencent.mm.plugin.sns.storage.k0();
            k0Var.field_key = key;
            l4.sa().get(k0Var, new String[0]);
            l4.sa().delete(k0Var, new String[0]);
        } catch (Throwable th6) {
            m2.e("SnsAd.VangoghPageLoader", "clean old data error " + th6.getMessage(), null);
        }
    }

    public static final y b(long j16, String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("getDynamicElement", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        try {
            j jVar = f339563a;
            y yVarC = jVar.c(e(jVar, j16, str == null ? "" : str, str2 == null ? "" : str2, null, 8, null));
            SnsMethodCalculate.markEndTimeMs("getDynamicElement", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
            return yVarC;
        } catch (Throwable th6) {
            m2.e("SnsAd.VangoghPageLoader", "there is an exception, " + th6.getMessage(), null);
            SnsMethodCalculate.markEndTimeMs("getDynamicElement", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
            return null;
        }
    }

    public static /* synthetic */ String e(j jVar, long j16, String str, String str2, String str3, int i16, Object obj) {
        SnsMethodCalculate.markStartTimeMs("getDynamicKey$default", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        if ((i16 & 8) != 0) {
            str3 = null;
        }
        String strD = jVar.d(j16, str, str2, str3);
        SnsMethodCalculate.markEndTimeMs("getDynamicKey$default", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        return strD;
    }

    public static final String f() {
        SnsMethodCalculate.markStartTimeMs("getVangoghLibVersion", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f339567e > 10000) {
            f339567e = jCurrentTimeMillis;
            m2.j("SnsAd.VangoghPageLoader", "it is going to check vangogh version!", null);
            try {
                f339566d = f339563a.g();
            } catch (Throwable th6) {
                pw3.p.c("getVangoghLibVersion", th6);
            }
        }
        String str = f339566d;
        SnsMethodCalculate.markEndTimeMs("getVangoghLibVersion", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        return str;
    }

    public static final boolean h(y yVar) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("hasCanvas", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        boolean z17 = true;
        if (!i(yVar)) {
            SnsMethodCalculate.markStartTimeMs("hasOnetimeCanvas", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
            if (yVar == null) {
                SnsMethodCalculate.markEndTimeMs("hasOnetimeCanvas", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
                z16 = false;
            } else {
                z16 = yVar.b().length() > 0;
                SnsMethodCalculate.markEndTimeMs("hasOnetimeCanvas", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
            }
            if (!z16) {
                z17 = false;
            }
        }
        SnsMethodCalculate.markEndTimeMs("hasCanvas", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        return z17;
    }

    public static final boolean i(y yVar) {
        SnsMethodCalculate.markStartTimeMs("hasDynamicCanvas", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        if (yVar == null) {
            SnsMethodCalculate.markEndTimeMs("hasDynamicCanvas", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
            return false;
        }
        boolean z16 = yVar.a().length() > 0;
        SnsMethodCalculate.markEndTimeMs("hasDynamicCanvas", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        return z16;
    }

    public final y c(String key) {
        LruCache lruCache;
        y yVar;
        SnsMethodCalculate.markStartTimeMs("getDynamicElement", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        kotlin.jvm.internal.o.g(key, "key");
        synchronized (this) {
            try {
                lruCache = f339564b;
                yVar = (y) lruCache.get(key);
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("getDynamicElement", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
                throw th6;
            }
        }
        if (yVar == null) {
            com.tencent.mm.plugin.sns.storage.k0 k0Var = new com.tencent.mm.plugin.sns.storage.k0();
            k0Var.field_key = key;
            l0 l0VarSa = l4.sa();
            if (l0VarSa != null) {
                l0VarSa.get(k0Var, new String[0]);
            }
            String str = k0Var.field_dynamicCanvas;
            if (str == null) {
                str = "";
            }
            String str2 = k0Var.field_onetimeCanvas;
            if (str2 == null) {
                str2 = "";
            }
            y yVar2 = new y(str, str2, k0Var.field_createdTime);
            if (h(yVar2)) {
                synchronized (this) {
                    try {
                    } catch (Throwable th7) {
                        SnsMethodCalculate.markEndTimeMs("getDynamicElement", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
                        throw th7;
                    }
                }
            }
            yVar = yVar2;
        }
        SnsMethodCalculate.markEndTimeMs("getDynamicElement", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        return yVar;
    }

    public final String d(long j16, String dynamicInfo, String uxInfo, String str) {
        String string;
        SnsMethodCalculate.markStartTimeMs("getDynamicKey", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        kotlin.jvm.internal.o.g(dynamicInfo, "dynamicInfo");
        kotlin.jvm.internal.o.g(uxInfo, "uxInfo");
        SnsMethodCalculate.markStartTimeMs("ensureSupport", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        if (f339565c == null) {
            f339565c = nr3.e.a();
        }
        SnsMethodCalculate.markEndTimeMs("ensureSupport", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        JSONObject jSONObject = f339565c;
        if (jSONObject == null || (string = jSONObject.toString()) == null) {
            string = "";
        }
        if (str == null) {
            str = f();
        }
        String strA = z2.a(j16 + uxInfo + dynamicInfo + string + str);
        kotlin.jvm.internal.o.f(strA, "getMD5String(...)");
        SnsMethodCalculate.markEndTimeMs("getDynamicKey", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        return strA;
    }

    public final String g() {
        boolean z16;
        WxaLiteAppInfo wxaLiteAppInfoZb;
        Object objM311constructorimpl;
        SnsMethodCalculate.markStartTimeMs("getVangoghVersion", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        m2.j("SnsAd.VangoghPageLoader", "it is going to get vangogh version", null);
        SnsMethodCalculate.markStartTimeMs("supportVangoghVersion", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasSwitch");
        iw1.e0 e0Var = (iw1.e0) n0.c(iw1.e0.class);
        boolean z17 = false;
        if (e0Var == null) {
            SnsMethodCalculate.markEndTimeMs("supportVangoghVersion", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasSwitch");
            z16 = false;
        } else {
            int iSa = ((oy1.e) e0Var).sa(iw1.c0.clicfg_ad_vangogh_page_support_version, 1);
            m2.j("SnsAd.DynamicCanvas", "Vangogh version needed: the switch value is " + iSa, null);
            z16 = iSa > 0;
            SnsMethodCalculate.markEndTimeMs("supportVangoghVersion", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasSwitch");
        }
        if (!z16) {
            SnsMethodCalculate.markEndTimeMs("getVangoghVersion", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
            return "";
        }
        i40.g0 g0Var = (i40.g0) n0.c(i40.g0.class);
        if (g0Var != null) {
            SnsMethodCalculate.markStartTimeMs("supportNewLiteAppInfoMethod", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasSwitch");
            iw1.e0 e0Var2 = (iw1.e0) n0.c(iw1.e0.class);
            if (e0Var2 == null) {
                SnsMethodCalculate.markEndTimeMs("supportNewLiteAppInfoMethod", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasSwitch");
            } else {
                int iSa2 = ((oy1.e) e0Var2).sa(iw1.c0.clicfg_sns_ad_use_new_wx_liteapp_info_method, 0);
                m2.j("SnsAd.DynamicCanvas", "use new wx liteapp info: the switch value is " + iSa2, null);
                boolean z18 = iSa2 > 0;
                SnsMethodCalculate.markEndTimeMs("supportNewLiteAppInfoMethod", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasSwitch");
                z17 = z18;
            }
            if (z17) {
                SnsMethodCalculate.markStartTimeMs("getVangoghLiteAppInfo", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
                try {
                    Result.Companion companion = Result.INSTANCE;
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED, 50);
                    objM311constructorimpl = Result.m311constructorimpl(z0.r().y("wxalite0c45e912005759856ea55eb382e8c509"));
                } catch (Throwable th6) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
                }
                if (Result.m317isFailureimpl(objM311constructorimpl)) {
                    pw3.p.c("sns_ad_lite_app_info", Result.m314exceptionOrNullimpl(objM311constructorimpl));
                }
                if (Result.m317isFailureimpl(objM311constructorimpl)) {
                    objM311constructorimpl = null;
                }
                wxaLiteAppInfoZb = (WxaLiteAppInfo) objM311constructorimpl;
                if (wxaLiteAppInfoZb == null) {
                    m2.s("SnsAd.VangoghPageLoader", "the value of getLiteAppItemInfo is null", null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED, 51);
                    wxaLiteAppInfoZb = ((com.tencent.mm.feature.lite.i) g0Var).Zb("wxalite0c45e912005759856ea55eb382e8c509");
                }
                SnsMethodCalculate.markEndTimeMs("getVangoghLiteAppInfo", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
            } else {
                wxaLiteAppInfoZb = ((com.tencent.mm.feature.lite.i) g0Var).Zb("wxalite0c45e912005759856ea55eb382e8c509");
            }
            if (wxaLiteAppInfoZb != null) {
                String strHc = ((com.tencent.mm.feature.lite.i) g0Var).hc(wxaLiteAppInfoZb.path, wxaLiteAppInfoZb.appId, wxaLiteAppInfoZb.signatureKey);
                String str = strHc != null ? strHc : "";
                m2.j("SnsAd.VangoghPageLoader", "the vangogh version is ".concat(str), null);
                SnsMethodCalculate.markEndTimeMs("getVangoghVersion", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
                return str;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getVangoghVersion", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        return "";
    }

    public final void j(long j16, String str, String str2, String str3, String str4, String str5) {
        SnsMethodCalculate.markStartTimeMs("putDynamicElement", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        String strD = d(j16, str, str2, str5);
        SnsMethodCalculate.markStartTimeMs("getCurrentServerTimeSecond", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        long jA = kc.a() / 1000;
        SnsMethodCalculate.markEndTimeMs("getCurrentServerTimeSecond", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        synchronized (this) {
            try {
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("putDynamicElement", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
                throw th6;
            }
        }
        l0 l0VarSa = l4.sa();
        if (l0VarSa != null) {
            com.tencent.mm.plugin.sns.storage.k0 k0Var = new com.tencent.mm.plugin.sns.storage.k0();
            k0Var.field_key = strD;
            k0Var.field_pageId = String.valueOf(j16);
            k0Var.field_dynamicInfo = str;
            k0Var.field_createdTime = jA;
            k0Var.field_dynamicCanvas = str3;
            k0Var.field_onetimeCanvas = str4;
            SnsMethodCalculate.markStartTimeMs("upsert", "com.tencent.mm.plugin.sns.storage.AdDynamicCanvasInfoStorage");
            if (!l0VarSa.insert(k0Var)) {
                l0VarSa.update(k0Var, new String[0]);
            }
            SnsMethodCalculate.markEndTimeMs("upsert", "com.tencent.mm.plugin.sns.storage.AdDynamicCanvasInfoStorage");
        }
        SnsMethodCalculate.markEndTimeMs("putDynamicElement", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
    }

    public final void k(long j16, String str, String str2, int i16, c65.b bVar, Intent intent, di5.p pVar) {
        SnsMethodCalculate.markStartTimeMs("request", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        String strF = f();
        mx3.a aVar = new mx3.a();
        aVar.f307504d = false;
        aVar.f307505e = strF;
        aVar.f307506f = intent != null ? intent.getIntExtra("sns_landing_page_is_direct_download", 0) : 0;
        s1.e(j16, 0, 0, i16, str2, str, aVar, new g(pVar), bVar);
        SnsMethodCalculate.markEndTimeMs("request", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
    }
}
