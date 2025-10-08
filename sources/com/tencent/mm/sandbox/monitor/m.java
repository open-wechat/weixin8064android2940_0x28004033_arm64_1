package com.tencent.mm.sandbox.monitor;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.tencent.mm.app.h4;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.z2;
import java.io.File;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import rd5.t0;
import rj.y;
import tq4.lf;

/* loaded from: classes11.dex */
public abstract class m {

    /* renamed from: a */
    public static final String f181820a = z2.f184811a + "crash/";

    public static boolean a(String str, byte[] bArr) {
        final Map mapC;
        m2.j("MicroMsg.MMBugReporter", "post url = %s, data.length = %s", str, Integer.valueOf(bArr.length));
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Content-Type", "binary/octet-stream");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setFixedLengthStreamingMode(bArr.length);
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                outputStream.write(bArr);
                outputStream.flush();
                outputStream.close();
                int responseCode = httpURLConnection.getResponseCode();
                m2.j("MicroMsg.MMBugReporter", "post url responseCode = %d", Integer.valueOf(responseCode));
                String strD = responseCode == 200 ? x8.d(httpURLConnection.getInputStream()) : x8.d(httpURLConnection.getErrorStream());
                m2.j("MicroMsg.MMBugReporter", "post url returnConnection = %s", strD);
                if (!strD.isEmpty() && (mapC = da.c(strD, "Response", null)) != null && "-1000".equalsIgnoreCase((String) mapC.get(".Response.retCode")) && mapC.get(".Response.url") != null) {
                    ((t0) t0.f344539d).j(new Runnable() { // from class: com.tencent.mm.sandbox.monitor.m$$b
                        @Override // java.lang.Runnable
                        public final void run() {
                            Intent className = new Intent().setClassName(a3.f181960a, "com.tencent.mm.sandbox.updater.AppUpdaterUI");
                            className.addFlags(268435456);
                            Map map = mapC;
                            className.putExtra("intent_extra_desc", (String) map.get(".Response.desc"));
                            className.putExtra("intent_update_type", 999);
                            className.putExtra("intent_extra_download_url", new String[]{(String) map.get(".Response.url")});
                            Context context = a3.f181960a;
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(className);
                            Collections.reverse(arrayList);
                            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/sandbox/monitor/MMBugReporter", "lambda$post$2", "(Ljava/util/Map;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            context.startActivity((Intent) arrayList.get(0));
                            ie0.a.f(context, "com/tencent/mm/sandbox/monitor/MMBugReporter", "lambda$post$2", "(Ljava/util/Map;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        }
                    }, 500L);
                }
                h4.a(35);
                m2.j("MicroMsg.MMBugReporter", "post url responseCode = %d returnConnection = %s", Integer.valueOf(responseCode), strD);
                return responseCode == 200;
            } finally {
            }
        } catch (Throwable th6) {
            h4.a(36);
            m2.n("MicroMsg.MMBugReporter", th6, "error type: %s, msg: %s", th6.getClass().getSimpleName(), th6.getMessage());
            return false;
        }
    }

    public static void b(String str, ErrLog$Error errLog$Error) throws Throwable {
        File file = new File(str);
        if (file.exists()) {
            m2.j("MicroMsg.MMBugReporter", "saveCrashFile file exists " + file.getAbsolutePath(), null);
        }
        o.a(str, (errLog$Error.toString() + "\n").getBytes());
    }

    public static int c(String str, String str2, String str3) throws Throwable {
        if (o.e(str3) < 5242880) {
            h4.a(28);
        } else {
            h4.a(29);
        }
        m2.j("MicroMsg.MMBugReporter", "uploadCrashFile %s", str3);
        byte[] bArrF = o.f(str3, 0, -1);
        if (x8.M0(bArrF)) {
            return -1;
        }
        int length = bArrF.length;
        String lowerCase = rj.k.g(String.format(Locale.ENGLISH, "weixin#$()%d%d", Integer.valueOf(lf.f366626g), Integer.valueOf(length)).getBytes()).toLowerCase();
        byte[] bArrA = y.a(bArrF);
        PByteArray pByteArray = new PByteArray();
        rj.d.b(pByteArray, bArrA, lowerCase.getBytes());
        ((t0) t0.f344539d).g(new n(length, lowerCase, str2, str, pByteArray));
        o.b(str3);
        h4.a(30);
        m2.j("MicroMsg.MMBugReporter", "upload & delete file %s", str3);
        return 1;
    }

    public static void d(Intent intent, String str) {
        h4.a(15);
        if (intent == null || x8.K0(str)) {
            return;
        }
        File file = new File(f181820a);
        if (!file.exists()) {
            file.mkdir();
        }
        try {
            String stringExtra = intent.getStringExtra("tag");
            if (stringExtra == null) {
                stringExtra = "exception";
            }
            String str2 = stringExtra;
            String stringExtra2 = intent.getStringExtra("exceptionMsg");
            String stringExtra3 = intent.getStringExtra("userName");
            boolean booleanExtra = intent.getBooleanExtra("exceptionWriteSdcard", true);
            if (x8.K0(stringExtra2)) {
                return;
            }
            String strEncodeToString = Base64.encodeToString(y.a(new String(Base64.decode(stringExtra2, 2)).getBytes()), 2);
            o.a(str, (new ErrLog$Error(stringExtra3, str2, x8.i1(), "json_" + strEncodeToString, booleanExtra).toString() + "\n").getBytes());
            m2.j("MicroMsg.MMBugReporter", "write crashPreventPath:[%s]", str);
            a.a();
            h4.a(16);
        } catch (Exception e16) {
            m2.n("MicroMsg.MMBugReporter", e16, "", new Object[0]);
        }
    }
}
