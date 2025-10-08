package com.tencent.rtmp;

import android.content.Context;
import com.tencent.liteav.LiveSettingJni;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.CommonUtil;
import com.tencent.liteav.base.util.HttpDnsUtil;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.q;
import com.tencent.liteav.sdk.common.LicenseChecker;
import java.util.List;

/* loaded from: classes14.dex */
public class TXLiveBase {
    private static final String TAG = "TXLiveBase";
    private static TXLiveBase instance = new TXLiveBase();
    private static b networkTimeCallback = new b((byte) 0);
    private static TXLiveBaseListener sListener;

    /* renamed from: com.tencent.rtmp.TXLiveBase$1 */
    public class AnonymousClass1 implements LicenseChecker.b {
        public AnonymousClass1() {
        }

        @Override // com.tencent.liteav.sdk.common.LicenseChecker.b
        public final void a(int i16, String str) {
            TXLiveBaseListener tXLiveBaseListener = TXLiveBase.sListener;
            if (tXLiveBaseListener != null) {
                tXLiveBaseListener.onLicenceLoaded(i16, str);
            }
        }
    }

    /* renamed from: com.tencent.rtmp.TXLiveBase$2 */
    public static class AnonymousClass2 implements HttpDnsUtil.a {
        @Override // com.tencent.liteav.base.util.HttpDnsUtil.a
        public final void a(String str, List<String> list) {
            if (TXLiveBase.sListener != null) {
                TXLiveBase.sListener.onCustomHttpDNS(str, list);
            }
        }
    }

    public static class a implements LiteavLog.a {
        private a() {
        }

        public /* synthetic */ a(byte b16) {
            this();
        }

        @Override // com.tencent.liteav.base.util.LiteavLog.a
        public final void a(int i16, String str, String str2) {
            TXLiveBaseListener tXLiveBaseListener = TXLiveBase.sListener;
            if (tXLiveBaseListener != null) {
                tXLiveBaseListener.onLog(i16, str, str2);
            }
        }
    }

    public static class b implements CommonUtil.a {
        private b() {
        }

        public /* synthetic */ b(byte b16) {
            this();
        }

        @Override // com.tencent.liteav.base.util.CommonUtil.a
        public final void a(int i16, String str) {
            TXLiveBase.onUpdateNetworkTime(i16, str);
        }
    }

    static {
        if (q.a()) {
            CommonUtil.setUpdateNetworkTimeCallback(networkTimeCallback);
        }
    }

    private TXLiveBase() {
    }

    public static void enableCustomHttpDNS(boolean z16) {
        if (z16) {
            HttpDnsUtil.enableCustomHttpDNS(true, new HttpDnsUtil.a() { // from class: com.tencent.rtmp.TXLiveBase.2
                @Override // com.tencent.liteav.base.util.HttpDnsUtil.a
                public final void a(String str, List<String> list) {
                    if (TXLiveBase.sListener != null) {
                        TXLiveBase.sListener.onCustomHttpDNS(str, list);
                    }
                }
            });
        } else {
            HttpDnsUtil.enableCustomHttpDNS(false, null);
        }
    }

    public static TXLiveBase getInstance() {
        return instance;
    }

    public static long getNetworkTimestamp() {
        return CommonUtil.getNetworkTimestamp();
    }

    public static String getPituSDKVersion() {
        return "";
    }

    public static String getSDKVersionStr() {
        return CommonUtil.getSDKVersionStr();
    }

    public static boolean isLibraryPathValid(String str) {
        return false;
    }

    public static void onUpdateNetworkTime(int i16, String str) {
        TXLiveBaseListener tXLiveBaseListener = sListener;
        if (tXLiveBaseListener != null) {
            tXLiveBaseListener.onUpdateNetworkTime(i16, str);
        }
    }

    public static void setAppID(String str) {
        LiveSettingJni.setAppId(str);
    }

    public static void setAppVersion(String str) {
        LiteavLog.i(TAG, "Set app version:".concat(String.valueOf(str)));
        LiveSettingJni.setAppVersion(str);
    }

    public static void setConsoleEnabled(boolean z16) {
        LiteavLog.nativeSetConsoleLogEnabled(z16);
    }

    public static boolean setExtID(String str, String str2) {
        return LiteavSystemInfo.setExtID(str, str2);
    }

    public static int setGlobalEnv(String str) {
        return CommonUtil.setGlobalEnv(str);
    }

    public static boolean setLibraryPath(String str) {
        q.a(str);
        boolean zA = q.a();
        if (zA) {
            CommonUtil.setUpdateNetworkTimeCallback(networkTimeCallback);
        }
        return zA;
    }

    public static void setListener(TXLiveBaseListener tXLiveBaseListener) {
        LiteavLog.setCallback(new a((byte) 0));
        LiteavLog.nativeSetLogCallbackEnabled(tXLiveBaseListener != null);
        sListener = tXLiveBaseListener;
    }

    public static void setLogLevel(int i16) {
        LiteavLog.b bVar = LiteavLog.b.kAll;
        LiteavLog.nativeSetLogLevel((i16 != 2 ? i16 != 3 ? i16 != 4 ? i16 != 5 ? i16 != 6 ? LiteavLog.b.kAll : LiteavLog.b.kNone : LiteavLog.b.kFatal : LiteavLog.b.kError : LiteavLog.b.kWarning : LiteavLog.b.kInfo).mNativeValue);
    }

    public static void setPituLicencePath(String str) {
    }

    public static void setUserId(String str) {
        LiveSettingJni.setUserId(str);
    }

    public static int updateNetworkTime() {
        return CommonUtil.updateNetworkTime();
    }

    public String getLicenceInfo(Context context) {
        ContextUtils.initApplicationContext(context.getApplicationContext());
        ContextUtils.setDataDirectorySuffix("liteav");
        return LicenseChecker.getInstance().getLicense(LicenseChecker.c.LIVE);
    }

    public void setLicence(Context context, String str, String str2) {
        ContextUtils.initApplicationContext(context.getApplicationContext());
        ContextUtils.setDataDirectorySuffix("liteav");
        LicenseChecker.getInstance().setListener(new LicenseChecker.b() { // from class: com.tencent.rtmp.TXLiveBase.1
            public AnonymousClass1() {
            }

            @Override // com.tencent.liteav.sdk.common.LicenseChecker.b
            public final void a(int i16, String str3) {
                TXLiveBaseListener tXLiveBaseListener = TXLiveBase.sListener;
                if (tXLiveBaseListener != null) {
                    tXLiveBaseListener.onLicenceLoaded(i16, str3);
                }
            }
        });
        LicenseChecker.getInstance().setLicense(LicenseChecker.c.LIVE, str, str2);
    }
}
