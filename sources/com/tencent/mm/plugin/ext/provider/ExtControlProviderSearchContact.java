package com.tencent.mm.plugin.ext.provider;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.SystemClock;
import bz1.m;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import nt0.b2;
import nt0.n8;
import xo4.b;

/* loaded from: classes9.dex */
public class ExtControlProviderSearchContact extends ExtContentProviderBase {

    /* renamed from: p */
    public static final String[] f94377p = {"userId", "nickname", "avatar", "content", "msgId", "msgType"};

    /* renamed from: q */
    public static final List f94378q = new ArrayList();

    /* renamed from: o */
    public Cursor f94379o = null;

    static {
        for (String str : b2.f314110p) {
            f94378q.add(str);
        }
        List list = f94378q;
        list.add("officialaccounts");
        list.add("service_officialaccounts");
        list.add("BrandEcsTemplateMsg@fakeuser");
        list.add("helper_entry");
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
    public boolean onCreate() {
        return true;
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Context context = getContext();
        this.f94337g = c(uri);
        g(context);
        this.f94339i = 16;
        boolean z16 = x8.f182599a;
        this.f94335e = SystemClock.elapsedRealtime();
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
            m2.s("MicroMsg.ExtControlProviderSearchContact", "invalid appid ! return null", null);
            k(2);
            return null;
        }
        if (strArr2 == null || strArr2.length == 0) {
            m2.e("MicroMsg.ExtControlProviderSearchContact", "invaild selections", null);
            k(3);
            return null;
        }
        String strTrim = strArr2[0].trim();
        if (x8.K0(strTrim)) {
            m2.e("MicroMsg.ExtControlProviderSearchContact", "filter should not be null or nil", null);
            k(3);
            return null;
        }
        Cursor cursorC = n8.b().A().c(strTrim, "@micromsg.no.verify.biz.qq.com", null, f94378q, false, false, false, 1, null);
        if (cursorC == null) {
            m2.e("MicroMsg.ExtControlProviderSearchContact", "cursor is null", null);
            k(3);
            return null;
        }
        b bVar = new b();
        bVar.b(4000L, new m(this, cursorC, bVar));
        if (this.f94379o != null) {
            k(0);
        } else {
            k(4);
        }
        return this.f94379o;
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
