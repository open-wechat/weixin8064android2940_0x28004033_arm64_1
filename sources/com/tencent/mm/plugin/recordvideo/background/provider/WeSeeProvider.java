package com.tencent.mm.plugin.recordvideo.background.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import bi3.a;
import bi3.b;
import bi3.c;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.e0;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/background/provider/WeSeeProvider;", "Landroid/content/ContentProvider;", "<init>", "()V", "bi3/b", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class WeSeeProvider extends ContentProvider {

    /* renamed from: g, reason: collision with root package name */
    public static final b f146435g = new b(null);

    /* renamed from: h, reason: collision with root package name */
    public static final String f146436h = a3.f181961b + ".plugin.recordvideo.background.provider.WeSeeProvider";

    /* renamed from: i, reason: collision with root package name */
    public static final String f146437i = "query";

    /* renamed from: m, reason: collision with root package name */
    public static final String f146438m = "delete";

    /* renamed from: n, reason: collision with root package name */
    public static final int f146439n = 100;

    /* renamed from: o, reason: collision with root package name */
    public static final int f146440o = 101;

    /* renamed from: p, reason: collision with root package name */
    public static final int f146441p = 1;

    /* renamed from: q, reason: collision with root package name */
    public static final int f146442q = 3600000;

    /* renamed from: d, reason: collision with root package name */
    public final UriMatcher f146443d;

    /* renamed from: e, reason: collision with root package name */
    public a f146444e;

    /* renamed from: f, reason: collision with root package name */
    public final String f146445f;

    public WeSeeProvider() {
        UriMatcher uriMatcher = new UriMatcher(-1);
        this.f146443d = uriMatcher;
        StringBuilder sb6 = new StringBuilder("select * from ");
        e0 e0Var = c.f16380p;
        sb6.append(c.f16381q);
        this.f146445f = sb6.toString();
        String str = f146437i;
        int i16 = f146439n;
        String str2 = f146436h;
        uriMatcher.addURI(str2, str, i16);
        uriMatcher.addURI(str2, f146438m, f146440o);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00e2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a() throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 404
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recordvideo.background.provider.WeSeeProvider.a():boolean");
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        o.g(uri, "uri");
        uri.toString();
        if (!a()) {
            m2.e("MicroMsg.WeSeeProvider", "delete checkValid failed", null);
            return 0;
        }
        if (this.f146443d.match(uri) == f146440o) {
            a aVar = this.f146444e;
            Integer numValueOf = aVar != null ? Integer.valueOf(aVar.getCount()) : null;
            o.d(numValueOf);
            int iIntValue = numValueOf.intValue();
            if (iIntValue != 0) {
                if (iIntValue > 1) {
                    m2.e("MicroMsg.WeSeeProvider", "delete count error, count: " + iIntValue + ' ', null);
                }
                a aVar2 = this.f146444e;
                if (aVar2 != null) {
                    aVar2.delete(f146441p);
                }
            }
        } else {
            m2.j("MicroMsg.WeSeeProvider", "delete uriMatcher match failed", null);
        }
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        o.g(uri, "uri");
        uri.toString();
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        o.g(uri, "uri");
        uri.toString();
        Objects.toString(contentValues);
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        o.g(uri, "uri");
        uri.toString();
        if (!a()) {
            m2.e("MicroMsg.WeSeeProvider", "query checkValid failed", null);
            return null;
        }
        if (this.f146443d.match(uri) != f146439n) {
            m2.j("MicroMsg.WeSeeProvider", "query uriMatcher match failed", null);
            return null;
        }
        m2.j("MicroMsg.WeSeeProvider", "query inner ", null);
        a aVar = this.f146444e;
        if (aVar == null) {
            return null;
        }
        return aVar.rawQuery(this.f146445f, new String[0]);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        o.g(uri, "uri");
        uri.toString();
        Objects.toString(contentValues);
        return 0;
    }
}
