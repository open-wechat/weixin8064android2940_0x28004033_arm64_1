package com.tencent.kinda.framework.app;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Vibrator;
import android.provider.Settings;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.View;
import android.view.WindowManager;
import androidx.lifecycle.y;
import bv4.n0;
import com.tencent.kinda.framework.widget.base.MMKView;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.framework.widget.tools.MMKViewUtil;
import com.tencent.kinda.gen.AndroidDpiLevel;
import com.tencent.kinda.gen.IOSDevice;
import com.tencent.kinda.gen.IPlatformUtil;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.KView;
import com.tencent.kinda.gen.LocationInfoStruct;
import com.tencent.kinda.gen.Platform;
import com.tencent.kinda.gen.VoidF32F32BoolCallback;
import com.tencent.kinda.gen.VoidStringCallback;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.CheckLanguageChangeEvent;
import com.tencent.mm.feature.lite.i;
import com.tencent.mm.framework.app.UIPageFragmentActivity;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.lite.api.h;
import com.tencent.mm.plugin.newtips.model.q;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.model.app.k1;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.repairer.config.pay.RepairerConfigKindaUseMMMetric;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q9;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.wallet_core.ui.h1;
import com.tencent.mm.wallet_core.ui.r1;
import cw3.c0;
import dj.w;
import ej.l;
import eo.a;
import i40.g0;
import i60.m;
import iw1.d0;
import iw1.e0;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.y0;
import n20.e;
import nt0.ed;
import nt0.fd;
import nt0.gd;
import nt0.jd;
import nt0.z9;
import o20.g;
import org.json.JSONException;
import org.json.JSONObject;
import pb0.p3;
import qb0.f0;
import qy1.d;
import rf4.u1;
import rg0.j1;
import rq3.t;
import ru0.c;
import ru0.p;
import tq4.lf;
import v55.c1;
import vn.w0;
import wq4.b1;
import wq4.dk6;
import wq4.et6;
import wq4.v4;
import xq3.b;
import yt4.e1;
import yt4.i0;

/* loaded from: classes10.dex */
public class KindaPlatformUtil implements IPlatformUtil {
    private static final String DCEP_PACKAGE = "cn.gov.pbc.dcep";
    private static final String SINGLE_BYTE_CHARSET_FOR_SAVE = "ISO-8859-1";
    private static final int[] sKindaUseMMMetric = {-1};
    private VoidStringCallback languageChangeCallback = null;
    private final String TAG = "KindaPlatformUtil";
    private final String KINDA_PLATFORM_UTIL_MMKV_PATH = "kinda_platform_util_mmkv_path";
    private final String YUAN_BAO_ID_FOR_OLDER_USER_STATE_KEY = "yuanbao_is_for_older_user_state";
    private final IListener checkLanguageChangeIListener = new IListener<CheckLanguageChangeEvent>(b0.f50648d) { // from class: com.tencent.kinda.framework.app.KindaPlatformUtil.1
        public AnonymousClass1(y yVar) {
            super(yVar);
            this.__eventId = -1187832230;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(CheckLanguageChangeEvent checkLanguageChangeEvent) {
            if (KindaPlatformUtil.this.languageChangeCallback == null) {
                return true;
            }
            KindaPlatformUtil.this.languageChangeCallback.call(KindaPlatformUtil.this.currentLanguageCode());
            return true;
        }
    };

    /* renamed from: com.tencent.kinda.framework.app.KindaPlatformUtil$1 */
    public class AnonymousClass1 extends IListener<CheckLanguageChangeEvent> {
        public AnonymousClass1(y yVar) {
            super(yVar);
            this.__eventId = -1187832230;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(CheckLanguageChangeEvent checkLanguageChangeEvent) {
            if (KindaPlatformUtil.this.languageChangeCallback == null) {
                return true;
            }
            KindaPlatformUtil.this.languageChangeCallback.call(KindaPlatformUtil.this.currentLanguageCode());
            return true;
        }
    }

    /* renamed from: com.tencent.kinda.framework.app.KindaPlatformUtil$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ View val$mmkView;

        public AnonymousClass2(View view) {
            view = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            view.sendAccessibilityEvent(128);
        }
    }

    /* renamed from: com.tencent.kinda.framework.app.KindaPlatformUtil$3 */
    public class AnonymousClass3 implements c {
        final /* synthetic */ VoidF32F32BoolCallback val$callback;

        public AnonymousClass3(VoidF32F32BoolCallback voidF32F32BoolCallback) {
            voidF32F32BoolCallback = voidF32F32BoolCallback;
        }

        @Override // ru0.c
        public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
            m2.j("KindaPlatformUtil", "onGetLocation %b", Boolean.valueOf(z16));
            ((e) ((g) n0.c(g.class))).getClass();
            p.d().k(this);
            if (z16) {
                voidF32F32BoolCallback.call(f16, f17, z16);
                return false;
            }
            voidF32F32BoolCallback.call(0.0f, 0.0f, !z16);
            return false;
        }
    }

    /* renamed from: com.tencent.kinda.framework.app.KindaPlatformUtil$4 */
    public class AnonymousClass4 implements h {
        final /* synthetic */ String val$appid;
        final /* synthetic */ Context val$loadContext;
        final /* synthetic */ String val$path;

        public AnonymousClass4(Context context, String str, String str2) {
            context = context;
            str = str;
            str = str2;
        }

        @Override // com.tencent.mm.plugin.lite.api.h
        public void fail(String str, int i16) {
            ((i) ((g0) n0.c(g0.class))).ld(context, str, str, "preloadLiteApp");
        }

        @Override // com.tencent.mm.plugin.lite.api.h
        public void success(WxaLiteAppInfo wxaLiteAppInfo, int i16) {
            ((i) ((g0) n0.c(g0.class))).ld(context, str, str, "preloadLiteApp");
        }
    }

    /* renamed from: com.tencent.kinda.framework.app.KindaPlatformUtil$5 */
    public class AnonymousClass5 implements l {
        public AnonymousClass5() {
        }

        @Override // ej.l
        public void onJumpAppCancel() {
        }

        @Override // ej.l
        public void onJumpAppCheckExpose() {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            StringBuilder sb6 = new StringBuilder("1,5,,,");
            sb6.append(KindaPlatformUtil.this.getYuanBaoIsForOldUser() ? "2" : "1");
            sb6.append(",1");
            g0Var.kvStat(35858, sb6.toString());
        }

        @Override // ej.l
        public void onJumpAppFail() {
        }

        @Override // ej.l
        public void onJumpAppSuccess() {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            StringBuilder sb6 = new StringBuilder("1,6,,,");
            sb6.append(KindaPlatformUtil.this.getYuanBaoIsForOldUser() ? "2" : "1");
            sb6.append(",1");
            g0Var.kvStat(35858, sb6.toString());
        }

        @Override // ej.l
        public void onJumpDownloadPage() {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            StringBuilder sb6 = new StringBuilder("1,7,,,");
            sb6.append(KindaPlatformUtil.this.getYuanBaoIsForOldUser() ? "2" : "1");
            sb6.append(",1");
            g0Var.kvStat(35858, sb6.toString());
        }
    }

    private void doReportScreenshotPageInfo(String str, ITransmitKvData iTransmitKvData) {
        String str2;
        if (x8.K0(str) || iTransmitKvData == null) {
            return;
        }
        String string = iTransmitKvData.getString("transId");
        LinkedList linkedList = new LinkedList();
        if (!x8.K0(string)) {
            linkedList.add(string);
        }
        str.getClass();
        switch (str) {
            case "WalletPageUI":
                str2 = "client_wallet_page";
                break;
            case "honeyPayCardBackUI":
                str2 = "client_honey_pay_card_detail_page";
                break;
            case "honeyPayCardListUI":
                str2 = "client_honey_pay_card_list_page";
                break;
            case "paidOrderDetail":
                str2 = "client_pay_success_page";
                break;
            case "balanceEntryUIPage":
                str2 = "client_balance_entry_page";
                break;
            default:
                str2 = "";
                break;
        }
        if (x8.K0(str2)) {
            return;
        }
        ((p3) ((f0) n0.c(f0.class))).aa(str2, linkedList, 0);
    }

    private float getDensity(Context context) {
        Resources resources;
        DisplayMetrics displayMetrics;
        if (useMMMetric() && (resources = a3.f181960a.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            float f16 = displayMetrics.density;
            if (f16 != 0.0f) {
                return f16;
            }
        }
        if (context != null) {
            return context.getResources().getDisplayMetrics().density;
        }
        return 0.0f;
    }

    private r4 getMMKV() {
        return r4.H("kinda_platform_util_mmkv_path");
    }

    private y2[] getRedDotKey(String str) {
        if (str.equalsIgnoreCase("receipt")) {
            return new y2[]{y2.NEW_BANDAGE_DATASOURCE_F2F_COLLECT_STRING_SYNC, y2.NEW_BANDAGE_WATCHER_WALLET_COMMON_STRING_SYNC};
        }
        if (str.equalsIgnoreCase("reward")) {
            return new y2[]{y2.NEW_BANDAGE_DATASOURCE_QR_REWARD_STRING_SYNC, y2.NEW_BANDAGE_WATCHER_WALLET_COMMON_STRING_SYNC};
        }
        if (str.equalsIgnoreCase("groupaa")) {
            return new y2[]{y2.NEW_BANDAGE_DATASOURCE_GROUP_PAY_STRING_SYNC, y2.NEW_BANDAGE_WATCHER_WALLET_COMMON_STRING_SYNC};
        }
        if (str.equalsIgnoreCase("faceHongBao")) {
            return new y2[]{y2.NEW_BANDAGE_DATASOURCE_F2F_HB_STRING_SYNC, y2.NEW_BANDAGE_WATCHER_WALLET_COMMON_STRING_SYNC};
        }
        if (str.equalsIgnoreCase("transferBank") || str.equalsIgnoreCase("transferMobile") || str.equalsIgnoreCase("transferMix")) {
            return new y2[]{y2.NEW_BANDAGE_DATASOURCE_BANK_REMIT_STRING_SYNC, y2.NEW_BANDAGE_WATCHER_WALLET_COMMON_STRING_SYNC};
        }
        return null;
    }

    private int getRedDotTipsId(String str) {
        if (str.equalsIgnoreCase("receipt")) {
            return 17;
        }
        if (str.equalsIgnoreCase("reward")) {
            return 19;
        }
        if (str.equalsIgnoreCase("groupaa")) {
            return 16;
        }
        if (str.equalsIgnoreCase("faceHongBao")) {
            return 18;
        }
        return (str.equalsIgnoreCase("transferBank") || str.equalsIgnoreCase("transferMobile") || str.equalsIgnoreCase("transferMix")) ? 20 : 0;
    }

    private boolean isDcepInstalled() {
        return k1.f(a3.f181960a, DCEP_PACKAGE);
    }

    private boolean isSupportNFC() {
        return ((mq4.p) n0.c(mq4.p.class)).isDeviceSupportNFC();
    }

    private static boolean useMMMetric() {
        int[] iArr = sKindaUseMMMetric;
        if (iArr[0] == -1) {
            synchronized (iArr) {
                if (iArr[0] == -1) {
                    iArr[0] = d.g().c(new RepairerConfigKindaUseMMMetric());
                }
            }
        }
        return iArr[0] == 1;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public void accessibilityAnnounce(KView kView, String str) {
        if (kView != null && (kView instanceof MMKView)) {
            View view = ((MMKView) kView).getView();
            if (view == null) {
                m2.e("KindaPlatformUtil", "announce view is null", null);
            } else {
                view.announceForAccessibility(str);
            }
        }
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public void accessibilityFocus(KView kView) {
        if (kView != null && (kView instanceof MMKView)) {
            View view = ((MMKView) kView).getView();
            if (view == null) {
                m2.e("KindaPlatformUtil", "focusFirst view is null", null);
            } else {
                view.post(new Runnable() { // from class: com.tencent.kinda.framework.app.KindaPlatformUtil.2
                    final /* synthetic */ View val$mmkView;

                    public AnonymousClass2(View view2) {
                        view = view2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        view.sendAccessibilityEvent(128);
                    }
                });
            }
        }
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public int androidAPILevel() {
        return Build.VERSION.SDK_INT;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public AndroidDpiLevel androidDpiLevel() {
        return AndroidDpiLevel.UNKNOWN;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public byte[] base64Decode(String str) {
        return Base64.decode(str, 0);
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public String base64DecodeString(String str) {
        return x8.K0(str) ? "" : new String(Base64.decode(str, 0));
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public String base64Encode(byte[] bArr) {
        return Base64.encodeToString(bArr, 2);
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public void beginIgnoringInteractionEvents() {
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public String currentLanguageCode() {
        return k2.f(a3.f181960a);
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public Platform currentPlatform() {
        return Platform.ANDROID;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public boolean delSecurityStore(String str) {
        return false;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public float dynamicFontSize(float f16) {
        return KindaContext.get() != null ? MMKViewUtil.getScaleSize(KindaContext.get()) * f16 : f16;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public float dynamicSize(float f16) {
        return f16;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public float dynamicSizeByFontLevel(float f16, int i16) {
        return f16 * getScaleByFontLevel(i16);
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public void endIgnoringInteractionEvents() {
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public byte[] faceDataDecrypt(byte[] bArr, byte[] bArr2) {
        return new byte[0];
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public byte[] faceDataEncrypt(byte[] bArr, byte[] bArr2) {
        return new byte[0];
    }

    public void finalize() {
        this.checkLanguageChangeIListener.dead();
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public String genUUID() {
        return w0.k();
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public int getAccessibilityIsTouchExplorationEnabled() {
        return r1.v();
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public ArrayList<String> getAccessibilityServiceList() {
        return r1.w();
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public String getAndroidRepairConfig(String str) {
        if (!str.equals("use_biometric_prompt")) {
            return "";
        }
        return "" + c1.f378898a.i(v55.y.RepairerConfig_Pay_UseBiometricPrompt_Int, 0);
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public float getBottomSafeAreaHeight() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public LocationInfoStruct getCachedLocationInfo() {
        m2.j("KindaPlatformUtil", "get cached location info", null);
        LocationInfoStruct locationInfoStruct = new LocationInfoStruct();
        if (!isDcepInstalled() && !isSupportNFC()) {
            if (!((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_android_dcep_address_logic_revert, false)) {
                m2.j("KindaPlatformUtil", "dcep app is not install and nfc is not support, ignore get address data", null);
                return locationInfoStruct;
            }
        }
        et6 et6Var = new et6();
        j1.i();
        String str = (String) j1.u().d().m(y2.USERINFO_WCPAY_LOCATION_CACHE_CONFIG_STRING_SYNC, "");
        if (x8.K0(str)) {
            m2.j("KindaPlatformUtil", "no location cache data", null);
        } else {
            try {
                et6Var.parseFrom(str.getBytes("ISO-8859-1"));
            } catch (Exception e16) {
                m2.s("KindaPlatformUtil", "parse cacheString exp, " + e16.getLocalizedMessage(), null);
            }
            locationInfoStruct.mProvince = et6Var.f398510f;
            locationInfoStruct.mCity = et6Var.f398511g;
            locationInfoStruct.mDistrict = et6Var.f398512h;
            locationInfoStruct.mCountryCode = et6Var.f398513i;
        }
        ((mq4.p) n0.c(mq4.p.class)).updateLocationCacheIfNeed(et6Var.f398508d, et6Var.f398509e);
        return locationInfoStruct;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public int getClientVersion() {
        return lf.f366626g;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public String getDeviceInfoForYuanBaoAd() {
        try {
            ((t) ((c0) n0.c(c0.class))).getClass();
            SnsMethodCalculate.markStartTimeMs("getCommonDeviceId", "com.tencent.mm.plugin.sns.ad.SnsAdService");
            String strB = b.b();
            SnsMethodCalculate.markEndTimeMs("getCommonDeviceId", "com.tencent.mm.plugin.sns.ad.SnsAdService");
            return strB;
        } catch (Exception unused) {
            m2.e("KindaPlatformUtil", "ISnsAdService getCommonDeviceId fail", null);
            return "";
        }
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public boolean getExptBoolValue(String str) {
        String strJ = d.g().j(str, "", false, false);
        return (x8.K0(strJ) || x8.O(strJ, 0) == 0) ? false : true;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public String getExptStringValue(String str) {
        String strJ = d.g().j(str, "", false, false);
        return x8.K0(strJ) ? "" : strJ;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public int getFontLevel() {
        float scaleSize = MMKViewUtil.getScaleSize(KindaContext.get());
        int i16 = 0;
        while (true) {
            float[] fArr = MMKViewUtil.fontLevel;
            if (i16 >= fArr.length) {
                return 1;
            }
            if (oj.M(scaleSize, fArr[i16])) {
                return i16;
            }
            i16++;
        }
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public float getIphoneSafeAreaBottomHeight() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public boolean getIsAccessibilityServiceRunning() {
        return dw4.b.f216875a.g(true);
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public int getLQTVersion() {
        int iIntValue = ((Integer) j1.u().d().m(y2.USERINFO_LQT_VERSION_INT_SYNC, 0)).intValue();
        m2.j("KindaPlatformUtil", "return lqt version:%s", Integer.valueOf(iIntValue));
        return iIntValue;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public float getLoigcalResolutionHeight() {
        Resources resources;
        DisplayMetrics displayMetrics;
        if (useMMMetric() && (resources = a3.f181960a.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            float f16 = displayMetrics.density;
            if (f16 != 0.0f) {
                return displayMetrics.heightPixels / f16;
            }
        }
        if (KindaContext.get() == null) {
            return 0.0f;
        }
        return r0.heightPixels / KindaContext.get().getResources().getDisplayMetrics().density;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public float getLoigcalResolutionWidth() {
        Resources resources;
        DisplayMetrics displayMetrics;
        if (useMMMetric() && (resources = a3.f181960a.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            float f16 = displayMetrics.density;
            if (f16 != 0.0f) {
                return displayMetrics.widthPixels / f16;
            }
        }
        if (KindaContext.get() == null) {
            return 0.0f;
        }
        return r0.widthPixels / KindaContext.get().getResources().getDisplayMetrics().density;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public String getMemoryKVString(String str) {
        return "";
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public float getNavigationBarHeight() {
        if (KindaContext.get() == null) {
            return 0.0f;
        }
        Context context = KindaContext.get();
        if (context instanceof MMActivity) {
            return a.a((MMActivity) context) / getDensity(context);
        }
        m2.e("KindaPlatformUtil", "KindaContext.get() is not MMActivity, is %s.", context.getClass().getName());
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public float getPadSplitHeight() {
        return getLoigcalResolutionHeight();
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public float getPadSplitWidth() {
        return getLoigcalResolutionWidth();
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public String getPlatformString(String str) {
        return "";
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public float getPx(float f16) {
        Resources resources;
        DisplayMetrics displayMetrics;
        if (useMMMetric() && (resources = a3.f181960a.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            float f17 = displayMetrics.density;
            if (f17 != 0.0f) {
                return f16 / f17;
            }
        }
        return KindaContext.get() != null ? f16 / KindaContext.get().getResources().getDisplayMetrics().density : f16;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public int getRedDotStatus(String str) {
        if (x8.K0(str)) {
            return 0;
        }
        int redDotTipsId = getRedDotTipsId(str);
        if (redDotTipsId != 0) {
            ((m) ((j60.p) n0.c(j60.p.class))).getClass();
            Pair pairC = jc3.i.ga().c(new nc3.c(redDotTipsId));
            if (pairC.first == q.MMNEWTIPS_SHOWTYPE_REDPOINT && pairC.second != null) {
                m2.j("KindaPlatformUtil", "show reddot from new tips platform, key is %s", str);
                return 2;
            }
        }
        y2[] redDotKey = getRedDotKey(str);
        if (redDotKey != null) {
            ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
            if (ke0.a.g().d(redDotKey[0], redDotKey[1])) {
                m2.j("KindaPlatformUtil", "show reddot from newxml, key is %s", str);
                return 1;
            }
        }
        return 0;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public String getRedDotWording(String str) {
        if (x8.K0(str) || !str.equals("receipt")) {
            return null;
        }
        j1.i();
        return (String) j1.u().d().m(y2.USERINFO_WALLET_FACING_REDDOT_WORDING_STRING_SYNC, "");
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public float getScaleByFontLevel(int i16) {
        if (i16 < 0) {
            i16 = 0;
        } else {
            try {
                float[] fArr = MMKViewUtil.fontLevel;
                if (i16 >= fArr.length) {
                    i16 = fArr.length - 1;
                }
            } catch (Exception e16) {
                m2.e("KindaPlatformUtil", "getScaleByFontLevel error:%s", e16.getMessage());
                return 1.0f;
            }
        }
        return MMKViewUtil.fontLevel[i16];
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public float getScreenBrightness() {
        Activity topOrUIPageFragmentActivity = KindaContext.getTopOrUIPageFragmentActivity();
        if (topOrUIPageFragmentActivity == null) {
            m2.e("KindaPlatformUtil", "While getScreenBrightness, We can't get the activity on the top of stack, use system brightness", null);
            return getSystemBrightnessPercent();
        }
        WindowManager.LayoutParams attributes = topOrUIPageFragmentActivity.getWindow().getAttributes();
        if (attributes == null) {
            return 0.0f;
        }
        float f16 = attributes.screenBrightness;
        if (f16 == -1.0f) {
            return getSystemBrightnessPercent();
        }
        m2.j("KindaPlatformUtil", "get current activity brightness :%s", Float.valueOf(f16));
        return f16;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public float getScreenDensity() {
        return KindaContext.get() != null ? is4.a.g(KindaContext.get()) : js4.e.f();
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public float getStatusBarHeight() {
        Context context = KindaContext.get();
        if (context != null) {
            return oj.p(context) / getDensity(context);
        }
        return 0.0f;
    }

    public float getSystemBrightnessPercent() throws Settings.SettingNotFoundException {
        Context context = a3.f181960a;
        float f16 = 0.0f;
        if (context == null) {
            m2.j("KindaPlatformUtil", "MMApplicationContext is null, return 0", null);
            return 0.0f;
        }
        try {
            int i16 = Settings.System.getInt(context.getContentResolver(), "screen_brightness");
            m2.j("KindaPlatformUtil", "get system screen brightness :%s", Integer.valueOf(i16));
            if (i16 < 0) {
                i16 = 0;
            }
            if (i16 > 255) {
                i16 = 255;
            }
            f16 = i16 / 255.0f;
        } catch (Settings.SettingNotFoundException e16) {
            m2.e("KindaPlatformUtil", "ex %s", e16.getMessage());
        }
        m2.j("KindaPlatformUtil", "get screen brightness :%s", Float.valueOf(f16));
        return f16;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public void getUserLocationImpl(VoidF32F32BoolCallback voidF32F32BoolCallback) {
        ((e) ((g) n0.c(g.class))).getClass();
        p.d().i(new c() { // from class: com.tencent.kinda.framework.app.KindaPlatformUtil.3
            final /* synthetic */ VoidF32F32BoolCallback val$callback;

            public AnonymousClass3(VoidF32F32BoolCallback voidF32F32BoolCallback2) {
                voidF32F32BoolCallback = voidF32F32BoolCallback2;
            }

            @Override // ru0.c
            public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
                m2.j("KindaPlatformUtil", "onGetLocation %b", Boolean.valueOf(z16));
                ((e) ((g) n0.c(g.class))).getClass();
                p.d().k(this);
                if (z16) {
                    voidF32F32BoolCallback.call(f16, f17, z16);
                    return false;
                }
                voidF32F32BoolCallback.call(0.0f, 0.0f, !z16);
                return false;
            }
        }, true);
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public float getViewScale() {
        return js4.e.f284028g;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public boolean getYuanBaoInstalledState() {
        return zc1.b.b(a3.f181960a, "com.tencent.hunyuan.app.chat");
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public boolean getYuanBaoIsForOldUser() {
        return getMMKV().getBoolean("yuanbao_is_for_older_user_state", false);
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public void handleAdFeedbackCloseWithAid(String str) {
        ((w) ((ej.i) n0.c(ej.i.class))).da(str);
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public void handleAdOpenWithAid(String str) {
        ((w) ((ej.i) n0.c(ej.i.class))).fa(str, null, new l() { // from class: com.tencent.kinda.framework.app.KindaPlatformUtil.5
            public AnonymousClass5() {
            }

            @Override // ej.l
            public void onJumpAppCancel() {
            }

            @Override // ej.l
            public void onJumpAppCheckExpose() {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                StringBuilder sb6 = new StringBuilder("1,5,,,");
                sb6.append(KindaPlatformUtil.this.getYuanBaoIsForOldUser() ? "2" : "1");
                sb6.append(",1");
                g0Var.kvStat(35858, sb6.toString());
            }

            @Override // ej.l
            public void onJumpAppFail() {
            }

            @Override // ej.l
            public void onJumpAppSuccess() {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                StringBuilder sb6 = new StringBuilder("1,6,,,");
                sb6.append(KindaPlatformUtil.this.getYuanBaoIsForOldUser() ? "2" : "1");
                sb6.append(",1");
                g0Var.kvStat(35858, sb6.toString());
            }

            @Override // ej.l
            public void onJumpDownloadPage() {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                StringBuilder sb6 = new StringBuilder("1,7,,,");
                sb6.append(KindaPlatformUtil.this.getYuanBaoIsForOldUser() ? "2" : "1");
                sb6.append(",1");
                g0Var.kvStat(35858, sb6.toString());
            }
        });
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public IOSDevice iOSDevice() {
        return IOSDevice.UNKNOWN;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public String iOSVersion() {
        return null;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public String insertZeroWidthJoiner(String str) {
        if (x8.K0(str) || str.length() < 2) {
            return str;
        }
        StringBuilder sb6 = new StringBuilder();
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            sb6.appendCodePoint(iCodePointAt);
            iCharCount += Character.charCount(iCodePointAt);
            if (iCharCount < length) {
                sb6.append('\u2060');
            }
        }
        return sb6.toString();
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public boolean isAccessibilityServiceSafe() {
        return ((p3) ((f0) n0.c(f0.class))).da() == 1;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public boolean isCareModeOn() {
        return js4.d.b();
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public boolean isDarkModeOn() {
        return oj.C();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x001b  */
    @Override // com.tencent.kinda.gen.IPlatformUtil
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean isFlutterOnTop() {
        /*
            r4 = this;
            android.content.Context r0 = com.tencent.kinda.framework.widget.tools.KindaContext.get()
            boolean r1 = r0 instanceof com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity
            if (r1 == 0) goto L1b
            com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity r0 = (com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity) r0
            com.tencent.mm.flutter.ui.FlutterPageInfo r0 = r0.f129115m
            kotlin.jvm.internal.o.d(r0)
            java.lang.String r1 = "pay"
            java.lang.String r0 = r0.f64118f
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1b
            r0 = 1
            goto L1c
        L1b:
            r0 = 0
        L1c:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "KindaPlatformUtil"
            java.lang.String r3 = "isFlutterOnTop %s"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.kinda.framework.app.KindaPlatformUtil.isFlutterOnTop():boolean");
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public boolean isForAndroidTest() {
        String str = z.f182616a;
        return vs4.c.a() || lf.f366630k;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public boolean isLocationAuthorized() {
        return ((e1) ((yt4.n0) n0.c(yt4.n0.class))).Pa(a3.f181960a, "android.permission.ACCESS_FINE_LOCATION", yt4.g0.C.f439617e) == i0.GRANTED;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public boolean isNetworkConnected() {
        return w4.s(a3.f181960a);
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public boolean isPad() {
        return false;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public boolean isScreenCaptured() {
        return false;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public void launchFlutter(boolean z16) {
        m2.j("KindaPlatformUtil", "launchFlutter, supportSwipe:%s", Boolean.valueOf(z16));
        Context context = KindaContext.get();
        o.g(context, "context");
        kotlinx.coroutines.l.d(y0.b(), null, null, new od0.a("pay", context, null), 3, null);
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public byte[] loadSecurityStore(String str) {
        return new byte[0];
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public void makesureLonglink() {
        Pattern pattern = r1.f200865a;
        j1.i();
        j1.n().f345592b.g(new z9(new h1(), null));
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public String md5(String str) {
        char[] cArr = z2.f182641a;
        return z2.b(str.getBytes());
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public String md5Data(byte[] bArr) {
        return "";
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public void openTinyApp(ITransmitKvData iTransmitKvData) {
        String string = iTransmitKvData.getString("KindaTinyAppUserName");
        String string2 = iTransmitKvData.getString("KindaTinyAppPath");
        String string3 = iTransmitKvData.getString("KindaTinyAppVersion");
        int iO = x8.O(iTransmitKvData.getString("KindaTinyAppScene"), 0);
        int iO2 = x8.O(iTransmitKvData.getString("KindaTinyAppType"), 0);
        if (x8.K0(string)) {
            m2.e("KindaPlatformUtil", "failed openTinyApp for empty appusername", null);
            return;
        }
        b5 b5Var = (b5) n0.c(b5.class);
        j11.w0 w0Var = new j11.w0();
        w0Var.f275950a = string;
        w0Var.f275960f = string2;
        int iO3 = x8.O(string3, 0);
        if (iO3 > 0) {
            w0Var.f275956d = iO3;
        }
        if (iO == 0) {
            w0Var.f275967k = 1034;
        } else {
            w0Var.f275967k = iO;
        }
        if (iO2 == 0) {
            w0Var.f275954c = 0;
        } else {
            w0Var.f275954c = 2;
        }
        ((oc) b5Var).Ia(a3.f181960a, w0Var);
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public void playVibration() {
        try {
            Context context = KindaContext.get();
            if (context == null) {
                m2.e("KindaPlatformUtil", "KindaContext get null while playVibration!", null);
                return;
            }
            Vibrator vibrator = (Vibrator) context.getSystemService("vibrator");
            if (vibrator == null) {
                m2.e("KindaPlatformUtil", "playVibration call getSystemService get null!", null);
            } else {
                vibrator.vibrate(15L);
            }
        } catch (Exception e16) {
            m2.e("KindaPlatformUtil", "playVibration exception %s", e16.getMessage());
        }
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public void preloadLiteApp(String str, String str2) {
        Context context = KindaContext.get();
        ((i) ((g0) n0.c(g0.class))).Ia(str, new h() { // from class: com.tencent.kinda.framework.app.KindaPlatformUtil.4
            final /* synthetic */ String val$appid;
            final /* synthetic */ Context val$loadContext;
            final /* synthetic */ String val$path;

            public AnonymousClass4(Context context2, String str3, String str22) {
                context = context2;
                str = str3;
                str = str22;
            }

            @Override // com.tencent.mm.plugin.lite.api.h
            public void fail(String str3, int i16) {
                ((i) ((g0) n0.c(g0.class))).ld(context, str, str, "preloadLiteApp");
            }

            @Override // com.tencent.mm.plugin.lite.api.h
            public void success(WxaLiteAppInfo wxaLiteAppInfo, int i16) {
                ((i) ((g0) n0.c(g0.class))).ld(context, str, str, "preloadLiteApp");
            }
        });
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public void publishPayLiteAppGlobalEvent(ITransmitKvData iTransmitKvData) throws JSONException {
        m2.j("KindaPlatformUtil", "publishPayLiteAppGlobalEvent", null);
        JSONObject jSONObject = new JSONObject();
        try {
            Iterator<String> it = iTransmitKvData.allKeys().iterator();
            while (it.hasNext()) {
                String next = it.next();
                String string = iTransmitKvData.getString(next);
                if (!x8.K0(string)) {
                    jSONObject.put(next, string);
                }
            }
        } catch (JSONException e16) {
            m2.n("KindaPlatformUtil", e16, "notify data exception", new Object[0]);
        }
        ((i) ((g0) n0.c(g0.class))).getClass();
        com.tencent.mm.plugin.lite.w.l("pay.notifyAll", jSONObject);
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public void releasePreloadLiteApp(String str, String str2) {
        ((i) ((g0) n0.c(g0.class))).Fd(str, str2);
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public void reportAdWithAidAndType(String str) {
        ((w) ((ej.i) n0.c(ej.i.class))).sa(str, dj.e0.f211823e, null);
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public void reportDidTakeScreenshot(ITransmitKvData iTransmitKvData) {
        String string = iTransmitKvData.getString("pageUrl");
        if (x8.K0(string)) {
            return;
        }
        if (!string.equals("paidOrderDetail")) {
            doReportScreenshotPageInfo(string, iTransmitKvData);
            return;
        }
        String string2 = iTransmitKvData.getString("transId");
        if (string2 == null) {
            string2 = "";
        }
        yo3.l.INSTANCE.K9(string2);
        doReportScreenshotPageInfo(string, iTransmitKvData);
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public String resolveLanguageStringForGlobal(String str) {
        return jd.r(str);
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public String resolveURLStringForGlobal(String str) {
        Set set = jd.f314292a;
        int i16 = q9.f182457a;
        if (i16 == 0 || i16 == 1) {
            return str;
        }
        int iIndexOf = str.indexOf("://");
        String strSubstring = "";
        String strSubstring2 = "";
        if (iIndexOf >= 0) {
            strSubstring = str.substring(0, iIndexOf + 3);
            if (!strSubstring.startsWith("http")) {
                return str;
            }
        }
        if (iIndexOf >= 0) {
            str = str.substring(iIndexOf + 3);
        }
        int iIndexOf2 = str.indexOf("/");
        String strSubstring3 = iIndexOf2 >= 0 ? str.substring(iIndexOf2) : "";
        if (iIndexOf2 >= 0) {
            str = str.substring(0, iIndexOf2);
        }
        int iIndexOf3 = str.indexOf(":");
        if (iIndexOf3 >= 0) {
            String strSubstring4 = str.substring(0, iIndexOf3);
            strSubstring2 = str.substring(iIndexOf3);
            str = strSubstring4;
        }
        if (gd.f314239a == null) {
            Context context = a3.f181960a;
            synchronized (gd.class) {
                if (gd.f314239a == null) {
                    ed.c(context, R.raw.domain_mainland, new fd());
                }
            }
        }
        return strSubstring + ed.f314204b.a((String) gd.f314239a.get(str), new PInt()) + strSubstring2 + strSubstring3;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public void saveAdInfoWithPosId(int i16, String str) {
        boolean z16;
        try {
            ej.m mVarYa = ((w) ((ej.i) n0.c(ej.i.class))).ya(dj.b0.f211802i, new v4().fromJson(str).toByteArray());
            if (mVarYa != null) {
                z16 = mVarYa.f221733i;
            } else {
                m2.e("KindaPlatformUtil", "saveAdInfoWithPosId return MagicAdInfo is nil", null);
                z16 = false;
            }
            getMMKV().putBoolean("yuanbao_is_for_older_user_state", z16);
        } catch (Exception unused) {
            m2.e("KindaPlatformUtil", "AdsInfo toByteArray fail", null);
        }
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public boolean saveSecurityStore(String str, byte[] bArr) {
        return false;
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public void setIdleTimerDisable(boolean z16) {
        Activity topOrUIPageFragmentActivity = KindaContext.getTopOrUIPageFragmentActivity();
        if (topOrUIPageFragmentActivity == null) {
            m2.e("KindaPlatformUtil", "While setIdleTimerDisable, We can't get the activity on the top of stack", null);
        } else if (z16) {
            topOrUIPageFragmentActivity.getWindow().addFlags(128);
        } else {
            topOrUIPageFragmentActivity.getWindow().clearFlags(128);
        }
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public void setLanguageChangeCallbackImpl(VoidStringCallback voidStringCallback) {
        this.languageChangeCallback = voidStringCallback;
        this.checkLanguageChangeIListener.alive();
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public void setPaySafeAccessibilityServiceListCache(ArrayList<Integer> arrayList, ArrayList<String> arrayList2) {
        if (arrayList == null || arrayList.size() <= 0) {
            m2.e("KindaPlatformUtil", "[setPaySafeAccessibilityServiceListCache] serviceAction == null || serviceAction.size() <= 0 ,return", null);
            return;
        }
        if (arrayList2 == null || arrayList2.size() <= 0) {
            m2.e("KindaPlatformUtil", "[setPaySafeAccessibilityServiceListCache] serviceListName == null || serviceListName.size() <= 0 ,return", null);
            return;
        }
        dk6 dk6Var = new dk6();
        wq4.c1 c1Var = new wq4.c1();
        dk6Var.f397410g = c1Var;
        c1Var.f396057d = arrayList.get(0).intValue();
        dk6Var.f397410g.f396058e = arrayList.get(1).intValue();
        dk6Var.f397410g.f396059f = arrayList.get(2).intValue();
        dk6Var.f397410g.f396060g = arrayList.get(3).intValue();
        dk6Var.f397410g.f396061h = arrayList.get(4).intValue();
        dk6Var.f397410g.f396062i = arrayList.get(5).intValue();
        LinkedList linkedList = new LinkedList();
        for (int i16 = 0; i16 < arrayList2.size(); i16++) {
            String str = arrayList2.get(i16);
            if (!x8.K0(str)) {
                b1 b1Var = new b1();
                b1Var.f395225d = str;
                linkedList.add(b1Var);
            }
        }
        dk6Var.f397409f = linkedList;
        try {
            j1.u().d().x(y2.USERINFO_PAY_SAFE_ACCESSIBILITY_SERVICE_SERVER_CONFIG_NEW_STRING_SYNC, new String(dk6Var.toByteArray(), StandardCharsets.ISO_8859_1));
            m2.j("KindaPlatformUtil", "[setPaySafeAccessibilityServiceListCache] setConfig success", null);
        } catch (IOException e16) {
            m2.e("KindaPlatformUtil", "[setPaySafeAccessibilityServiceListCache] setConfig failed :%s", e16.getMessage());
        }
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public void setRedDotStatus(String str, boolean z16) {
        if (x8.K0(str)) {
            return;
        }
        int redDotTipsId = getRedDotTipsId(str);
        if (redDotTipsId != 0 && !z16) {
            ((m) ((j60.p) n0.c(j60.p.class))).getClass();
            jc3.i.ga().a(redDotTipsId);
        }
        y2[] redDotKey = getRedDotKey(str);
        if (redDotKey == null || z16) {
            return;
        }
        ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
        ke0.a.g().j(redDotKey[0], redDotKey[1]);
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public void setReportLocationState(boolean z16, boolean z17) {
        m2.j("KindaPlatformUtil", "setLocationState, set wifiSsidState as: [%b], set cellInfoState as [%b].", Boolean.valueOf(z16), Boolean.valueOf(z17));
        u1 u1VarP = ((pb0.a3) n0.c(pb0.a3.class)).Ma().p();
        u1VarP.getClass();
        m2.j("MicroMsg.WalletSwitchConfig", "setReportLocation, set wifiSsidState as: [%b], set cellInfoState as [%b].", Boolean.valueOf(z16), Boolean.valueOf(z17));
        if (z16) {
            u1VarP.f345152a |= 262144;
        } else {
            u1VarP.f345152a &= -262145;
        }
        if (z17) {
            u1VarP.f345152a |= 8388608;
        } else {
            u1VarP.f345152a &= -8388609;
        }
        m2.j("MicroMsg.WalletSwitchConfig", "setReportLocation, After set, switchBit is [%d]", Integer.valueOf(u1VarP.f345152a));
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public void setScreenBrightness(float f16) {
        m2.j("KindaPlatformUtil", "set brightness to : %s", Float.valueOf(f16));
        Activity topOrUIPageFragmentActivity = KindaContext.getTopOrUIPageFragmentActivity();
        if (topOrUIPageFragmentActivity == null) {
            m2.e("KindaPlatformUtil", "While setScreenBrightness, We can't get the activity on the top of stack", null);
            return;
        }
        if (f16 != -1.0f && !(topOrUIPageFragmentActivity instanceof UIPageFragmentActivity)) {
            m2.e("KindaPlatformUtil", "While set brightness to %s, We can't get the UIPageFragmentActivity on the top of stack, which we get is %s", Float.valueOf(f16), topOrUIPageFragmentActivity);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1105L, 107L, 1L, false);
            return;
        }
        m2.j("KindaPlatformUtil", "start set brightness to %s, activity is %s", Float.valueOf(f16), topOrUIPageFragmentActivity);
        WindowManager.LayoutParams attributes = topOrUIPageFragmentActivity.getWindow().getAttributes();
        if (attributes != null) {
            attributes.screenBrightness = f16;
            topOrUIPageFragmentActivity.getWindow().setAttributes(attributes);
        }
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public void setStatusBarHidden(boolean z16, boolean z17) {
        Activity topOrUIPageFragmentActivity = KindaContext.getTopOrUIPageFragmentActivity();
        if (topOrUIPageFragmentActivity instanceof UIPageFragmentActivity) {
            if (z16) {
                topOrUIPageFragmentActivity.getWindow().addFlags(1024);
                return;
            } else {
                topOrUIPageFragmentActivity.getWindow().clearFlags(1024);
                return;
            }
        }
        m2.e("KindaPlatformUtil", "While setStatusBarHidden, We can't get the UIPageFragmentActivity on the top of stack, which we get is [" + topOrUIPageFragmentActivity + "]", null);
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public String sha256(byte[] bArr, boolean z16) {
        return "";
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public boolean shouldReportCellInfo() {
        return rf4.g0.f();
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public boolean shouldReportLocation() {
        return rf4.g0.g();
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public boolean shouldReportWifiSsid() {
        return rf4.g0.h();
    }

    @Override // com.tencent.kinda.gen.IPlatformUtil
    public boolean supportSecurityStore() {
        return false;
    }
}
