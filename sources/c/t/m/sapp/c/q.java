package c.t.m.sapp.c;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.util.Pair;
import com.tencent.map.geolocation.sapp.TencentLocationManager;
import com.tencent.mapsdk.internal.rv;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.zip.GZIPInputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class q {

    /* renamed from: b, reason: collision with root package name */
    public static String f18908b = "TencentLocation_sapp/comp";

    /* renamed from: c, reason: collision with root package name */
    public static String f18909c = "TencentLocation_sapp/odex";

    /* renamed from: d, reason: collision with root package name */
    public static String f18910d = "complist_loading_sapp";

    /* renamed from: e, reason: collision with root package name */
    public static long f18911e = 0;

    /* renamed from: f, reason: collision with root package name */
    public static String f18912f = "01234567890ABCDEF";

    /* renamed from: g, reason: collision with root package name */
    public static String f18913g = "key-locselfid";

    /* renamed from: h, reason: collision with root package name */
    public static String f18914h = "key-locoutid";

    /* renamed from: i, reason: collision with root package name */
    public static String f18915i = "01234567890ABCDEF";

    /* renamed from: a, reason: collision with root package name */
    public static final Object f18907a = new Object();

    /* renamed from: j, reason: collision with root package name */
    public static HashMap<String, r> f18916j = new HashMap<>();

    public static double a(double d16) {
        return (d16 * 3.141592653589793d) / 180.0d;
    }

    public static boolean b(Context context, String str, Long l16) {
        return a(context, str).a(String.valueOf(l16).getBytes(), false);
    }

    public static String c(Context context, String str, String str2) {
        return a(context, str).a(str2);
    }

    public static boolean d(Context context, String str, String str2) {
        return a(context, str).a(str2.getBytes(), false);
    }

    public static String e() {
        try {
            return Build.MANUFACTURER.replaceAll("[_]", "");
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String f() {
        return "";
    }

    public static int g() {
        return Process.myPid();
    }

    public static String h(Context context) {
        return context.getFilesDir().getAbsolutePath() + File.separator + f18909c;
    }

    public static boolean i(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                return false;
            }
            return activeNetworkInfo.getType() == 1;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean j(Context context) {
        TelephonyManager telephonyManager;
        try {
            telephonyManager = (TelephonyManager) context.getSystemService("phone");
        } catch (Exception unused) {
        }
        if (telephonyManager == null) {
            return false;
        }
        return telephonyManager.getSimState() == 5;
    }

    public static String k(Context context) {
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle != null) {
                if (bundle.containsKey("TencentGeoLocationSDK")) {
                    return bundle.getString("TencentGeoLocationSDK");
                }
                if (bundle.containsKey("TencentMapSDK")) {
                    return bundle.getString("TencentMapSDK");
                }
            }
        } catch (Exception unused) {
        }
        return "";
    }

    public static r a(Context context, String str) {
        if (f18916j.containsKey(str)) {
            return f18916j.get(str);
        }
        r rVar = new r(context.getFilesDir().getAbsolutePath() + "/TencentLocation_sapp/conf/" + str);
        f18916j.put(str, rVar);
        return rVar;
    }

    public static String e(Context context) {
        try {
            int iMyPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
            return null;
        } catch (Exception unused) {
            String str = i.f18892a;
            return null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:6|(2:57|7)|(4:9|59|10|(13:12|16|65|17|(13:63|19|61|22|(1:24)(2:25|26)|27|30|(1:32)|(1:34)|(1:36)|(1:38)|(1:40)|(1:(2:43|(2:45|(1:70)(2:48|67))(2:49|68))(2:50|69))(2:51|52))(1:28)|29|30|(0)|(0)|(0)|(0)|(0)|(0)(0))(12:13|65|17|(0)(0)|29|30|(0)|(0)|(0)|(0)|(0)|(0)(0)))(1:14)|15|16|65|17|(0)(0)|29|30|(0)|(0)|(0)|(0)|(0)|(0)(0)) */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0033 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int f(android.content.Context r9) {
        /*
            java.lang.String r0 = "gps"
            if (r9 != 0) goto L6
            r9 = -1
            return r9
        L6:
            boolean r1 = j(r9)
            r2 = 1
            r3 = 0
            java.lang.String r4 = "wifi"
            java.lang.Object r4 = r9.getSystemService(r4)     // Catch: java.lang.Throwable -> L26
            android.net.wifi.WifiManager r4 = (android.net.wifi.WifiManager) r4     // Catch: java.lang.Throwable -> L26
            if (r4 == 0) goto L26
            boolean r5 = r4.isWifiEnabled()     // Catch: java.lang.Throwable -> L26
            boolean r4 = r4.isScanAlwaysAvailable()     // Catch: java.lang.Throwable -> L27
            if (r4 == 0) goto L23
            r4 = r2
            goto L28
        L23:
            r6 = r2
            r4 = r3
            goto L29
        L26:
            r5 = r3
        L27:
            r4 = r3
        L28:
            r6 = r4
        L29:
            java.lang.String r7 = "location"
            java.lang.Object r7 = r9.getSystemService(r7)     // Catch: java.lang.Exception -> L52
            android.location.LocationManager r7 = (android.location.LocationManager) r7     // Catch: java.lang.Exception -> L52
            if (r7 == 0) goto L52
            android.content.ContentResolver r9 = r9.getContentResolver()     // Catch: java.lang.Throwable -> L3e
            java.lang.String r8 = "location_mode"
            int r9 = android.provider.Settings.Secure.getInt(r9, r8)     // Catch: java.lang.Throwable -> L3e
            goto L3f
        L3e:
            r9 = r3
        L3f:
            boolean r8 = r7.isProviderEnabled(r0)     // Catch: java.lang.Exception -> L53
            java.util.List r7 = r7.getAllProviders()     // Catch: java.lang.Exception -> L53
            if (r7 != 0) goto L4a
            goto L4f
        L4a:
            boolean r0 = r7.contains(r0)     // Catch: java.lang.Exception -> L53
            r3 = r0
        L4f:
            r0 = r3
            r3 = r8
            goto L54
        L52:
            r9 = r3
        L53:
            r0 = r3
        L54:
            r1 = r1 ^ r2
            if (r5 != 0) goto L59
            int r1 = r1 + 2
        L59:
            if (r3 != 0) goto L5d
            int r1 = r1 + 4
        L5d:
            if (r6 != 0) goto L61
            int r1 = r1 + 8
        L61:
            if (r0 != 0) goto L65
            int r1 = r1 + 16
        L65:
            if (r4 != 0) goto L69
            int r1 = r1 + 32
        L69:
            if (r9 == 0) goto L7d
            if (r9 == r2) goto L7a
            r0 = 2
            if (r9 == r0) goto L77
            r0 = 3
            if (r9 == r0) goto L74
            goto L7f
        L74:
            int r1 = r1 + 512
            goto L7f
        L77:
            int r1 = r1 + 256
            goto L7f
        L7a:
            int r1 = r1 + 128
            goto L7f
        L7d:
            int r1 = r1 + 64
        L7f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: c.t.m.sapp.c.q.f(android.content.Context):int");
    }

    public static String g(Context context) {
        try {
            String str = f18912f;
            if (str != null && str.length() != 0 && !"01234567890ABCDEF".equals(f18912f)) {
                return f18912f;
            }
            String strA = l.a(b(context, "LocationSDK", "_col_ooo_"));
            if (!"01234567890ABCDEF".equals(strA) && !"".equals(strA)) {
                f18912f = strA;
                return strA;
            }
            String strB = b(context, "TLocationSDK", f18914h);
            if (!"01234567890ABCDEF".equals(strB)) {
                f18912f = strB;
                return strB;
            }
            String strB2 = b(context, "TLocationSDK", f18913g);
            if (!"01234567890ABCDEF".equals(strB2)) {
                f18912f = strB2;
                return strB2;
            }
            String strB3 = b(context, "LocationSDK", "loc_id_LocCommId");
            f18912f = strB3;
            return strB3;
        } catch (Throwable unused) {
            f18912f = "01234567890ABCDEF";
            return "01234567890ABCDEF";
        }
    }

    public static String c(Context context) {
        return context.getFilesDir().getAbsolutePath() + File.separator + f18908b;
    }

    public static String d(Context context) {
        String strE = e(context);
        return strE == null ? c() : strE;
    }

    public static String b(Context context) throws PackageManager.NameNotFoundException {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            String str = packageInfo.versionName;
            int i16 = packageInfo.versionCode;
            if (str != null && str.trim().length() > 0) {
                return str;
            }
            return "" + i16;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String c() throws IOException {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new File("/proc/" + Process.myPid() + "/cmdline")));
            String strTrim = bufferedReader.readLine().trim();
            bufferedReader.close();
            return strTrim;
        } catch (Exception unused) {
            String str = i.f18892a;
            return null;
        }
    }

    public static long d() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return statFs.getAvailableBlocks() * statFs.getBlockSize();
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static Long a(Context context, String str, Long l16) {
        try {
            return Long.valueOf(Long.parseLong(a(context, str).a(String.valueOf(l16))));
        } catch (Exception unused) {
            return l16;
        }
    }

    public static String c(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("status");
            e.b().a("DRG", "statucode:" + string);
            if (string.equals("-3")) {
                return null;
            }
            if (string.equals("0")) {
                JSONArray jSONArray = jSONObject.getJSONArray("compList");
                String str2 = "";
                for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i16);
                    int i17 = jSONObject2.getInt("compId");
                    String string2 = jSONObject2.getString("compVer");
                    String string3 = jSONObject2.getString("md5");
                    int i18 = jSONObject2.getInt("size");
                    str2 = str2 + i17 + "," + string2 + "," + jSONObject2.getString("compName") + "," + i18 + "," + string3 + ",;";
                }
                return str2;
            }
            if (string.equals("-1") || string.equals("-2") || string.equals("-4")) {
                return null;
            }
            string.equals("-5");
            return null;
        } catch (Exception e16) {
            e.b().a("DRG", "statucode:" + e16.toString());
            return null;
        }
    }

    public static List<a> d(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            for (String str2 : str.split(";")) {
                String[] strArrSplit = str2.split(",");
                if (strArrSplit.length >= 5) {
                    try {
                        a aVar = new a();
                        aVar.f18847a = Integer.valueOf(strArrSplit[0]).intValue();
                        aVar.f18848b = strArrSplit[1];
                        aVar.f18849c = strArrSplit[2];
                        aVar.f18850d = Integer.valueOf(strArrSplit[3]).intValue();
                        aVar.f18851e = strArrSplit[4];
                        if (strArrSplit.length > 5) {
                            aVar.f18852f = strArrSplit[5];
                        }
                        arrayList.add(aVar);
                    } catch (Exception unused) {
                    }
                }
            }
        } catch (Exception unused2) {
        }
        return arrayList;
    }

    public static void a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        f18908b = "TencentLocation_sapp/comp";
        f18909c = "TencentLocation_sapp/odex";
        f18908b += "_atuo_" + jCurrentTimeMillis;
        f18909c += "_atuo_" + jCurrentTimeMillis;
    }

    public static int b() {
        return Build.VERSION.SDK_INT;
    }

    public static String b(Context context, String str, String str2) {
        try {
            if (p.f18906b == null) {
                p.f18906b = context;
            }
            return (String) p.a(str, str2, "01234567890ABCDEF");
        } catch (Throwable unused) {
            return "01234567890ABCDEF";
        }
    }

    public static byte[] b(byte[] bArr) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayInputStream byteArrayInputStream;
        GZIPInputStream gZIPInputStream;
        byte[] byteArray = null;
        byteArray = null;
        byteArray = null;
        byteArray = null;
        gZIPInputStream = null;
        gZIPInputStream = null;
        GZIPInputStream gZIPInputStream2 = null;
        byteArray = null;
        byteArray = null;
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            byteArrayInputStream = new ByteArrayInputStream(bArr);
                            try {
                                gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                            } catch (Error unused) {
                                gZIPInputStream = null;
                            } catch (Exception unused2) {
                                gZIPInputStream = null;
                            } catch (Throwable th6) {
                                th = th6;
                            }
                        } catch (Error unused3) {
                            gZIPInputStream = null;
                            byteArrayInputStream = null;
                        } catch (Exception unused4) {
                            gZIPInputStream = null;
                            byteArrayInputStream = null;
                        } catch (Throwable th7) {
                            th = th7;
                            byteArrayInputStream = null;
                        }
                        try {
                            byte[] bArr2 = new byte[307200];
                            while (true) {
                                int i16 = gZIPInputStream.read(bArr2);
                                if (i16 < 0) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr2, 0, i16);
                            }
                            byteArray = byteArrayOutputStream.toByteArray();
                            gZIPInputStream.close();
                            byteArrayInputStream.close();
                            byteArrayOutputStream.close();
                        } catch (Error unused5) {
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (byteArrayInputStream != null) {
                                byteArrayInputStream.close();
                            }
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            return byteArray;
                        } catch (Exception unused6) {
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (byteArrayInputStream != null) {
                                byteArrayInputStream.close();
                            }
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            return byteArray;
                        } catch (Throwable th8) {
                            gZIPInputStream2 = gZIPInputStream;
                            th = th8;
                            if (gZIPInputStream2 != null) {
                                try {
                                    gZIPInputStream2.close();
                                } catch (Exception unused7) {
                                    throw th;
                                }
                            }
                            if (byteArrayInputStream != null) {
                                byteArrayInputStream.close();
                            }
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            throw th;
                        }
                    } catch (Error unused8) {
                        gZIPInputStream = null;
                        byteArrayOutputStream = null;
                        byteArrayInputStream = null;
                    } catch (Exception unused9) {
                        gZIPInputStream = null;
                        byteArrayOutputStream = null;
                        byteArrayInputStream = null;
                    } catch (Throwable th9) {
                        th = th9;
                        byteArrayOutputStream = null;
                        byteArrayInputStream = null;
                    }
                }
            } catch (Exception unused10) {
            }
        }
        return byteArray;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0061 A[Catch: Exception -> 0x006e, TRY_LEAVE, TryCatch #0 {Exception -> 0x006e, blocks: (B:5:0x0007, B:7:0x0029, B:10:0x002d, B:12:0x0030, B:14:0x003c, B:16:0x0044, B:18:0x004c, B:20:0x0052, B:23:0x0061), top: B:27:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(android.content.Context r5) {
        /*
            java.lang.String r0 = "odex_"
            java.lang.String r1 = "/TencentLocation_sapp"
            if (r5 != 0) goto L7
            return
        L7:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L6e
            r2.<init>()     // Catch: java.lang.Exception -> L6e
            java.io.File r5 = r5.getFilesDir()     // Catch: java.lang.Exception -> L6e
            java.lang.String r5 = r5.getAbsolutePath()     // Catch: java.lang.Exception -> L6e
            r2.append(r5)     // Catch: java.lang.Exception -> L6e
            r2.append(r1)     // Catch: java.lang.Exception -> L6e
            java.lang.String r5 = r2.toString()     // Catch: java.lang.Exception -> L6e
            java.io.File r1 = new java.io.File     // Catch: java.lang.Exception -> L6e
            r1.<init>(r5)     // Catch: java.lang.Exception -> L6e
            java.io.File[] r5 = r1.listFiles()     // Catch: java.lang.Exception -> L6e
            if (r5 == 0) goto L6e
            int r1 = r5.length     // Catch: java.lang.Exception -> L6e
            if (r1 <= 0) goto L6e
            r1 = 0
        L2d:
            int r2 = r5.length     // Catch: java.lang.Exception -> L6e
            if (r1 >= r2) goto L6e
            r2 = r5[r1]     // Catch: java.lang.Exception -> L6e
            java.lang.String r3 = r2.getName()     // Catch: java.lang.Exception -> L6e
            boolean r4 = r2.isDirectory()     // Catch: java.lang.Exception -> L6e
            if (r4 == 0) goto L6b
            java.lang.String r4 = "_atuo_"
            boolean r4 = r3.contains(r4)     // Catch: java.lang.Exception -> L6e
            if (r4 == 0) goto L6b
            java.lang.String r4 = c.t.m.sapp.c.q.f18908b     // Catch: java.lang.Exception -> L6e
            boolean r4 = r4.contains(r3)     // Catch: java.lang.Exception -> L6e
            if (r4 != 0) goto L6b
            boolean r4 = r3.startsWith(r0)     // Catch: java.lang.Exception -> L6e
            if (r4 == 0) goto L61
            java.lang.String r4 = "comp_"
            java.lang.String r3 = r3.replaceAll(r0, r4)     // Catch: java.lang.Exception -> L6e
            java.lang.String r4 = c.t.m.sapp.c.q.f18908b     // Catch: java.lang.Exception -> L6e
            boolean r3 = r4.contains(r3)     // Catch: java.lang.Exception -> L6e
            if (r3 == 0) goto L61
            goto L6b
        L61:
            java.lang.String r3 = r2.getAbsolutePath()     // Catch: java.lang.Exception -> L6e
            b(r3)     // Catch: java.lang.Exception -> L6e
            r2.delete()     // Catch: java.lang.Exception -> L6e
        L6b:
            int r1 = r1 + 1
            goto L2d
        L6e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c.t.m.sapp.c.q.a(android.content.Context):void");
    }

    public static List<String> a(Context context, File file) {
        ArrayList arrayList;
        File[] fileArrListFiles;
        String str = "";
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length <= 0) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (File file2 : fileArrListFiles) {
                arrayList.add(file2.getName() + "," + file2.length() + "," + a(file2));
                str = str + file2.getName() + "," + file2.length() + "," + a(file2) + ";";
            }
        }
        i.a("before check ,private dir files:" + str);
        return arrayList;
    }

    public static boolean b(String str) {
        File file = new File(str);
        if (!file.exists()) {
            return false;
        }
        String[] list = file.list();
        if (list != null && list.length != 0) {
            for (String str2 : list) {
                File file2 = new File(str, str2);
                if (file2.isDirectory()) {
                    b(file2.getAbsolutePath());
                    file2.delete();
                } else {
                    file2.delete();
                }
            }
        }
        return true;
    }

    public static void a(Context context, Pair<String, String> pair) {
        Object obj;
        try {
            if (!TencentLocationManager.TYPE_OAID.equals(pair.first) || (obj = pair.second) == null || ((String) obj).length() <= 0) {
                return;
            }
            Object obj2 = pair.second;
            f18915i = (String) obj2;
            a(context, f18914h, (String) obj2);
        } catch (Throwable unused) {
        }
    }

    public static void a(Context context, String str, String str2) {
        try {
            if (p.f18906b == null) {
                p.f18906b = context;
            }
            p.b("TLocationSDK", str, str2);
        } catch (Throwable unused) {
        }
    }

    public static String a(File file) throws NoSuchAlgorithmException, IOException {
        if (!file.isFile()) {
            return null;
        }
        byte[] bArr = new byte[1024];
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            FileInputStream fileInputStream = new FileInputStream(file);
            while (true) {
                int i16 = fileInputStream.read(bArr, 0, 1024);
                if (i16 != -1) {
                    messageDigest.update(bArr, 0, i16);
                } else {
                    fileInputStream.close();
                    return a(messageDigest.digest());
                }
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean b(Context context, String str, String str2, String str3, long j16, byte[] bArr) throws IOException {
        String str4 = str2 + File.separator + str3;
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdir();
        }
        boolean z16 = false;
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            FileOutputStream fileOutputStream = new FileOutputStream(str4);
            while (true) {
                int i16 = fileInputStream.read(bArr);
                if (i16 > 0) {
                    fileOutputStream.write(bArr, 0, i16);
                } else {
                    fileOutputStream.close();
                    z16 = true;
                    fileInputStream.close();
                    return true;
                }
            }
        } catch (Exception unused) {
            return z16;
        }
    }

    public static String a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b16 : bArr) {
            String hexString = Integer.toHexString(b16 & 255);
            if (hexString.length() == 1) {
                stringBuffer.append("0");
            }
            stringBuffer.append(hexString);
        }
        return stringBuffer.toString().toLowerCase();
    }

    public static String b(Context context, String str) throws IOException {
        StringBuilder sb6 = new StringBuilder();
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, rv.f32703b));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb6.append(line);
            }
            bufferedReader.close();
            inputStreamOpen.close();
        } catch (UnsupportedEncodingException | IOException unused) {
        }
        return sb6.toString();
    }

    public static void a(long j16) throws InterruptedException {
        try {
            Thread.sleep(j16);
        } catch (InterruptedException unused) {
        }
    }

    public static String a(List<a> list) {
        StringBuilder sb6 = new StringBuilder();
        for (a aVar : list) {
            sb6.append(aVar.f18847a);
            sb6.append(",");
            sb6.append(aVar.f18848b);
            sb6.append(",");
            if (!aVar.f18849c.contains(ShareConstants.DEX_SUFFIX)) {
                aVar.f18849c += ShareConstants.DEX_SUFFIX;
            }
            sb6.append(aVar.f18849c);
            sb6.append(",");
            sb6.append(aVar.f18850d);
            sb6.append(",");
            sb6.append(aVar.f18851e);
            sb6.append(",");
            sb6.append(aVar.f18852f);
            sb6.append(";");
        }
        return sb6.toString();
    }

    public static boolean a(Context context, List<a> list) {
        List<a> listD = d(c(context, "__SP_UPDATE_TencentLoc_COMP_INFO__sapp_", ""));
        if (list.size() == 0) {
            return false;
        }
        if (listD.size() == 0) {
            return d(context, "__SP_UPDATE_TencentLoc_COMP_INFO__sapp_", a(list));
        }
        for (int i16 = 0; i16 < listD.size(); i16++) {
            a aVar = listD.get(i16);
            int i17 = 0;
            while (true) {
                if (i17 < list.size()) {
                    a aVar2 = list.get(i17);
                    if (aVar2.f18847a == aVar.f18847a) {
                        aVar.f18849c = aVar2.f18849c;
                        aVar.f18848b = aVar2.f18848b;
                        aVar.f18850d = aVar2.f18850d;
                        aVar.f18851e = aVar2.f18851e;
                        break;
                    }
                    i17++;
                }
            }
        }
        return d(context, "__SP_UPDATE_TencentLoc_COMP_INFO__sapp_", a(listD));
    }

    public static boolean a(Context context, String str, String str2, String str3, long j16, byte[] bArr) throws Throwable {
        String str4 = str2 + File.separator + str3;
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdir();
        }
        boolean z16 = false;
        try {
            InputStream inputStreamOpen = context.getResources().getAssets().open(str);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            inputStreamOpen.available();
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str4, true), 1024);
            while (true) {
                int i16 = inputStreamOpen.read(bArr);
                if (i16 <= 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i16);
            }
            byteArrayOutputStream.close();
            byte[] bArrB = b(l.a(byteArrayOutputStream.toByteArray(), "sE0zy%DVqLnXA$hmNZ8NBwcg7FDrvi!q"));
            if (bArrB != null) {
                bufferedOutputStream.write(bArrB);
                bufferedOutputStream.close();
                z16 = true;
            }
            inputStreamOpen.close();
        } catch (Exception e16) {
            i.a("copy base to private dir", e16);
        }
        return z16;
    }

    public static boolean a(String str) {
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
            return true;
        }
        String[] list = file.list();
        if (list != null && list.length != 0) {
            for (String str2 : list) {
                File file2 = new File(str, str2);
                if (file2.isDirectory()) {
                    b(file2.getAbsolutePath());
                    file2.delete();
                } else {
                    file2.delete();
                }
            }
        }
        return true;
    }

    public static double a(double d16, double d17, double d18, double d19) {
        double dA = a(d16);
        double dA2 = a(d18);
        return (Math.round(((Math.asin(Math.sqrt(Math.pow(Math.sin((dA - dA2) / 2.0d), 2.0d) + ((Math.cos(dA) * Math.cos(dA2)) * Math.pow(Math.sin((a(d17) - a(d19)) / 2.0d), 2.0d)))) * 2.0d) * 6378.137d) * 10000.0d) / 10000.0d) * 1000.0d;
    }
}
