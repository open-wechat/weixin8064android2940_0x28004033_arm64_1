package com.tencent.mm.sandbox.monitor;

import android.content.Intent;
import android.os.Build;
import android.os.Parcel;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.app.MMBugReportContents;
import com.tencent.mm.app.h4;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.z2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import rd5.t0;
import rj.v;
import rj.y;
import tq4.lf;
import vn.w0;

/* loaded from: classes11.dex */
public abstract class f {

    /* renamed from: a */
    public static final HashMap f181809a;

    static {
        HashMap map = new HashMap(16);
        f181809a = map;
        map.put("exception", 10001);
        map.put(MMBugReportContents.f50574c, 10002);
        map.put("handler", Integer.valueOf(CodecError.CONFIG_SURFACE_NULL));
        map.put("sql", Integer.valueOf(CodecError.CONFIG_SURFACE_NOT_VALID));
        map.put("permission", 10005);
        map.put("main_thread_watch", 10006);
        map.put("app_exit_info", Integer.valueOf(CdnLogic.kMediaTypeFavoriteBigFile));
    }

    public static boolean a(String str, byte[] bArr) throws IllegalStateException, IOException {
        Map mapC;
        m2.e("MicroMsg.CrashUpload", "doPost : url = " + str + ", data.length = " + bArr.length, null);
        DefaultHttpClient defaultHttpClient = new DefaultHttpClient();
        HttpPost httpPost = new HttpPost(str);
        try {
            ByteArrayEntity byteArrayEntity = new ByteArrayEntity(bArr);
            byteArrayEntity.setContentType("binary/octet-stream");
            httpPost.setEntity(byteArrayEntity);
            HttpResponse httpResponseExecute = defaultHttpClient.execute(httpPost);
            InputStream content = httpResponseExecute.getEntity().getContent();
            int statusCode = httpResponseExecute.getStatusLine().getStatusCode();
            String strD = x8.d(content);
            if (strD != null && strD.length() > 0 && (mapC = da.c(strD, "Response", null)) != null && "-1000".equalsIgnoreCase((String) mapC.get(".Response.retCode")) && mapC.get(".Response.url") != null) {
                ((t0) t0.f344539d).j(new e(mapC), 500L);
            }
            h4.a(35);
            m2.j("MicroMsg.CrashUpload", "doPost: responseCode %d returnConnection = %s", Integer.valueOf(statusCode), strD);
            return statusCode == 200;
        } catch (Exception e16) {
            h4.a(36);
            m2.n("MicroMsg.CrashUpload", e16, "", new Object[0]);
            m2.e("MicroMsg.CrashUpload", "doPost e type: %s, msg: %s", e16.getClass().getSimpleName(), e16.getMessage());
            return false;
        }
    }

    public static int b(String str, String str2, boolean z16) {
        String str3;
        StringBuilder sb6 = new StringBuilder();
        String str4 = z2.f184811a;
        sb6.append(str4);
        sb6.append("crash/");
        sb6.append(str);
        sb6.append(".");
        sb6.append(str2);
        sb6.append(".crashini");
        String string = sb6.toString();
        x8.r1(ht4.a.b(string, "count"));
        x8.r1(ht4.a.b(string, "lasttime"));
        System.currentTimeMillis();
        if (z16) {
            str3 = str4 + "crash/" + str + "." + str2 + ".preventcrashlog";
        } else {
            str3 = str4 + "crash/" + str + "." + str2 + ".crashlog";
        }
        if (o.e(str3) < 5242880) {
            h4.a(28);
            byte[] bArrF = o.f(str3, 0, -1);
            if (!x8.M0(bArrF)) {
                int length = bArrF.length;
                String lowerCase = rj.k.g(String.format("weixin#$()%d%d", Integer.valueOf(lf.f366626g), Integer.valueOf(length)).getBytes()).toLowerCase();
                byte[] bArrA = y.a(bArrF);
                PByteArray pByteArray = new PByteArray();
                rj.d.b(pByteArray, bArrA, lowerCase.getBytes());
                ((t0) t0.f344539d).g(new d(length, lowerCase, str2, str, pByteArray));
            }
        } else {
            h4.a(29);
        }
        o.b(str3);
        h4.a(30);
        new ht4.a(string).d("count", String.valueOf(0));
        new ht4.a(string).d("lasttime", String.valueOf(System.currentTimeMillis()));
        return 1;
    }

    public static void c(String str, ErrLog$Error errLog$Error) throws Throwable {
        if (!new File(str).exists()) {
            int i16 = a3.f181960a.getSharedPreferences("system_config_prefs", 0).getInt("default_uin", 0);
            StringBuilder sb6 = new StringBuilder();
            if (i16 == 0) {
                String strG = w0.g(false);
                if (x8.K0(strG)) {
                    int iHashCode = (Build.DEVICE + Build.FINGERPRINT + Build.MANUFACTURER + w0.m()).hashCode();
                    StringBuilder sb7 = new StringBuilder("uin[");
                    sb7.append(iHashCode);
                    sb7.append("] ");
                    sb6.append(sb7.toString());
                } else {
                    sb6.append("uin[" + strG + "] ");
                }
            } else {
                sb6.append("uin[" + v.a(i16) + "] ");
            }
            sb6.append(m2.h());
            sb6.append(" BRAND:[" + Build.BRAND + "] ");
            String[] strArrF = w0.f();
            if (strArrF.length > 0) {
                sb6.append("c1[" + strArrF[0] + "] ");
            }
            if (strArrF.length > 1) {
                sb6.append("c2[" + strArrF[1] + "] ");
            }
            sb6.append("\n");
            o.a(str, sb6.toString().getBytes());
        }
        if (o.e(str) > 10485760) {
            o.b(str);
        }
        o.a(str, (errLog$Error.toString() + "\n").getBytes());
    }

    public static int d(String str, String str2, ErrLog$Error errLog$Error, String str3, String str4, boolean z16) throws Throwable {
        if (errLog$Error == null || x8.K0(errLog$Error.toString())) {
            return -1;
        }
        StringBuilder sb6 = new StringBuilder();
        String str5 = z2.f184811a;
        sb6.append(str5);
        sb6.append("crash/");
        File file = new File(sb6.toString());
        if (!file.exists()) {
            file.mkdir();
        }
        String str6 = str5 + "crash/" + str + "." + str2 + ".crashini";
        new ht4.a(str6).d("count", String.valueOf(x8.r1(ht4.a.b(str6, "count")) + 1));
        if (x8.r1(ht4.a.b(str6, "lasttime")) == 0) {
            new ht4.a(str6).d("lasttime", String.valueOf(System.currentTimeMillis()));
        }
        String str7 = z16 ? str5 + "crash/" + str + "." + str2 + ".preventcrashlog" : str5 + "crash/" + str + "." + str2 + ".crashlog";
        errLog$Error.toString().getClass();
        if (errLog$Error.f181796i) {
            File file2 = new File(vj0.b.a());
            if (!file2.exists()) {
                file2.mkdirs();
            }
            File[] fileArrListFiles = file2.listFiles();
            if (fileArrListFiles != null) {
                for (File file3 : fileArrListFiles) {
                    long jLastModified = file3.lastModified();
                    boolean z17 = x8.f182599a;
                    if (System.currentTimeMillis() - jLastModified > 604800000) {
                        m2.j("MicroMsg.CrashUpload", "dealWithSdcardCrash del old file: %s", file3.getPath());
                        file3.delete();
                    }
                }
            }
            String str8 = vj0.b.a() + "crash_" + new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date()) + ".txt";
            m2.j("MicroMsg.CrashUpload", "dealWithSdcardCrash %s", str8);
            c(str8, errLog$Error);
        }
        c(str7, errLog$Error);
        if (!x8.K0(str3)) {
            o.b(str3);
        }
        if (str4 != null && str4.endsWith(".fulldmp")) {
            o.b(str4);
            o.b(str4.replace(".fulldmp", ".dmp"));
            m2.j("MicroMsg.CrashUpload", "delete jniFullDump ".concat(str4), null);
        }
        b(str, str2, z16);
        return 1;
    }

    public static void e(Intent intent, String str) {
        h4.a(15);
        if (intent == null || x8.K0(str)) {
            return;
        }
        File file = new File(z2.f184811a + "crashprevent/");
        if (!file.exists()) {
            file.mkdir();
        }
        try {
            String stringExtra = intent.getStringExtra("tag");
            if (stringExtra == null) {
                stringExtra = "exception";
            }
            String stringExtra2 = intent.getStringExtra("exceptionMsg");
            String stringExtra3 = intent.getStringExtra("userName");
            boolean booleanExtra = intent.getBooleanExtra("exceptionWriteSdcard", true);
            String stringExtra4 = intent.getStringExtra("exceptionProcess");
            ErrLog$Error errLog$Error = new ErrLog$Error(stringExtra3, stringExtra, x8.i1(), stringExtra2, booleanExtra);
            ErrLog$PreventError errLog$PreventError = new ErrLog$PreventError(stringExtra3, stringExtra, errLog$Error, stringExtra4);
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeParcelable(errLog$PreventError, 0);
            o.a(str, parcelObtain.marshall());
            m2.j("MicroMsg.CrashUpload", "crashPreventPath:[%s] len:[%d]", str, Integer.valueOf(errLog$Error.toString().length()));
            a.a();
            h4.a(16);
        } catch (Exception e16) {
            m2.n("MicroMsg.CrashUpload", e16, "", new Object[0]);
        }
    }
}
