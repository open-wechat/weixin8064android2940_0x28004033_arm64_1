package com.tencent.mm.booter;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.Callable;

/* loaded from: classes10.dex */
public class p implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f60636d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f60637e;

    public p(s sVar, Context context) {
        this.f60637e = sVar;
        this.f60636d = context;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        Cursor cursorQuery;
        Context context = this.f60636d;
        if (!"18c867f0717aa67b2ab7347505ba07ed".equals(x8.b0("com.tencent.mm.coolassist", context))) {
            return null;
        }
        try {
            cursorQuery = context.getContentResolver().query(Uri.parse("content://" + context.getPackageName() + ".coolassist.debugprovider/config"), this.f60637e.f60653b, null, null, null);
        } catch (Exception unused) {
            cursorQuery = null;
        }
        if (cursorQuery == null) {
            return null;
        }
        if (cursorQuery.getCount() > 0) {
            return cursorQuery;
        }
        cursorQuery.close();
        return null;
    }
}
