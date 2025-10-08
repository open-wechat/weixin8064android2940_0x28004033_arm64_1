package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.Locale;

/* loaded from: classes6.dex */
public final class j7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Uri f182302d;

    public j7(Uri uri) {
        this.f182302d = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Cursor cursorQuery;
        String str;
        int columnIndex;
        Context context = a3.f181960a;
        int i16 = Build.VERSION.SDK_INT;
        if (i16 < 30 || context.getApplicationInfo().targetSdkVersion < 30) {
            cursorQuery = context.getContentResolver().query(this.f182302d, o7.f182409b, null, null, "date_added DESC limit 1");
        } else {
            Bundle bundle = new Bundle();
            bundle.putInt("android:query-arg-limit", 1);
            bundle.putStringArray("android:query-arg-sort-columns", new String[]{"date_added"});
            bundle.putInt("android:query-arg-sort-direction", 1);
            cursorQuery = context.getContentResolver().query(this.f182302d, o7.f182409b, bundle, null);
        }
        if (cursorQuery == null) {
            m2.j("MicroMsg.ScreenShotUtil", "contentObserver onChange, mediaQuery failed", null);
            return;
        }
        if (!cursorQuery.moveToFirst()) {
            m2.j("MicroMsg.ScreenShotUtil", "contentObserver onChange, mediaQuery empty", null);
            return;
        }
        String string = cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
        long j16 = cursorQuery.getLong(cursorQuery.getColumnIndex("date_added")) * 1000;
        boolean z16 = i16 >= 29 && (columnIndex = cursorQuery.getColumnIndex("is_pending")) >= 0 && cursorQuery.getInt(columnIndex) == 1;
        long jCurrentTimeMillis = System.currentTimeMillis();
        cursorQuery.close();
        m2.j("MicroMsg.ScreenShotUtil", "contentObserver onChange, mediaQuery, path: " + string + ", dateAdded: " + j16 + ", currentTime: " + jCurrentTimeMillis, null);
        wk5.t tVar = o7.f182408a;
        kotlin.jvm.internal.o.d(string);
        try {
            com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(string));
            long j17 = jCurrentTimeMillis - j16;
            if (Math.abs(j17) > 10000 || Math.abs(r6Var.y() - j16) > 5000 || !r6Var.m() || x8.K0(string)) {
                str = "toLowerCase(...)";
            } else {
                String lowerCase = string.toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
                str = "toLowerCase(...)";
                if ((wk5.n0.y(lowerCase, "screenshot", false) || wk5.n0.y(string, "\u622a\u5c4f", false) || wk5.n0.y(string, "\u622a\u56fe", false)) && !kotlin.jvm.internal.o.b(string, o7.f182411d)) {
                    o7.f182411d = string;
                    o7.f182412e.post(new l7(string, j16, z16));
                    return;
                }
            }
            StringBuilder sb6 = new StringBuilder("newFileLimit: ");
            sb6.append(Math.abs(j17) <= 10000);
            m2.j("MicroMsg.ScreenShotUtil", sb6.toString(), null);
            StringBuilder sb7 = new StringBuilder("lastModifiedLimit: ");
            sb7.append(Math.abs(r6Var.y() - j16) <= 5000);
            m2.j("MicroMsg.ScreenShotUtil", sb7.toString(), null);
            m2.j("MicroMsg.ScreenShotUtil", "fileExist: " + r6Var.m(), null);
            m2.j("MicroMsg.ScreenShotUtil", "nullFilePath: " + x8.K0(string), null);
            StringBuilder sb8 = new StringBuilder("containPending: ");
            Locale locale = Locale.ROOT;
            String lowerCase2 = string.toLowerCase(locale);
            String str2 = str;
            kotlin.jvm.internal.o.f(lowerCase2, str2);
            sb8.append(wk5.n0.y(lowerCase2, "pending", false));
            m2.j("MicroMsg.ScreenShotUtil", sb8.toString(), null);
            StringBuilder sb9 = new StringBuilder("containScreenshot: ");
            String lowerCase3 = string.toLowerCase(locale);
            kotlin.jvm.internal.o.f(lowerCase3, str2);
            sb9.append(wk5.n0.y(lowerCase3, "screenshot", false) || wk5.n0.y(string, "\u622a\u5c4f", false) || wk5.n0.y(string, "\u622a\u56fe", false));
            m2.j("MicroMsg.ScreenShotUtil", sb9.toString(), null);
            m2.j("MicroMsg.ScreenShotUtil", "equalToLast: " + kotlin.jvm.internal.o.b(string, o7.f182411d), null);
        } catch (Throwable th6) {
            m2.s("MicroMsg.ScreenShotUtil", "onContentChange, failed: " + th6.getMessage() + ", stackTrace: " + th6.getStackTrace(), null);
        }
    }
}
