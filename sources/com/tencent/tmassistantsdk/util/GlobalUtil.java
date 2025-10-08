package com.tencent.tmassistantsdk.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import u3.j;

/* loaded from: classes11.dex */
public class GlobalUtil {
    static final int NET_TYPE_WIFI = 4;
    protected static final String SharedPreferencesName = "TMAssistantSDKSharedPreference";
    private static final String TAG = "GlobalUtil";
    protected static GlobalUtil mInstance;
    protected static int mMemUUID;
    protected Context mContext;
    public HashMap<Integer, String> mJCECmdIdMap;
    public String mQUA = "";
    public final int JCE_CMDID_Empty = 0;
    public final int JCE_CMDID_ReportLog = 1;
    public final int JCE_CMDID_GetSettings = 2;
    public final int JCE_CMDID_GetAppUpdate = 3;
    public final int JCE_CMDID_GetAuthorized = 4;
    public final int JCE_CMDID_GetAppSimpleDetail = 5;

    public GlobalUtil() {
        this.mJCECmdIdMap = null;
        HashMap<Integer, String> map = new HashMap<>();
        this.mJCECmdIdMap = map;
        map.put(1, "ReportLog");
        this.mJCECmdIdMap.put(2, "GetSettings");
        this.mJCECmdIdMap.put(3, "GetAppUpdate");
        this.mJCECmdIdMap.put(4, "GetAuthorized");
        this.mJCECmdIdMap.put(5, "GetAppSimpleDetail");
    }

    public static ArrayList<String> String2List(String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(",")) {
                if (!TextUtils.isEmpty(str2)) {
                    arrayList.add(str2);
                }
            }
        }
        return arrayList;
    }

    public static int assistantErrorCode2SDKErrorCode(int i16) {
        if (i16 == -1000) {
            return 604;
        }
        if (i16 == -16) {
            return 731;
        }
        if (i16 == -15) {
            return 1;
        }
        if (i16 == -1) {
            return 709;
        }
        if (i16 == 0) {
            return 0;
        }
        switch (i16) {
            case -28:
                break;
            case -27:
                break;
            case -26:
            case -24:
                break;
            case -25:
                break;
            case -23:
                break;
            case -22:
                break;
            case -21:
                break;
            default:
                switch (i16) {
                }
        }
        return 604;
    }

    public static int assistantState2SDKState(int i16) {
        if (i16 == 1) {
            return 2;
        }
        if (i16 == 2) {
            return 3;
        }
        if (i16 == 3) {
            return 5;
        }
        if (i16 == 4) {
            return 4;
        }
        if (i16 != 6) {
            return i16 != 9 ? 0 : 6;
        }
        return 1;
    }

    public static String calcMD5AsString(String str) throws NoSuchAlgorithmException {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        byte[] bytes = str.getBytes();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.reset();
            messageDigest.update(bytes, 0, bytes.length);
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b16 : bArrDigest) {
                stringBuffer.append(Integer.toHexString(b16 & 255));
            }
            return stringBuffer.toString();
        } catch (NoSuchAlgorithmException e16) {
            m2.n(TAG, e16, "", new Object[0]);
            return "";
        }
    }

    public static void deleteOldDB(String str) {
        if (getInstance().getContext() != null) {
            r6 r6VarJ = r6.j(getInstance().getContext().getDatabasePath(str));
            if (r6VarJ.m()) {
                try {
                    r6VarJ.l();
                    TMLog.i(TAG, "deleteDB");
                } catch (Exception unused) {
                    TMLog.i(TAG, "deleteDB failed");
                }
            }
        }
    }

    public static String getAppPackageName(Context context) {
        return context != null ? context.getPackageName() : "";
    }

    public static int getAppVersionCode(Context context) {
        if (context != null) {
            try {
                return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException e16) {
                m2.n(TAG, e16, "", new Object[0]);
            }
        }
        return 0;
    }

    public static synchronized GlobalUtil getInstance() {
        if (mInstance == null) {
            mInstance = new GlobalUtil();
        }
        return mInstance;
    }

    public static synchronized int getMemUUID() {
        int i16;
        i16 = mMemUUID;
        mMemUUID = i16 + 1;
        return i16;
    }

    public static boolean isDBExist(String str) {
        return getInstance().getContext() != null && r6.j(getInstance().getContext().getDatabasePath(str)).m();
    }

    public static void updateFilePathAuthorized(String str) throws IOException {
        r6 r6Var = new r6(z7.a(str));
        String strQ = r6Var.q();
        String strQ2 = new r6(strQ).q();
        String strQ3 = new r6(strQ2).q();
        try {
            Runtime.getRuntime().exec("chmod 777 " + r6Var.o());
            Runtime.getRuntime().exec("chmod 777 ".concat(strQ));
            Runtime.getRuntime().exec("chmod 777 ".concat(strQ2));
            Runtime.getRuntime().exec("chmod 777" + strQ3);
        } catch (IOException e16) {
            m2.n(TAG, e16, "", new Object[0]);
        }
    }

    public boolean canReportValue() {
        return false;
    }

    public void destroy() {
        this.mContext = null;
        mInstance = null;
    }

    public Context getContext() {
        return this.mContext;
    }

    public int getJceCmdIdByClassName(String str) {
        HashMap<Integer, String> map;
        if (str != null && (map = this.mJCECmdIdMap) != null) {
            for (Map.Entry<Integer, String> entry : map.entrySet()) {
                if (entry != null) {
                    Integer key = entry.getKey();
                    String value = entry.getValue();
                    if (value != null && value.equals(str)) {
                        return key.intValue();
                    }
                }
            }
        }
        return 0;
    }

    public String getNetworkOperator() {
        Context context = this.mContext;
        return context == null ? "" : ((TelephonyManager) context.getSystemService("phone")).getNetworkOperator();
    }

    public int getNetworkType() {
        Context context = this.mContext;
        if (context == null) {
            return 0;
        }
        try {
            if (j.a(context, "android.permission.READ_PHONE_STATE") == 0) {
                return ((TelephonyManager) this.mContext.getSystemService("phone")).getNetworkType();
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    public String getPhoneGuid() {
        SharedPreferences sharedPreferences;
        Context context = this.mContext;
        return (context == null || (sharedPreferences = context.getSharedPreferences(SharedPreferencesName, 0)) == null) ? "" : sharedPreferences.getString("TMAssistantSDKPhoneGUID", "");
    }

    public int getQQDownloaderAPILevel() throws PackageManager.NameNotFoundException {
        Bundle bundle;
        Context context = this.mContext;
        if (context == null) {
            return 0;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo("com.tencent.android.qqdownloader", 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                return 0;
            }
            return bundle.getInt("com.tencent.android.qqdownloader.sdk.apilevel");
        } catch (Exception e16) {
            m2.n(TAG, e16, "", new Object[0]);
            return 0;
        }
    }

    public int getQQDownloaderVersionCode() throws PackageManager.NameNotFoundException {
        PackageManager packageManager;
        Context context = this.mContext;
        if (context != null && (packageManager = context.getPackageManager()) != null) {
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo("com.tencent.android.qqdownloader", 0);
                if (packageInfo == null) {
                    return 0;
                }
                return packageInfo.versionCode;
            } catch (PackageManager.NameNotFoundException e16) {
                m2.n(TAG, e16, "", new Object[0]);
            }
        }
        return 0;
    }

    public void setContext(Context context) {
        this.mContext = context;
        this.mQUA = new QUASetting(context).buildQUA();
    }

    public void setNetTypeValue(byte b16) {
        SharedPreferences sharedPreferences;
        Context context = this.mContext;
        if (context == null || (sharedPreferences = context.getSharedPreferences(SharedPreferencesName, 0)) == null || Byte.parseByte(sharedPreferences.getString("TMAssistantSDKNetType", "0")) == b16) {
            return;
        }
        sharedPreferences.edit().putString("TMAssistantSDKNetType", ((int) b16) + "").commit();
    }

    public void setPhoneGuid(String str) {
        SharedPreferences sharedPreferences;
        Context context = this.mContext;
        if (context == null || str == null || (sharedPreferences = context.getSharedPreferences(SharedPreferencesName, 0)) == null) {
            return;
        }
        sharedPreferences.edit().putString("TMAssistantSDKPhoneGUID", str).commit();
    }
}
