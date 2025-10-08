package nq3;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class k implements b {

    /* renamed from: a, reason: collision with root package name */
    public static final k f313345a = new k();

    @Override // nq3.b
    public int a() throws Throwable {
        int i16 = 0;
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = a3.f181960a.getContentResolver().query(Uri.parse("content://com.bbk.launcher2.settings/favorites?notify=false"), new String[]{"intent", "shortcutPermission"}, "intent LIKE '" + new ComponentName(a3.f181960a, "com.tencent.mm.ui.LauncherUI").flattenToString() + "%'", null, null);
                if (cursorQuery == null) {
                    return -1;
                }
                try {
                    int columnIndex = cursorQuery.getColumnIndex("shortcutPermission");
                    cursorQuery.moveToFirst();
                    int i17 = cursorQuery.getInt(columnIndex);
                    m2.j("MicroMsg.VivoShortcutInstallAdapter", "checkPermissionStatus, status: " + i17, null);
                    if (i17 != 0 && 16 != i17) {
                        i16 = 1;
                    }
                    cursorQuery.close();
                    return i16;
                } catch (Exception e16) {
                    e = e16;
                    cursor = cursorQuery;
                    m2.n("MicroMsg.VivoShortcutInstallAdapter", e, "checkPermissionStatus fail", new Object[0]);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return -1;
                } catch (Throwable th6) {
                    th = th6;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Exception e17) {
                e = e17;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    @Override // nq3.b
    public boolean b() {
        PackageManager packageManager = a3.f181960a.getPackageManager();
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.bbk.launcher2", "com.bbk.launcher2.installshortcut.PurviewActivity"));
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
        return !ue.c.a(listQueryIntentActivities) && listQueryIntentActivities.get(0).activityInfo.exported;
    }

    @Override // nq3.b
    public void c(Context context) {
        o.g(context, "context");
        j.f313344a.b(context);
    }
}
