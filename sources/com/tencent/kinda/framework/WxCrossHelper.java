package com.tencent.kinda.framework;

import android.content.Context;
import android.content.pm.PackageManager;
import android.nfc.NfcAdapter;
import bv4.n0;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.w6;
import iw1.c0;
import iw1.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.kc;
import org.json.JSONArray;
import org.json.JSONObject;
import oy1.e;
import qw.a;
import rd5.t0;
import rg0.j1;
import rw.r;
import wk5.i0;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\n\u001a\u00020\u0004R\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u000b\u0010\f\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/kinda/framework/WxCrossHelper;", "", "", "status", "Loh5/f0;", "setNfcSattusTo", "", "resultString", "", "checkShouldHandleHKWalletCGPUrl", "updateNfcStatus", "TAG", "Ljava/lang/String;", "<init>", "()V", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class WxCrossHelper {
    public static final WxCrossHelper INSTANCE = new WxCrossHelper();
    private static final String TAG = "MicroMsg.WxCrossHelper";

    private WxCrossHelper() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setNfcSattusTo(final int i16) {
        ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.kinda.framework.WxCrossHelper.setNfcSattusTo.1
            @Override // java.lang.Runnable
            public final void run() {
                j1.u().d().x(y2.USERINFO_WALLET_SUPPORT_NFC_TYPE_INT_SYNC, Integer.valueOf(i16));
            }
        });
    }

    public final boolean checkShouldHandleHKWalletCGPUrl(String resultString) throws Throwable {
        if (!((e) ((e0) n0.c(e0.class))).Na(c0.clicfg_android_wphk_scan_url_check, false)) {
            m2.j(TAG, "WPHK handle hk wallet abtest off", null);
            return false;
        }
        Object objM = j1.u().d().m(y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0);
        Integer num = objM instanceof Integer ? (Integer) objM : null;
        if (num == null || num.intValue() != 8) {
            m2.j(TAG, "WPHK not HK wallet region, return false", null);
            return false;
        }
        if (resultString == null) {
            m2.j(TAG, "WPHK resultString is null, return false", null);
            return false;
        }
        if (resultString.length() == 0) {
            m2.j(TAG, "WPHK resultString is empty, return false", null);
            return false;
        }
        try {
            r4 r4VarH = r4.H("mmkv.wallet");
            String string = r4VarH != null ? r4VarH.getString("MMKV_KEY_WPHK_CONFIG_DATA", "") : null;
            if (x8.K0(string)) {
                long j16 = r4VarH != null ? r4VarH.getLong("MMKV_KEY_WPHK_CONFIG_TIMESTAMP", 0L) : 0L;
                if (j16 > 0) {
                    long jA = kc.a();
                    m2.j(TAG, "WPHK lastTime is : %s, currentTime is : %s, timeinterval is %s", Long.valueOf(j16), Long.valueOf(jA), 86400000L);
                    if (jA - j16 > 86400000) {
                        String strFa = ((a) ((r) n0.c(r.class))).fa(216, 1);
                        if (x8.K0(strFa)) {
                            m2.j(TAG, "WPHK filePath is null, return false", null);
                            return false;
                        }
                        if (!w6.k(strFa)) {
                            m2.j(TAG, "WPHK file : %s, not exist, return false", strFa);
                            return false;
                        }
                        string = w6.N(strFa);
                        if (!x8.K0(string)) {
                            m2.j(TAG, "WPHK get content from res, save to mmkv", null);
                            g0.INSTANCE.y(1882, 123);
                            if (r4VarH != null) {
                                r4VarH.putString("MMKV_KEY_WPHK_CONFIG_DATA", string);
                            }
                            if (r4VarH != null) {
                                r4VarH.putLong("MMKV_KEY_WPHK_CONFIG_TIMESTAMP", 0L);
                            }
                        }
                    } else {
                        g0.INSTANCE.y(1882, 122);
                    }
                } else if (r4VarH != null) {
                    r4VarH.putLong("MMKV_KEY_WPHK_CONFIG_TIMESTAMP", kc.a());
                }
            }
            if (!x8.K0(string)) {
                JSONObject jSONObject = new JSONObject(string);
                int iOptInt = jSONObject.optInt(ProviderConstants.API_COLNAME_FEATURE_VERSION);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("url-prefix");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    m2.j(TAG, "WPHK url version is : %s, array count is : %s", Integer.valueOf(iOptInt), Integer.valueOf(jSONArrayOptJSONArray.length()));
                    int length = jSONArrayOptJSONArray.length();
                    for (int i16 = 0; i16 < length; i16++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i16);
                        if (strOptString == null) {
                            strOptString = "";
                        }
                        if ((strOptString.length() > 0) && i0.w(resultString, strOptString, false)) {
                            m2.j(TAG, "WPHK url : %s is startsWith prefix : %s", resultString, strOptString);
                            return true;
                        }
                    }
                }
            }
        } catch (Exception e16) {
            m2.n(TAG, e16, "WPHK get url config file failed", new Object[0]);
        }
        return false;
    }

    public final void updateNfcStatus() {
        ((t0) t0.f344539d).g(new Runnable() { // from class: com.tencent.kinda.framework.WxCrossHelper.updateNfcStatus.1
            @Override // java.lang.Runnable
            public final void run() {
                Context context = a3.f181960a;
                if (context == null) {
                    m2.e(WxCrossHelper.TAG, "context is null", null);
                    return;
                }
                PackageManager packageManager = context.getPackageManager();
                if (!o.b(packageManager != null ? Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.nfc")) : null, Boolean.TRUE)) {
                    m2.j(WxCrossHelper.TAG, "not support nfc", null);
                    WxCrossHelper.INSTANCE.setNfcSattusTo(0);
                } else if (NfcAdapter.getDefaultAdapter(context) == null) {
                    m2.j(WxCrossHelper.TAG, " nfc adapter get null", null);
                    WxCrossHelper.INSTANCE.setNfcSattusTo(0);
                } else {
                    m2.j(WxCrossHelper.TAG, "get nfc adapter, set to 1", null);
                    WxCrossHelper.INSTANCE.setNfcSattusTo(1);
                }
            }
        });
    }
}
