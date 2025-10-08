package com.tencent.mm.app;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;

/* loaded from: classes11.dex */
public class AppForegroundDelegate$Provider extends ContentProvider {

    /* renamed from: d, reason: collision with root package name */
    public static final String f50570d = com.tencent.mm.sdk.platformtools.a3.f181961b + ".AppForegroundDelegate.Provider";

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        if (!str.equals("isAppForeground")) {
            return super.call(str, str2, bundle);
        }
        Bundle bundle2 = new Bundle();
        x xVar = x.INSTANCE;
        bundle2.putString("com.tencent.mm.AppForegroundDelegate.ACTIVITY_NAME", xVar.f51247o.f51191b.f51225a);
        bundle2.putBoolean("isAppForeground", xVar.f51246n);
        return bundle2;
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
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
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
