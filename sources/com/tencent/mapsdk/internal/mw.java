package com.tencent.mapsdk.internal;

import android.content.Context;
import android.content.res.AssetManager;
import android.text.TextUtils;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.NoSuchAlgorithmException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class mw {

    /* renamed from: a, reason: collision with root package name */
    private static final String f31897a = "tencentmap";

    /* renamed from: b, reason: collision with root package name */
    private static final String f31898b = "/mapsdk_vector/";

    /* renamed from: c, reason: collision with root package name */
    private static String f31899c = null;

    /* renamed from: d, reason: collision with root package name */
    private static String f31900d = null;

    /* renamed from: e, reason: collision with root package name */
    private static String f31901e = "resourceVersion.dat";

    private static InputStream a(Context context, String str, String str2) {
        return b(context, str + str2);
    }

    public static final InputStream b(Context context, String str) {
        AssetManager assets;
        if (context == null || (assets = context.getAssets()) == null) {
            return null;
        }
        try {
            return assets.open(str);
        } catch (IOException e16) {
            LogUtil.b("asset", e16.getMessage(), e16);
            return null;
        }
    }

    public static void c(mv mvVar, String str) throws NoSuchAlgorithmException, IOException {
        String strA;
        File file = new File(str, ep.f30795b);
        String strA2 = mvVar.a("indoormap_style_md5");
        String strA3 = null;
        if (!TextUtils.isEmpty(strA2)) {
            LogUtil.b(kx.f31644g, "\u6821\u9a8c\u6587\u4ef6:indoor_style.dat");
            try {
                strA = lh.a(file);
            } catch (FileNotFoundException unused) {
                strA = null;
            }
            if (!TextUtils.equals(strA, strA2)) {
                LogUtil.b(kx.f31644g, "\u6587\u4ef6md5\u6821\u9a8c\u5931\u8d25:" + strA + "," + strA);
                file.delete();
                mvVar.a(new String[]{"indoormap_style_version", "indoormap_style_md5"});
            }
        }
        File file2 = new File(str, ep.f30796c);
        String strA4 = mvVar.a("indoormap_style_night_md5");
        if (TextUtils.isEmpty(strA4)) {
            return;
        }
        LogUtil.b(kx.f31644g, "\u6821\u9a8c\u6587\u4ef6:indoor_style_night.dat");
        try {
            strA3 = lh.a(file2);
        } catch (FileNotFoundException unused2) {
        }
        if (TextUtils.equals(strA3, strA4)) {
            return;
        }
        LogUtil.b(kx.f31644g, "\u6587\u4ef6md5\u6821\u9a8c\u5931\u8d25:" + strA3 + "," + strA4);
        file2.delete();
        mvVar.a(new String[]{"indoormap_style_night_version", "indoormap_style_night_md5"});
    }

    public static void d(mv mvVar, String str) {
        File file = new File(str, ep.f30798e);
        String strA = mvVar.a(er.f30844y);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        try {
            if (TextUtils.equals(lh.a(file), strA)) {
                return;
            }
            file.delete();
            mvVar.a(new String[]{er.f30838s, er.f30844y});
        } catch (FileNotFoundException e16) {
            LogUtil.c("config error: ", e16);
            mvVar.a(new String[]{er.f30838s, er.f30844y});
        }
    }

    public static void a(Context context, mv mvVar, String str, String str2) throws Throwable {
        InputStream inputStreamB;
        File file = new File(str, str2);
        FileOutputStream fileOutputStream = null;
        try {
            inputStreamB = kt.b(mz.a(context, (TencentMapOptions) null).b((String) null) + str2);
            if (inputStreamB == null) {
                try {
                    if (f31899c != null) {
                        if (!file.exists() || a(context, mvVar, f31899c, str2, true)) {
                            inputStreamB = b(context, f31899c + str2);
                        }
                    } else if (f31900d != null && (!file.exists() || a(context, mvVar, f31900d, str2, false))) {
                        inputStreamB = kt.b(f31900d + str2);
                    }
                } catch (IOException unused) {
                } catch (Throwable th6) {
                    th = th6;
                    kt.a(fileOutputStream);
                    kt.a((Closeable) inputStreamB);
                    throw th;
                }
            }
            if (inputStreamB == null) {
                String strE = mz.a(context, (TencentMapOptions) null).e();
                if (!file.exists() || a(context, mvVar, strE, str2, false)) {
                    inputStreamB = kt.b(strE + str2);
                }
            }
            if (inputStreamB == null && (!file.exists() || a(context, mvVar, hn.f31243d, str2, true))) {
                inputStreamB = a(context, str2);
            }
        } catch (IOException unused2) {
            inputStreamB = null;
        } catch (Throwable th7) {
            th = th7;
            inputStreamB = null;
        }
        if (inputStreamB == null) {
            kt.a(fileOutputStream);
        } else {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                kt.a(inputStreamB, fileOutputStream2);
                kt.a(fileOutputStream2);
            } catch (IOException unused3) {
                fileOutputStream = fileOutputStream2;
            } catch (Throwable th8) {
                fileOutputStream = fileOutputStream2;
                th = th8;
                kt.a(fileOutputStream);
                kt.a((Closeable) inputStreamB);
                throw th;
            }
        }
        kt.a((Closeable) inputStreamB);
    }

    public static boolean b(mv mvVar, String str) {
        File file = new File(str, ep.f30794a);
        String strA = mvVar.a(er.f30839t);
        if (!file.exists() && TextUtils.isEmpty(strA)) {
            return true;
        }
        try {
            if (TextUtils.equals(lh.a(file), strA)) {
                return true;
            }
            file.delete();
            mvVar.a();
            return false;
        } catch (FileNotFoundException unused) {
            mvVar.a();
            return false;
        }
    }

    private static void b(String str) {
        if (str == null || str.trim().length() == 0) {
            return;
        }
        String str2 = File.separator;
        if (!str.endsWith(str2)) {
            str = str + str2;
        }
        f31900d = str;
    }

    public static String b() {
        return f31900d;
    }

    public static void a(mv mvVar, String str) throws NoSuchAlgorithmException, IOException {
        if (b(mvVar, str)) {
            c(mvVar, str);
            d(mvVar, str);
        }
    }

    private static boolean a(Context context, mv mvVar, String str, String str2, boolean z16) throws IOException {
        String str3;
        InputStream inputStreamB;
        if (mvVar != null && !(mvVar instanceof mx)) {
            String str4 = ep.f30802i;
            InputStream inputStream = null;
            if (str2.startsWith(ep.f30802i)) {
                str3 = er.f30820a;
            } else {
                str4 = ep.f30803j;
                if (str2.startsWith(ep.f30803j)) {
                    str3 = er.f30823d;
                } else {
                    str4 = "poi_icon";
                    if (str2.startsWith("poi_icon")) {
                        str3 = er.f30822c;
                    } else {
                        str3 = null;
                        str4 = null;
                    }
                }
            }
            if (str4 == null) {
                return false;
            }
            int iB = mvVar.b(str3);
            String str5 = str + f31901e;
            try {
                if (z16) {
                    inputStreamB = b(context, str5);
                } else {
                    inputStreamB = kt.b(str5);
                }
                inputStream = inputStreamB;
                if (inputStream == null) {
                    return false;
                }
                byte[] bArrB = kt.b(inputStream);
                if (bArrB == null) {
                    return false;
                }
                int iOptInt = new JSONObject(new String(bArrB)).optInt(str4, -1);
                if (iOptInt == -1) {
                    return false;
                }
                if (iOptInt <= iB) {
                    return false;
                }
                mvVar.a(new String[]{str3});
                kt.a((Closeable) inputStream);
                return true;
            } catch (Exception unused) {
            } finally {
                kt.a((Closeable) inputStream);
            }
        }
        return false;
    }

    private static void a(String str) {
        if (str == null || str.trim().length() == 0) {
            return;
        }
        String str2 = File.separator;
        if (!str.endsWith(str2)) {
            str = str + str2;
        }
        f31899c = str;
    }

    public static String a() {
        return f31899c;
    }

    public static void a(TencentMapOptions tencentMapOptions) {
        String customLocalPath;
        if (tencentMapOptions != null) {
            if (tencentMapOptions.getCustomAssetsPath() != null) {
                String customAssetsPath = tencentMapOptions.getCustomAssetsPath();
                if (customAssetsPath == null || customAssetsPath.trim().length() == 0) {
                    return;
                }
                String str = File.separator;
                if (!customAssetsPath.endsWith(str)) {
                    customAssetsPath = customAssetsPath + str;
                }
                f31899c = customAssetsPath;
                return;
            }
            if (tencentMapOptions.getCustomLocalPath() == null || (customLocalPath = tencentMapOptions.getCustomLocalPath()) == null || customLocalPath.trim().length() == 0) {
                return;
            }
            String str2 = File.separator;
            if (!customLocalPath.endsWith(str2)) {
                customLocalPath = customLocalPath + str2;
            }
            f31900d = customLocalPath;
        }
    }

    public static final InputStream a(Context context, String str) {
        return b(context, hn.f31243d + str);
    }
}
