package com.tencent.xweb;

import android.content.ContentProvider;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import gg5.w3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class XWebCoreContentProvider extends ContentProvider {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f204190d = {"com.tencent.mm"};

    /* renamed from: e, reason: collision with root package name */
    public static final AtomicBoolean f204191e = new AtomicBoolean(false);

    /* renamed from: f, reason: collision with root package name */
    public static final AtomicLong f204192f = new AtomicLong(0);

    public static Uri a(String str, String str2, int i16, int i17, String str3) {
        if (str2.isEmpty()) {
            str2 = " ";
        }
        if (i16 != 2) {
            return Uri.parse("content://" + str + ".sdk.xweb.XWebCoreProvider/" + str2 + "/" + i16);
        }
        return Uri.parse("content://" + str + ".sdk.xweb.XWebCoreProvider/" + str2 + "/" + i16 + "/" + i17 + "/" + str3);
    }

    public static void b(Context context, y1 y1Var) {
        if (y1Var == null) {
            return;
        }
        String str = y1Var.f204630a + "," + (y1Var.f204631b.length() > 100 ? y1Var.f204631b.substring(0, 99) : y1Var.f204631b) + "," + y1Var.f204632c.f204640a + "," + (y1Var.f204632c.f204641b.length() > 100 ? y1Var.f204632c.f204641b.substring(0, 99) : y1Var.f204632c.f204641b) + "," + y1Var.f204632c.f204642c + "," + (y1Var.f204632c.f204643d.length() > 100 ? y1Var.f204632c.f204643d.substring(0, 99) : y1Var.f204632c.f204643d) + ",20250904," + XWalkEnvironment.d();
        if (context != null && !"com.tencent.mm".equals(y1Var.f204631b)) {
            w3.b("XWebCoreContentProvider", "doReport need post to mm " + str);
            ContentResolver contentResolver = context.getContentResolver();
            if (contentResolver == null) {
                w3.c("XWebCoreContentProvider", "doReport content resolver is null");
                return;
            }
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(String.valueOf(15625), str);
                contentResolver.insert(a("com.tencent.mm", y1Var.f204631b, 3, 0, ""), contentValues);
                return;
            } catch (Throwable unused) {
                w3.b("XWebCoreContentProvider", "doReport error post to mm");
                return;
            }
        }
        if (gg5.t0.f247072c != null) {
            w3.b("XWebCoreContentProvider", "doReport " + str);
            gg5.t0.t(15625, str);
            return;
        }
        w3.b("XWebCoreContentProvider", "doReport reporter not init, cache " + str);
        x1 x1Var = new x1();
        x1Var.f204609a = 15625;
        x1Var.f204610b = str;
        synchronized (w1.f204607b) {
            ((ArrayList) w1.f204606a).add(x1Var);
        }
    }

    public static boolean c(String str) {
        if (str != null && !str.isEmpty()) {
            return f204190d[0].equals(str);
        }
        w3.c("XWebCoreContentProvider", "isProvider, packageName is null or empty");
        return false;
    }

    public static void d() {
        w3.f("XWebCoreContentProvider", "onXWebInitFinished");
        List list = w1.f204606a;
        w3.f("XWebCoreContentProvider", "CachedInfoMgr process cached info");
        synchronized (w1.f204607b) {
            Iterator it = ((ArrayList) w1.f204606a).iterator();
            while (it.hasNext()) {
                x1 x1Var = (x1) it.next();
                gg5.t0.t(x1Var.f204609a, x1Var.f204610b);
            }
            ((ArrayList) w1.f204606a).clear();
        }
        f204191e.set(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.xweb.z1 e(android.net.Uri r9) {
        /*
            com.tencent.xweb.z1 r0 = new com.tencent.xweb.z1
            r0.<init>()
            r1 = -1
            r0.f204640a = r1
            java.lang.String r2 = r9.toString()
            int r3 = r2.length()
            r4 = 1000(0x3e8, float:1.401E-42)
            java.lang.String r5 = "XWebCoreContentProvider"
            if (r3 <= r4) goto L1d
            java.lang.String r9 = "parseUri exceed max length"
            gg5.w3.b(r5, r9)
            return r0
        L1d:
            java.lang.String r3 = "parseUri "
            java.lang.String r2 = r3.concat(r2)
            gg5.w3.b(r5, r2)
            java.util.List r9 = r9.getPathSegments()
            if (r9 == 0) goto Lec
            int r2 = r9.size()
            r3 = 2
            if (r2 >= r3) goto L36
            goto Lec
        L36:
            r2 = 0
            java.lang.Object r2 = r9.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto Le5
            boolean r4 = r2.isEmpty()
            if (r4 == 0) goto L47
            goto Le5
        L47:
            r0.f204641b = r2
            r2 = 1
            java.lang.Object r4 = r9.get(r2)     // Catch: java.lang.Throwable -> Ldd
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> Ldd
            int r4 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.Throwable -> Ldd
            java.lang.String r6 = "parseUri result: "
            if (r4 == r2) goto Lbe
            r2 = 3
            if (r4 != r2) goto L5d
            goto Lbe
        L5d:
            if (r4 != r3) goto Lb7
            int r7 = r9.size()
            r8 = 4
            if (r7 != r8) goto L7f
            java.lang.Object r2 = r9.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r9 = r9.get(r3)     // Catch: java.lang.Throwable -> L77
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Throwable -> L77
            int r9 = java.lang.Integer.parseInt(r9)     // Catch: java.lang.Throwable -> L77
            goto L82
        L77:
            r9 = move-exception
            java.lang.String r3 = "parseUri error parse targetVersion, error"
            gg5.w3.d(r5, r3, r9)
            goto L81
        L7f:
            java.lang.String r2 = ""
        L81:
            r9 = r1
        L82:
            if (r9 == r1) goto Lb0
            if (r2 == 0) goto Lb0
            boolean r1 = r2.isEmpty()
            if (r1 != 0) goto Lb0
            r0.f204640a = r4
            r0.f204642c = r9
            r0.f204643d = r2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r6)
            r1.append(r4)
            java.lang.String r3 = " "
            r1.append(r3)
            r1.append(r9)
            r1.append(r3)
            r1.append(r2)
            java.lang.String r9 = r1.toString()
            gg5.w3.b(r5, r9)
            goto Lb6
        Lb0:
            java.lang.String r9 = "parseUri wrong params on get file"
            gg5.w3.b(r5, r9)
        Lb6:
            return r0
        Lb7:
            java.lang.String r9 = "parseUri invalid opType"
            gg5.w3.b(r5, r9)
            return r0
        Lbe:
            int r9 = r9.size()
            if (r9 != r3) goto Ld6
            r0.f204640a = r4
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r6)
            r9.append(r4)
            java.lang.String r9 = r9.toString()
            gg5.w3.b(r5, r9)
            goto Ldc
        Ld6:
            java.lang.String r9 = "parseUri wrong params on test or report"
            gg5.w3.b(r5, r9)
        Ldc:
            return r0
        Ldd:
            r9 = move-exception
            java.lang.String r1 = "parseUri error parse opType, error"
            gg5.w3.d(r5, r1, r9)
            return r0
        Le5:
            java.lang.String r9 = "parseUri callerName invalid"
            gg5.w3.b(r5, r9)
            return r0
        Lec:
            java.lang.String r9 = "parseUri strList invalid"
            gg5.w3.b(r5, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.xweb.XWebCoreContentProvider.e(android.net.Uri):com.tencent.xweb.z1");
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        f204192f.set(System.currentTimeMillis());
        if (contentValues == null || contentValues.size() == 0) {
            w3.b("XWebCoreContentProvider", "insert values is null or empty");
            return null;
        }
        if (e(uri).f204640a != 3) {
            w3.b("XWebCoreContentProvider", "insert wrong opType");
            return null;
        }
        Context context = getContext();
        if (context == null) {
            w3.c("XWebCoreContentProvider", "insert context is null");
            return null;
        }
        if (!"com.tencent.mm".equals(context.getPackageName())) {
            w3.c("XWebCoreContentProvider", "insert current not mm, return");
            return null;
        }
        w3.b("XWebCoreContentProvider", "insert start report");
        for (Map.Entry<String, Object> entry : contentValues.valueSet()) {
            try {
                int i16 = Integer.parseInt(entry.getKey());
                String str = (String) entry.getValue();
                if ((i16 == 15625 || i16 == 15626) && str != null && !str.isEmpty()) {
                    if (gg5.t0.f247072c != null) {
                        w3.b("XWebCoreContentProvider", "insert report " + i16 + " " + str);
                        gg5.t0.t(i16, str);
                    } else {
                        w3.b("XWebCoreContentProvider", "insert reporter not init, cache " + i16 + " " + str);
                        x1 x1Var = new x1();
                        x1Var.f204609a = i16;
                        x1Var.f204610b = str;
                        synchronized (w1.f204607b) {
                            ((ArrayList) w1.f204606a).add(x1Var);
                        }
                    }
                }
            } catch (Throwable th6) {
                w3.d("XWebCoreContentProvider", "insert parse error", th6);
            }
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01f7  */
    @Override // android.content.ContentProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.os.ParcelFileDescriptor openFile(android.net.Uri r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 693
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.xweb.XWebCoreContentProvider.openFile(android.net.Uri, java.lang.String):android.os.ParcelFileDescriptor");
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
