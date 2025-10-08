package ru0;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
public class z implements Callable {

    /* renamed from: d */
    public final /* synthetic */ Context f349647d;

    /* renamed from: e */
    public final /* synthetic */ u f349648e;

    public z(u uVar, Context context) {
        this.f349648e = uVar;
        this.f349647d = context;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        Cursor cursorQuery;
        boolean z16;
        u uVar = this.f349648e;
        if (uVar.f349639b) {
            return Boolean.FALSE;
        }
        uVar.f349639b = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Context context = this.f349647d;
        try {
            cursorQuery = context.getContentResolver().query(Uri.parse("content://com.vivo.permissionmanager.provider.permission/fuzzy_location_apps"), new String[]{"package_name", "selected_fuzzy"}, "package_name=?", new String[]{context.getPackageName()}, null);
            z16 = false;
            while (cursorQuery != null) {
                try {
                    if (!cursorQuery.moveToNext()) {
                        break;
                    }
                    if (cursorQuery.getString(0) != null && cursorQuery.getInt(1) == 1) {
                        z16 = true;
                    }
                } catch (Throwable unused) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    m2.j("MicroMsg.SLocationManager", "check vivo coarse finish, " + z16 + ", " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
                    uVar.f349639b = false;
                    return Boolean.valueOf(z16);
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
            z16 = false;
        }
        m2.j("MicroMsg.SLocationManager", "check vivo coarse finish, " + z16 + ", " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        uVar.f349639b = false;
        return Boolean.valueOf(z16);
    }
}
