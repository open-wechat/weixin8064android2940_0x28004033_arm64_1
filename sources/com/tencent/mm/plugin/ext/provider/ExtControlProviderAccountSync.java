package com.tencent.mm.plugin.ext.provider;

import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import com.tencent.mm.autogen.events.ExtRequestAccountSyncEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class ExtControlProviderAccountSync extends ExtContentProviderBase {

    /* renamed from: o, reason: collision with root package name */
    public static final UriMatcher f94340o;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        f94340o = uriMatcher;
        uriMatcher.addURI(a3.f181961b + ".plugin.ext.AccountSync", "accountSync", 1);
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Context context = getContext();
        UriMatcher uriMatcher = f94340o;
        f(uri, context, uriMatcher);
        if (uri == null) {
            k(3);
            return null;
        }
        if (x8.K0(this.f94337g) || x8.K0(d())) {
            k(3);
            return null;
        }
        if (!b()) {
            k(1);
            return this.f94334d;
        }
        if (!i(getContext())) {
            m2.s("MicroMsg.ExtControlAccountSyncProvider", "invalid appid ! return null", null);
            k(2);
            return null;
        }
        if (uriMatcher.match(uri) != 1) {
            k(3);
            return null;
        }
        m2.j("MicroMsg.ExtControlAccountSyncProvider", "startContactSync()", null);
        if (new ExtRequestAccountSyncEvent().e()) {
            k(0);
        } else {
            m2.e("MicroMsg.ExtControlAccountSyncProvider", "AccountHelper == null", null);
            k(4);
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
