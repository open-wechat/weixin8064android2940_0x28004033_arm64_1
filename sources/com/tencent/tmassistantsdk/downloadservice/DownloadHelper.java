package com.tencent.tmassistantsdk.downloadservice;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Environment;
import android.os.PowerManager;
import android.os.StatFs;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.tmassistantsdk.storage.TMAssistantFile;
import com.tencent.tmassistantsdk.util.GlobalUtil;
import com.tencent.tmassistantsdk.util.TMLog;
import java.net.URI;
import java.net.URLDecoder;
import java.net.URLEncoder;

/* loaded from: classes11.dex */
public class DownloadHelper {
    public static final int PHONE = 1;
    public static final float SAVE_FATOR = 1.5f;
    public static final long SAVE_LENGTH = 104857600;
    public static final int SDCARD = 2;
    public static final String TAG = "DownloadHelper";
    public static final int UNKNOWN = 0;

    public static String correctFileName(String str) {
        return str.replace("?", "_").replace("*", "_").replace(" ", "_").replace("$", "_").replace("&", "_").replace("@", "_").replace("#", "_").replace("<", "_").replace(">", "_").replace("|", "_").replace(":", "_").replace("/", "_").replace("\\", "_").replace("\"", "_");
    }

    public static String correctURL(String str) {
        String strTrim = str.replace("\r", "").replace("\n", "").trim();
        String str2 = new String(strTrim);
        try {
            Uri uri = Uri.parse(strTrim);
            String lastPathSegment = uri.getLastPathSegment();
            return (lastPathSegment == null || lastPathSegment.length() <= 0) ? str2 : str2.replace(lastPathSegment, URLEncoder.encode(uri.getLastPathSegment()).replace("+", "%20"));
        } catch (Exception e16) {
            m2.n(TAG, e16, "", new Object[0]);
            return str2;
        }
    }

    public static String decodeFileName(String str) {
        if (str != null) {
            return URLDecoder.decode(str);
        }
        return null;
    }

    public static String genAPKFileName(String str) {
        if (!str.contains(".apk")) {
            return null;
        }
        String strTrim = str.trim().substring(str.lastIndexOf("/") + 1).trim();
        if (strTrim.contains("?")) {
            strTrim = strTrim.substring(0, strTrim.lastIndexOf("?"));
        }
        if (TextUtils.isEmpty(strTrim)) {
            return null;
        }
        TMLog.i(TAG, "file name = " + strTrim);
        return renameAPKFileName(strTrim);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String generateFileNameFromURL(java.lang.String r2, java.lang.String r3) throws java.security.NoSuchAlgorithmException {
        /*
            java.lang.String r0 = com.tencent.tmassistantsdk.util.GlobalUtil.calcMD5AsString(r2)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L16
            int r2 = r2.hashCode()
            int r2 = java.lang.Math.abs(r2)
            java.lang.String r0 = java.lang.Integer.toString(r2)
        L16:
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            if (r2 != 0) goto L3d
            java.lang.String r2 = "application/vnd.android.package-archive"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L27
            java.lang.String r2 = ".apk"
            goto L3f
        L27:
            java.lang.String r2 = "application/tm.android.apkdiff"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L32
            java.lang.String r2 = ".diff"
            goto L3f
        L32:
            java.lang.String r2 = "resource/tm.android.unknown"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L3d
            java.lang.String r2 = ".other"
            goto L3f
        L3d:
            java.lang.String r2 = ""
        L3f:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r0)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tmassistantsdk.downloadservice.DownloadHelper.generateFileNameFromURL(java.lang.String, java.lang.String):java.lang.String");
    }

    public static synchronized String getNetStatus() {
        Context context = GlobalUtil.getInstance().getContext();
        if (context == null) {
            return "";
        }
        try {
            if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0) {
                return "";
            }
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) a3.f181960a.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return "";
            }
            if (activeNetworkInfo.getType() == 1) {
                return "wifi";
            }
            String extraInfo = activeNetworkInfo.getExtraInfo();
            if (extraInfo == null) {
                return "";
            }
            String lowerCase = extraInfo.toLowerCase();
            TMLog.v(TAG, "netInfo  =  " + lowerCase);
            return lowerCase;
        } catch (Exception unused) {
            return "";
        }
    }

    public static int getStorePosition(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if (str == null || !str.startsWith("/data")) {
            return TMAssistantFile.isSDCardExistAndCanWrite() ? 2 : 0;
        }
        return 1;
    }

    public static PowerManager.WakeLock getWakeLock() {
        return null;
    }

    public static boolean isDownloadFileExisted(String str, String str2) {
        try {
            z7 z7VarA = z7.a(TMAssistantFile.getSaveFilePath(generateFileNameFromURL(str, str2)));
            String str3 = z7VarA.f199965f;
            if (str3 != null) {
                String strK = e8.k(str3, false, false);
                if (!str3.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
            if (z2VarO.a()) {
                return z2VarO.f199952a.B(z2VarO.f199953b);
            }
            return false;
        } catch (Exception e16) {
            m2.n(TAG, e16, "", new Object[0]);
            return false;
        }
    }

    public static boolean isNetworkConncted() {
        if (GlobalUtil.getInstance().getContext() == null) {
            TMLog.w(TAG, "GlobalUtil.getInstance().getContext() == null.");
            return false;
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) a3.f181960a.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            return activeNetworkInfo.isAvailable();
        }
        return false;
    }

    public static boolean isSpaceEnough(String str, long j16) {
        int storePosition = getStorePosition(str);
        long j17 = 0;
        if (storePosition == 1) {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            long blockSize = statFs.getBlockSize() * (statFs.getAvailableBlocks() - 4);
            if (blockSize >= 0) {
                j17 = blockSize;
            }
        } else if (storePosition != 2) {
            j17 = -1;
        } else if ("mounted".equals(Environment.getExternalStorageState())) {
            z7 z7VarA = z7.a(Environment.getExternalStorageDirectory().getPath());
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            StatFs statFs2 = new StatFs(z7VarA.toString());
            long blockSize2 = statFs2.getBlockSize() * (statFs2.getAvailableBlocks() - 4);
            if (blockSize2 >= 0) {
                j17 = blockSize2;
            }
        }
        long j18 = (long) (j16 * 1.5f);
        return j18 > SAVE_LENGTH ? j17 >= j18 : j17 >= SAVE_LENGTH;
    }

    public static boolean isValidURL(String str) {
        try {
            new URI(correctURL(str));
            return true;
        } catch (Throwable th6) {
            m2.n(TAG, th6, "", new Object[0]);
            return false;
        }
    }

    public static String renameAPKFileName(String str) {
        String str2;
        z2 z2VarO;
        if (str == null) {
            return null;
        }
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf <= 0 || iLastIndexOf == str.length() - 1) {
            return str;
        }
        String[] strArr = {str.substring(0, iLastIndexOf), str.substring(iLastIndexOf, str.length())};
        int i16 = 0;
        do {
            if (i16 == 0) {
                str2 = str;
            } else {
                str2 = strArr[0] + "(" + i16 + ")" + strArr[1];
            }
            i16++;
            z7 z7VarA = z7.a(TMAssistantFile.getSavePathRootDir() + "/" + str2);
            String str3 = z7VarA.f199965f;
            if (str3 != null) {
                String strK = e8.k(str3, false, false);
                if (!str3.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        } while (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b));
        return str2;
    }

    public static boolean isDownloadFileExisted(String str) {
        if (str == null) {
            return false;
        }
        try {
            z7 z7VarA = z7.a(TMAssistantFile.getSaveFilePath(str));
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
            if (z2VarO.a()) {
                return z2VarO.f199952a.B(z2VarO.f199953b);
            }
            return false;
        } catch (Exception e16) {
            m2.n(TAG, e16, "", new Object[0]);
            return false;
        }
    }
}
