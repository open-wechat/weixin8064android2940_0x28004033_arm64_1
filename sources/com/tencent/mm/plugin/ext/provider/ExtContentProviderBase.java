package com.tencent.mm.plugin.ext.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Binder;
import android.os.SystemClock;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.model.app.j1;
import com.tencent.mm.pluginsdk.model.app.m;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import nt0.n8;
import xo4.b;

/* loaded from: classes9.dex */
public class ExtContentProviderBase extends ContentProvider {

    /* renamed from: m */
    public static boolean f94332m;

    /* renamed from: n */
    public static final HashMap f94333n = new HashMap();

    /* renamed from: d */
    public final MatrixCursor f94334d = new MatrixCursor(new String[0]);

    /* renamed from: e */
    public long f94335e;

    /* renamed from: f */
    public String f94336f;

    /* renamed from: g */
    public String f94337g;

    /* renamed from: h */
    public String[] f94338h;

    /* renamed from: i */
    public int f94339i;

    public ExtContentProviderBase() {
        boolean z16 = x8.f182599a;
        this.f94335e = SystemClock.elapsedRealtime();
        this.f94337g = "";
        this.f94339i = 0;
    }

    public final boolean a(m mVar, boolean z16) {
        for (String str : this.f94338h) {
            if (str.equals(mVar.field_packageName) && j1.a(a3.f181960a, mVar, str)) {
                m2.j("MicroMsg.ExtContentProviderBase", "check app success, calling package name = %s, in blacklist before? = %b", str, Boolean.valueOf(z16));
                this.f94336f = str;
                return true;
            }
        }
        return false;
    }

    public boolean b() {
        try {
            m2.j("MicroMsg.ExtContentProviderBase", "checkIsLogin()", null);
            if (!f94332m) {
                b bVar = new b();
                bVar.b(4000L, new bz1.b(this, bVar));
            }
            if (rg0.j1.a() && n8.h() && !rg0.m.s()) {
                f94332m = true;
            } else {
                f94332m = false;
            }
            m2.j("MicroMsg.ExtContentProviderBase", "hasLogin = " + f94332m, null);
            return f94332m;
        } catch (Exception e16) {
            m2.s("MicroMsg.ExtContentProviderBase", e16.getMessage(), null);
            m2.n("MicroMsg.ExtContentProviderBase", e16, "", new Object[0]);
            return false;
        }
    }

    public String c(Uri uri) {
        if (uri == null) {
            return "";
        }
        String queryParameter = uri.getQueryParameter("appid");
        boolean z16 = x8.f182599a;
        return queryParameter == null ? "" : queryParameter;
    }

    public String d() {
        if (!x8.K0(this.f94336f)) {
            return this.f94336f;
        }
        String[] strArr = this.f94338h;
        return (strArr == null || strArr.length <= 0) ? "" : strArr[0];
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public void e(Uri uri, Context context, int i16, String[] strArr) {
        this.f94337g = c(uri);
        if (strArr == null) {
            g(context);
        } else {
            this.f94338h = strArr;
        }
        this.f94339i = i16;
        boolean z16 = x8.f182599a;
        this.f94335e = SystemClock.elapsedRealtime();
    }

    public void f(Uri uri, Context context, UriMatcher uriMatcher) {
        this.f94337g = c(uri);
        g(context);
        if (uriMatcher != null) {
            int iMatch = uriMatcher.match(uri);
            this.f94339i = iMatch;
            if (iMatch < 0) {
                this.f94339i = 0;
            }
        }
        boolean z16 = x8.f182599a;
        this.f94335e = SystemClock.elapsedRealtime();
    }

    public final void g(Context context) {
        if (context == null) {
            m2.s("MicroMsg.ExtContentProviderBase", "in initCallerPkgName(), context == null", null);
            return;
        }
        m2.j("MicroMsg.ExtContentProviderBase", "Binder.getCallingUid() = " + Binder.getCallingUid(), null);
        String[] packagesForUid = context.getPackageManager().getPackagesForUid(Binder.getCallingUid());
        this.f94338h = packagesForUid;
        if (packagesForUid == null) {
            m2.s("MicroMsg.ExtContentProviderBase", "m_pkgs == null", null);
        }
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00dc A[Catch: Exception -> 0x0101, TRY_LEAVE, TryCatch #1 {Exception -> 0x0101, blocks: (B:80:0x0071, B:82:0x0081, B:83:0x0092, B:86:0x009f, B:87:0x00a4, B:89:0x00dc), top: B:100:0x0071 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int h() {
        /*
            Method dump skipped, instructions count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ext.provider.ExtContentProviderBase.h():int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:96:0x0069, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExtContentProviderBase", "check app success, calling package name = %s", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0072, code lost:
    
        r10.f94336f = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0074, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0076, code lost:
    
        r11 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00dd A[Catch: Exception -> 0x0102, TRY_LEAVE, TryCatch #2 {Exception -> 0x0102, blocks: (B:111:0x00a5, B:113:0x00dd, B:104:0x007f, B:106:0x008f, B:107:0x0095, B:110:0x00a0), top: B:126:0x007f }] */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean i(android.content.Context r11) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ext.provider.ExtContentProviderBase.i(android.content.Context):boolean");
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    public void j(int i16, int i17, int i18) {
        m2.j("MicroMsg.ExtContentProviderBase", "callingPkg = %s, appID = %s, apiID = %s, result = %s, timeCost = %s", d(), this.f94337g, Integer.valueOf(this.f94339i), Integer.valueOf(i17), Integer.valueOf(m()));
        g0 g0Var = g0.INSTANCE;
        g0Var.c(10505, d(), this.f94337g, Integer.valueOf(this.f94339i), Integer.valueOf(i17), Integer.valueOf(m()), Integer.valueOf(i18));
        g0Var.idkeyStat(300L, i16, 1L, false);
    }

    public void k(int i16) {
        m2.j("MicroMsg.ExtContentProviderBase", "callingPkg = %s, appID = %s, apiID = %s, result = %s, timeCost = %s", d(), this.f94337g, Integer.valueOf(this.f94339i), Integer.valueOf(i16), Integer.valueOf(m()));
        g0.INSTANCE.c(10505, d(), this.f94337g, Integer.valueOf(this.f94339i), Integer.valueOf(i16), Integer.valueOf(m()));
    }

    public void l(int i16, int i17) {
        m2.j("MicroMsg.ExtContentProviderBase", "callingPkg = %s, appID = %s, apiID = %s, result = %s, timeCost = %s", d(), this.f94337g, Integer.valueOf(this.f94339i), Integer.valueOf(i16), Integer.valueOf(m()));
        g0.INSTANCE.c(10505, d(), this.f94337g, Integer.valueOf(this.f94339i), Integer.valueOf(i16), Integer.valueOf(m()), Integer.valueOf(i17));
    }

    public int m() {
        long j16 = this.f94335e;
        boolean z16 = x8.f182599a;
        return (int) (SystemClock.elapsedRealtime() - j16);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return !(this instanceof ExtControlProviderSNS);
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
