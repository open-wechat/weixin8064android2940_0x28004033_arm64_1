package com.tencent.mm.plugin.base.stub;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes4.dex */
public class MMPluginProvider extends ContentProvider {

    /* renamed from: e, reason: collision with root package name */
    public static final UriMatcher f88186e;

    /* renamed from: d, reason: collision with root package name */
    public final h f88187d = new h();

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        f88186e = uriMatcher;
        uriMatcher.addURI(a3.f181961b + ".sdk.plugin.provider", "sharedpref", 2);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        Objects.toString(uri);
        if (f88186e.match(uri) == 2) {
            this.f88187d.getClass();
            return 0;
        }
        m2.e("MicroMsg.MMPluginProvider", "Unknown URI " + uri, null);
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        f88186e.match(uri);
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        Objects.toString(uri);
        if (f88186e.match(uri) == 2) {
            this.f88187d.getClass();
            return null;
        }
        m2.e("MicroMsg.MMPluginProvider", "Unknown URI " + uri, null);
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        m2.j("MicroMsg.MMPluginProvider", "onCreate", null);
        this.f88187d.f88329a = getContext();
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        m2.j("MicroMsg.MMPluginProvider", "plugin query" + uri, null);
        int i16 = 2;
        if (f88186e.match(uri) != 2) {
            m2.e("MicroMsg.MMPluginProvider", "Unknown URI " + uri, null);
            return null;
        }
        this.f88187d.getClass();
        String str3 = strArr2[0];
        Object obj = ((HashMap) h.f88332b).get(str3);
        if (obj == null) {
            m2.s("MicroMsg.MMPluginProviderSharedPrefImpl", "not found value for key: " + str3, null);
            return null;
        }
        if (obj instanceof Integer) {
            i16 = 1;
        } else if (!(obj instanceof Long)) {
            if (obj instanceof String) {
                i16 = 3;
            } else if (obj instanceof Boolean) {
                i16 = 4;
            } else if (obj instanceof Float) {
                i16 = 5;
            } else if (obj instanceof Double) {
                i16 = 6;
            } else {
                m2.e("MicroMsg.SDK.PluginProvider.Resolver", "unresolve failed, unknown type=" + obj.getClass().toString(), null);
                i16 = 0;
            }
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        matrixCursor.addRow(new Object[]{0, str3, Integer.valueOf(i16), obj.toString()});
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        Objects.toString(uri);
        if (f88186e.match(uri) == 2) {
            this.f88187d.getClass();
            return 0;
        }
        m2.e("MicroMsg.MMPluginProvider", "Unknown URI " + uri, null);
        return 0;
    }
}
