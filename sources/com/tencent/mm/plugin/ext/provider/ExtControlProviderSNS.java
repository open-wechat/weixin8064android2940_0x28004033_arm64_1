package com.tencent.mm.plugin.ext.provider;

import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import bz1.j;
import bz1.l;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.autogen.events.ExtCursorForTimeLineEvent;
import com.tencent.mm.plugin.ext.key.AESUtil;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import nt0.n8;
import nt0.w1;
import xo4.b;
import xu4.e;

/* loaded from: classes4.dex */
public final class ExtControlProviderSNS extends ExtContentProviderBase {

    /* renamed from: r */
    public static final String[] f94370r = {"feedId", "desc", "url", "nickname", "avatar", AppMeasurement.Param.TIMESTAMP, "mediaCount", "type", "bigImgUrl", "firstImgWidth", "firstImgHeight"};

    /* renamed from: s */
    public static final UriMatcher f94371s;

    /* renamed from: t */
    public static boolean f94372t;

    /* renamed from: u */
    public static final e4 f94373u;

    /* renamed from: o */
    public boolean f94374o = false;

    /* renamed from: p */
    public boolean f94375p = false;

    /* renamed from: q */
    public final String f94376q = "";

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        f94371s = uriMatcher;
        uriMatcher.addURI(a3.f181961b + ".plugin.ext.SNS", "snsInfo", 17);
        f94372t = false;
        f94373u = new e4(new j(), false);
    }

    public static void o(boolean z16) {
        e4 e4Var = f94373u;
        if (!z16) {
            e4Var.c(0L, 0L);
        } else {
            f94372t = true;
            e4Var.c(15000L, 15000L);
        }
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

    /* JADX WARN: Removed duplicated region for block: B:100:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n(android.database.Cursor r18, xu4.e r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ext.provider.ExtControlProviderSNS.n(android.database.Cursor, xu4.e, boolean):void");
    }

    public final boolean p(long j16) {
        d3 d3VarP;
        m2.j("MicroMsg.ExtControlProviderSNS", "startGetSNSInfo, userId=[%s]", Long.valueOf(j16));
        if (j16 == 0) {
            d3VarP = ((o3) n8.b().r()).q(w1.s());
        } else {
            d3VarP = ((o3) n8.b().r()).p(j16);
        }
        if (d3VarP == null || ((int) d3VarP.f61774x2) <= 0) {
            m2.e("MicroMsg.ExtControlProviderSNS", "ct == null", null);
            return false;
        }
        this.f94374o = d3VarP.u2();
        this.f94375p = w1.K(d3VarP.h1());
        b bVar = new b();
        bVar.b(10000L, new l(this, d3VarP, bVar));
        return true;
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        e eVar = null;
        m2.j("MicroMsg.ExtControlProviderSNS", "query() " + uri, null);
        Context context = getContext();
        UriMatcher uriMatcher = f94371s;
        f(uri, context, uriMatcher);
        if (uri == null) {
            k(3);
            return null;
        }
        if (x8.K0(this.f94337g) || x8.K0(d())) {
            k(3);
            return null;
        }
        if (f94372t) {
            m2.s("MicroMsg.ExtControlProviderSNS", "isBusy, return null", null);
            k(5);
            return null;
        }
        o(true);
        if (!b()) {
            o(false);
            k(1);
            return this.f94334d;
        }
        if (!i(getContext())) {
            m2.s("MicroMsg.ExtControlProviderSNS", "invalid appid ! return null", null);
            o(false);
            k(2);
            return null;
        }
        if (strArr2 == null || strArr2.length == 0) {
            m2.e("MicroMsg.ExtControlProviderSNS", "invaild selections", null);
            o(false);
            k(3);
            return null;
        }
        String str3 = strArr2[0];
        if (x8.K0(str3)) {
            m2.e("MicroMsg.ExtControlProviderSNS", "userIdStr should not be null or nil", null);
            o(false);
            k(3);
            return null;
        }
        try {
            long jLongValue = "0".equals(str3.trim()) ? 0L : Long.valueOf(AESUtil.a(str3.trim())).longValue();
            if (uriMatcher.match(uri) == 17) {
                m2.j("MicroMsg.ExtControlProviderSNS", "handleGetSnsInfo() userId = " + jLongValue, null);
                try {
                } catch (Exception e16) {
                    m2.e("MicroMsg.ExtControlProviderSNS", e16.getMessage(), null);
                    m2.n("MicroMsg.ExtControlProviderSNS", e16, "", new Object[0]);
                }
                if (p(jLongValue)) {
                    m2.j("MicroMsg.ExtControlProviderSNS", "getSnsCursor() , needDownload = true", null);
                    e eVar2 = new e(f94370r);
                    ExtCursorForTimeLineEvent extCursorForTimeLineEvent = new ExtCursorForTimeLineEvent();
                    extCursorForTimeLineEvent.f51542g.f212687a = this.f94376q;
                    if (extCursorForTimeLineEvent.e()) {
                        Cursor cursor = extCursorForTimeLineEvent.f51543h.f212789a;
                        if (cursor != null) {
                            try {
                                int count = cursor.getCount();
                                m2.j("MicroMsg.ExtControlProviderSNS", "in getSnsCursor(), snsCount = " + count, null);
                                if (count > 0 && cursor.moveToFirst()) {
                                    do {
                                        n(cursor, eVar2, true);
                                    } while (cursor.moveToNext());
                                }
                                m2.j("MicroMsg.ExtControlProviderSNS", "in getSnsCursor(), matrixCursor Count = " + eVar2.f427795f, null);
                                cursor.close();
                                eVar = eVar2;
                            } catch (Exception e17) {
                                m2.e("MicroMsg.ExtControlProviderSNS", e17.getMessage(), null);
                                m2.n("MicroMsg.ExtControlProviderSNS", e17, "", new Object[0]);
                                cursor.close();
                                eVar2.close();
                            }
                        } else {
                            eVar = eVar2;
                        }
                    } else {
                        eVar2.close();
                    }
                } else {
                    m2.s("MicroMsg.ExtControlProviderSNS", "startGetSNSInfo() return false", null);
                }
            }
            if (eVar != null) {
                k(0);
            } else {
                k(4);
            }
            o(false);
            return eVar;
        } catch (Exception e18) {
            m2.e("MicroMsg.ExtControlProviderSNS", e18.getMessage(), null);
            m2.n("MicroMsg.ExtControlProviderSNS", e18, "", new Object[0]);
            o(false);
            k(4);
            return null;
        }
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
