package com.unionpay;

import android.content.Context;
import android.os.Bundle;
import com.unionpay.utils.UPUtils;
import java.security.SecureRandom;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static String f204664a = "";

    /* renamed from: b, reason: collision with root package name */
    public static String f204665b = null;

    /* renamed from: c, reason: collision with root package name */
    public static String f204666c = null;

    /* renamed from: d, reason: collision with root package name */
    public static String f204667d = "";

    /* renamed from: e, reason: collision with root package name */
    public static int f204668e;

    /* renamed from: f, reason: collision with root package name */
    public static wg5.c f204669f;

    /* renamed from: g, reason: collision with root package name */
    public static JSONArray f204670g;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bf A[Catch: Exception -> 0x0148, TryCatch #2 {Exception -> 0x0148, blocks: (B:17:0x0062, B:21:0x007b, B:23:0x0089, B:25:0x008f, B:27:0x009a, B:29:0x00bf, B:31:0x00c5, B:33:0x00d2, B:35:0x00dc, B:37:0x00e4, B:41:0x00fa, B:47:0x011f, B:58:0x0145), top: B:79:0x0062 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d2 A[Catch: Exception -> 0x0148, TryCatch #2 {Exception -> 0x0148, blocks: (B:17:0x0062, B:21:0x007b, B:23:0x0089, B:25:0x008f, B:27:0x009a, B:29:0x00bf, B:31:0x00c5, B:33:0x00d2, B:35:0x00dc, B:37:0x00e4, B:41:0x00fa, B:47:0x011f, B:58:0x0145), top: B:79:0x0062 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0128 A[Catch: Exception -> 0x0132, TRY_LEAVE, TryCatch #5 {Exception -> 0x0132, blocks: (B:48:0x0124, B:50:0x0128), top: B:85:0x0124 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015e A[Catch: Exception -> 0x0185, TryCatch #3 {Exception -> 0x0185, blocks: (B:3:0x0007, B:5:0x0023, B:16:0x005f, B:59:0x0148, B:61:0x015e, B:62:0x016f, B:64:0x0175, B:65:0x017a, B:67:0x0180), top: B:81:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0175 A[Catch: Exception -> 0x0185, TryCatch #3 {Exception -> 0x0185, blocks: (B:3:0x0007, B:5:0x0023, B:16:0x005f, B:59:0x0148, B:61:0x015e, B:62:0x016f, B:64:0x0175, B:65:0x017a, B:67:0x0180), top: B:81:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0180 A[Catch: Exception -> 0x0185, TRY_LEAVE, TryCatch #3 {Exception -> 0x0185, blocks: (B:3:0x0007, B:5:0x0023, B:16:0x005f, B:59:0x0148, B:61:0x015e, B:62:0x016f, B:64:0x0175, B:65:0x017a, B:67:0x0180), top: B:81:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(android.content.Context r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unionpay.a.a(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    public static JSONArray b(JSONArray jSONArray, String str) {
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; jSONArray != null && i16 < jSONArray.length(); i16++) {
            arrayList.add(jSONArray.optJSONObject(i16));
        }
        Collections.sort(arrayList, new e(str));
        JSONArray jSONArray2 = new JSONArray();
        for (int i17 = 0; i17 < arrayList.size(); i17++) {
            jSONArray2.put((JSONObject) arrayList.get(i17));
        }
        return jSONArray2;
    }

    public static void c(String str, Bundle bundle, String str2) {
        if (str == null || str.trim().length() <= 0) {
            return;
        }
        if (str.trim().charAt(0) != '<') {
            bundle.putString("ex_mode", str2);
        } else if (str2 == null || !str2.trim().equalsIgnoreCase("00")) {
            bundle.putBoolean("UseTestMode", true);
        } else {
            bundle.putBoolean("UseTestMode", false);
        }
    }

    public static void d(Context context, String str, String str2) {
        String strForScanUrl = UPUtils.forScanUrl(xg5.b.a(str));
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(new DecimalFormat("0000000").format(new SecureRandom().nextInt(10000000)));
        stringBuffer.append(new SimpleDateFormat("yyyyMMddHHmmss").format(new Date(System.currentTimeMillis())));
        String string = stringBuffer.toString();
        wg5.c cVar = new wg5.c(strForScanUrl);
        String strA = a(context, str, null, null, string, str2);
        if (strA != null) {
            strA.getBytes();
            cVar.f391941b = strA;
        }
        Executors.newSingleThreadExecutor().execute(new d(cVar, context, str, string));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0188 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x011b A[Catch: Exception -> 0x018f, TryCatch #3 {Exception -> 0x018f, blocks: (B:26:0x00cf, B:27:0x00d5, B:29:0x00db, B:31:0x00e3, B:35:0x00f8, B:44:0x010e, B:45:0x0115, B:47:0x011b, B:49:0x0123, B:51:0x0127, B:74:0x0183, B:42:0x0108, B:40:0x0103), top: B:90:0x00cf, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0183 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean e(android.content.Context r14) throws org.json.JSONException, android.content.pm.PackageManager.NameNotFoundException {
        /*
            Method dump skipped, instructions count: 403
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unionpay.a.e(android.content.Context):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0341 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0258  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int f(android.content.Context r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27) throws org.json.JSONException, android.content.pm.PackageManager.NameNotFoundException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 904
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unionpay.a.f(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String):int");
    }
}
