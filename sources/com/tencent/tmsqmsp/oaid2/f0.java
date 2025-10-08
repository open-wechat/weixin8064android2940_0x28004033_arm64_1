package com.tencent.tmsqmsp.oaid2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;

/* loaded from: classes14.dex */
public class f0 {

    /* renamed from: g, reason: collision with root package name */
    public static volatile f0 f202198g;

    /* renamed from: e, reason: collision with root package name */
    public Boolean f202203e;

    /* renamed from: f, reason: collision with root package name */
    public BroadcastReceiver f202204f;

    /* renamed from: a, reason: collision with root package name */
    public e0 f202199a = new e0("udid");

    /* renamed from: b, reason: collision with root package name */
    public e0 f202200b = new e0("oaid");

    /* renamed from: d, reason: collision with root package name */
    public e0 f202202d = new e0("vaid");

    /* renamed from: c, reason: collision with root package name */
    public e0 f202201c = new e0("aaid");

    public static h0 a(Cursor cursor) {
        h0 h0Var = new h0(null, 0);
        if (cursor == null) {
            b("parseValue fail, cursor is null.");
        } else if (cursor.isClosed()) {
            b("parseValue fail, cursor is closed.");
        } else {
            cursor.moveToFirst();
            int columnIndex = cursor.getColumnIndex("value");
            if (columnIndex >= 0) {
                h0Var.f202209c = cursor.getString(columnIndex);
            } else {
                b("parseValue fail, index < 0.");
            }
            int columnIndex2 = cursor.getColumnIndex("code");
            if (columnIndex2 >= 0) {
                h0Var.f202207a = cursor.getInt(columnIndex2);
            } else {
                b("parseCode fail, index < 0.");
            }
            int columnIndex3 = cursor.getColumnIndex("expired");
            if (columnIndex3 >= 0) {
                h0Var.f202208b = cursor.getLong(columnIndex3);
            } else {
                b("parseExpired fail, index < 0.");
            }
        }
        return h0Var;
    }

    public static void b(String str) {
        t0.c("MzOpenIdManager ".concat(String.valueOf(str)));
    }

    public final String a(Context context, e0 e0Var) throws Throwable {
        Cursor cursorQuery;
        Cursor cursor = null;
        if (e0Var != null) {
            if (!e0Var.a()) {
                b("queryId : " + e0Var.f202191c);
                try {
                    cursorQuery = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{e0Var.f202191c}, null);
                } catch (Exception unused) {
                    cursorQuery = null;
                } catch (Throwable th6) {
                    th = th6;
                }
                try {
                    if (cursorQuery == null) {
                        try {
                            a(context, false);
                            b("forceQuery isSupported : " + a(context, true));
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return null;
                        } catch (Exception unused2) {
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return null;
                        }
                    }
                    try {
                        h0 h0VarA = a(cursorQuery);
                        String str = h0VarA.f202209c;
                        try {
                            e0Var.a(str);
                            e0Var.a(h0VarA.f202208b);
                            e0Var.a(h0VarA.f202207a);
                            b(e0Var.f202191c + " errorCode : " + e0Var.f202189a);
                            if (h0VarA.f202207a == 1000) {
                                cursorQuery.close();
                                return str;
                            }
                            a(context);
                            if (a(context, false)) {
                                cursorQuery.close();
                                return str;
                            }
                            b("not support, forceQuery isSupported: " + a(context, true));
                            cursorQuery.close();
                            return str;
                        } catch (Exception unused3) {
                            cursorQuery.close();
                            return null;
                        }
                    } catch (Exception unused4) {
                        cursorQuery.close();
                        return null;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            return e0Var.f202192d;
        }
        return null;
    }

    public e0 a(String str) {
        if ("oaid".equals(str)) {
            return this.f202200b;
        }
        if ("vaid".equals(str)) {
            return this.f202202d;
        }
        if ("aaid".equals(str)) {
            return this.f202201c;
        }
        if ("udid".equals(str)) {
            return this.f202199a;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0085 A[PHI: r1
  0x0085: PHI (r1v6 android.database.Cursor) = (r1v4 android.database.Cursor), (r1v7 android.database.Cursor) binds: [B:33:0x0082, B:27:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(android.content.Context r9, boolean r10) {
        /*
            r8 = this;
            java.lang.Boolean r0 = r8.f202203e
            if (r0 == 0) goto Lc
            if (r10 != 0) goto Lc
            boolean r9 = r0.booleanValue()
            goto L89
        Lc:
            r10 = 1
            r0 = 0
            if (r9 != 0) goto L12
        L10:
            r2 = r0
            goto L24
        L12:
            android.content.pm.PackageManager r1 = r9.getPackageManager()
            if (r1 != 0) goto L1a
            r2 = r0
            goto L1b
        L1a:
            r2 = r10
        L1b:
            java.lang.String r3 = "com.meizu.flyme.openidsdk"
            android.content.pm.ProviderInfo r1 = r1.resolveContentProvider(r3, r0)
            if (r1 != 0) goto L24
            goto L10
        L24:
            if (r2 != 0) goto L31
            java.lang.String r9 = "is not Supported, for isLegalProvider : false"
            b(r9)
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            r8.f202203e = r9
        L2f:
            r9 = r0
            goto L89
        L31:
            java.lang.String r1 = "content://com.meizu.flyme.openidsdk/"
            android.net.Uri r3 = android.net.Uri.parse(r1)
            r1 = 0
            android.content.ContentResolver r2 = r9.getContentResolver()     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> L82
            r4 = 0
            r5 = 0
            java.lang.String[] r6 = new java.lang.String[r10]     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> L82
            java.lang.String r9 = "supported"
            r6[r0] = r9     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> L82
            r7 = 0
            android.database.Cursor r1 = r2.query(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> L82
            if (r1 != 0) goto L4f
            java.lang.Boolean r9 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> L82
            r8.f202203e = r9     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> L82
        L4f:
            com.tencent.tmsqmsp.oaid2.h0 r9 = a(r1)     // Catch: java.lang.Exception -> L78 java.lang.Throwable -> L7b
            java.lang.String r9 = r9.f202209c     // Catch: java.lang.Exception -> L78 java.lang.Throwable -> L7b
            java.lang.String r10 = "querySupport, result : "
            java.lang.String r2 = java.lang.String.valueOf(r9)     // Catch: java.lang.Exception -> L78 java.lang.Throwable -> L7b
            java.lang.String r10 = r10.concat(r2)     // Catch: java.lang.Exception -> L78 java.lang.Throwable -> L7b
            b(r10)     // Catch: java.lang.Exception -> L78 java.lang.Throwable -> L7b
            java.lang.String r10 = "0"
            boolean r9 = r10.equals(r9)     // Catch: java.lang.Exception -> L78 java.lang.Throwable -> L7b
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)     // Catch: java.lang.Exception -> L78 java.lang.Throwable -> L7b
            r8.f202203e = r9     // Catch: java.lang.Exception -> L78 java.lang.Throwable -> L7b
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Exception -> L78 java.lang.Throwable -> L7b
            if (r1 == 0) goto L77
            r1.close()
        L77:
            return r9
        L78:
            if (r1 == 0) goto L2f
            goto L85
        L7b:
            r9 = move-exception
            if (r1 == 0) goto L81
            r1.close()
        L81:
            throw r9
        L82:
            if (r1 != 0) goto L85
            goto L2f
        L85:
            r1.close()
            goto L2f
        L89:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tmsqmsp.oaid2.f0.a(android.content.Context, boolean):boolean");
    }

    public final void a(Context context) {
        synchronized (this) {
            if (this.f202204f == null) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("com.meizu.flyme.openid.ACTION_OPEN_ID_CHANGE");
                d0 d0Var = new d0();
                this.f202204f = d0Var;
                if (Build.VERSION.SDK_INT < 33) {
                    context.registerReceiver(d0Var, intentFilter, "com.meizu.flyme.openid.permission.OPEN_ID_CHANGE", null);
                } else {
                    context.registerReceiver(d0Var, intentFilter, "com.meizu.flyme.openid.permission.OPEN_ID_CHANGE", null, 2);
                }
            }
        }
    }

    public static final f0 a() {
        if (f202198g == null) {
            synchronized (f0.class) {
                f202198g = new f0();
            }
        }
        return f202198g;
    }
}
