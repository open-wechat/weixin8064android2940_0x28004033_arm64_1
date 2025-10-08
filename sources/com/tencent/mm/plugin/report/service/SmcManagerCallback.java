package com.tencent.mm.plugin.report.service;

import android.content.Context;
import android.os.Build;
import com.tencent.mars.Mars2;
import com.tencent.mars.smc.SmcManager;
import com.tencent.mars.smc.SmcProtoBufUtil;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import java.util.Map;
import r53.i3;
import rg0.j1;
import wq4.eo3;

/* loaded from: classes11.dex */
public class SmcManagerCallback implements SmcManager.CallBack {
    private static final String TAG = "MicroMsg.SmcManagerCallback";
    private Context context;
    private IKVReportNotify kvReportNotify = null;

    public SmcManagerCallback(Context context) {
        this.context = context;
    }

    private String getAppFilePath() {
        Context context = this.context;
        if (context == null) {
            return null;
        }
        try {
            r6 r6VarJ = r6.j(context.getFilesDir());
            if (!r6VarJ.m()) {
                r6VarJ.k();
            }
            return r6VarJ.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.tencent.mars.smc.SmcManager.CallBack
    public String getKVCommPath() {
        String str = getAppFilePath() + "/kvcomm/";
        m2.j(TAG, "[TEST-PATH (Smc)]path:" + getAppFilePath(), null);
        return str;
    }

    @Override // com.tencent.mars.smc.SmcManager.CallBack
    public SmcManager.BaseInfo getKVCommReqBaseInfo() {
        SmcManager.BaseInfo baseInfo = new SmcManager.BaseInfo();
        baseInfo.deviceModel = vn.w0.m() + Build.CPU_ABI;
        baseInfo.deviceBrand = Build.BRAND;
        baseInfo.osName = "android-" + Build.MANUFACTURER;
        baseInfo.osVersion = "" + Build.VERSION.SDK_INT;
        baseInfo.languageVer = k2.d();
        return baseInfo;
    }

    @Override // com.tencent.mars.smc.SmcManager.CallBack
    public int getSingleReportBufSizeB() {
        return 20480;
    }

    @Override // com.tencent.mars.smc.SmcManager.CallBack
    public void onReportDataReady(byte[] bArr, byte[] bArr2, int i16, String str) {
        try {
            IKVReportNotify iKVReportNotify = this.kvReportNotify;
            if (iKVReportNotify == null || bArr2 == null || bArr2.length <= 0) {
                return;
            }
            iKVReportNotify.onReportKVDataReady(bArr, bArr2, i16);
        } catch (Exception e16) {
            m2.e("KVReportJni", e16.getMessage(), null);
        }
    }

    @Override // com.tencent.mars.smc.SmcManager.CallBack
    public boolean onRequestGetStrategy(byte[] bArr, int i16) {
        boolean z16;
        try {
            if (com.tencent.mm.sdk.platformtools.a0.f181955j && a3.f181960a.getSharedPreferences(a3.e(), 0).getBoolean("gprs_alert", true)) {
                m2.j(TAG, "onRequestGetStrategy gprs alert return false", null);
                return false;
            }
            synchronized (this) {
                synchronized (sl3.l.f357256i) {
                    z16 = sl3.l.f357255h;
                }
                if (z16) {
                    m2.j("KVReportJni", "already running", null);
                    return false;
                }
                j1.n().f345592b.g(new sl3.l(bArr));
                return true;
            }
        } catch (Exception e16) {
            m2.e("KVReportJni", "onRequestGetStrategy error: " + e16.getMessage(), null);
            return false;
        }
    }

    @Override // com.tencent.mars.smc.SmcManager.CallBack
    public boolean onSelfMonitorOpLogReady(byte[] bArr) {
        if (!j1.b().n()) {
            m2.e(TAG, "onReportKVDaSelfMonitorOpLogReady account not ready", null);
            return false;
        }
        try {
            uq4.k kVar = new uq4.k();
            kVar.parseFrom(bArr);
            eo3 mMSelfMonitor = SmcProtoBufUtil.toMMSelfMonitor(kVar);
            if (mMSelfMonitor.f398344d <= 0) {
                m2.e("KVReportJni", "error selfmonitor count", null);
                return true;
            }
            ((lv0.b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new s53.h0(202, mMSelfMonitor));
            return true;
        } catch (Exception e16) {
            m2.e("KVReportJni", e16.getMessage(), null);
            return false;
        }
    }

    @Override // com.tencent.mars.smc.SmcManager.CallBack
    public void parseKVPluginMsg(String str) {
        if (x8.K0(str)) {
            m2.s(TAG, "msg content is null", null);
            return;
        }
        m2.j(TAG, "receive msg: " + str, null);
        Map mapC = da.c(str, "sysmsg", null);
        if (mapC == null || mapC.size() == 0) {
            m2.e(TAG, "plugin msg parse fail:" + str, null);
            return;
        }
        String str2 = (String) mapC.get(".sysmsg.$type");
        if (x8.K0(str2) || !str2.equalsIgnoreCase("getkvidkeystg")) {
            m2.e(TAG, "plugin msg parse fail:" + str, null);
            return;
        }
        long jU = x8.U((String) mapC.get(".sysmsg.getkvidkeystg.generalversion"), -1L);
        long jU2 = x8.U((String) mapC.get(".sysmsg.getkvidkeystg.specialversion"), -1L);
        long jU3 = x8.U((String) mapC.get(".sysmsg.getkvidkeystg.whiteorblackuinversion"), -1L);
        long jU4 = x8.U((String) mapC.get(".sysmsg.getkvidkeystg.timeinterval"), -1L);
        long jU5 = x8.U((String) mapC.get(".sysmsg.getkvidkeystg.kvgeneralversion"), -1L);
        long jU6 = x8.U((String) mapC.get(".sysmsg.getkvidkeystg.kvspecialversion"), -1L);
        long jU7 = x8.U((String) mapC.get(".sysmsg.getkvidkeystg.kvwhiteorblackuinversion"), -1L);
        if (jU == -1 || jU2 == -1 || jU3 == -1 || jU4 == -1 || -1 == jU5 || -1 == jU6 || -1 == jU7) {
            m2.e(TAG, "plugin msg parse fail:" + str, null);
            return;
        }
        m2.j(TAG, "plugin msg version:" + jU + ", " + jU2 + ", " + jU3, null);
        ((SmcManager) Mars2.getContext().getManager(SmcManager.class)).OnPluginMsg(jU5, jU6, jU7, jU, jU2, jU4);
    }

    public void setKvReportNotify(IKVReportNotify iKVReportNotify) {
        this.kvReportNotify = iKVReportNotify;
    }
}
