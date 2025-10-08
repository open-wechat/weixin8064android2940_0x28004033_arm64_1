package com.tencent.mm.plugin.expansions;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ExecutorService;

/* loaded from: classes15.dex */
public class ExpansionsGlobal$CP extends ContentProvider {
    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        m2.j("MicroMsg.exp.ExpansionsGlobal", "cp receive remote expansions call: " + str + ", arg=" + str2, null);
        if ("expansionsWait".equals(str)) {
            k kVar = new k(this, bundle);
            n nVar = new n(this, kVar);
            ExecutorService executorService = i6.m.f267158f;
            i6.n nVar2 = new i6.n();
            try {
                executorService.execute(new i6.l(null, nVar2, nVar));
            } catch (Exception e16) {
                nVar2.a(new i6.i(e16));
            }
            nVar2.f267166a.a(new l(this, kVar), i6.m.f267159g, null);
        }
        return null;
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
