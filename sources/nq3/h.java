package nq3;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import wk5.i0;
import wk5.n0;

/* loaded from: classes8.dex */
public final class h implements b {

    /* renamed from: a, reason: collision with root package name */
    public static final h f313341a = new h();

    @Override // nq3.b
    public int a() {
        Object obj;
        try {
            ContentResolver contentResolver = a3.f181960a.getContentResolver();
            ArrayList arrayList = new ArrayList();
            arrayList.add("launcher_shortcut_permission_settings");
            arrayList.add(contentResolver);
            Object obj2 = new Object();
            Collections.reverse(arrayList);
            String str = (String) ie0.a.k(obj2, arrayList.toArray(), "com/tencent/mm/plugin/shortcut/permission/OppoShortcutInstallAdapter", "checkPermissionStatus", "()I", "android/provider/Settings$Secure", "getString", "(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;");
            Iterator it = n0.b0(str.subSequence(1, str.length() - 1).toString(), new String[]{"/"}, false, 0, 6, null).iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String str2 = a3.f181961b;
                o.f(str2, "getApplicationId(...)");
                if (i0.x((String) next, str2, false, 2, null)) {
                    obj = next;
                    break;
                }
            }
            String str3 = (String) obj;
            if (str3 != null) {
                return 1 == Integer.parseInt(n0.q0((String) n0.b0(str3, new String[]{","}, false, 0, 6, null).get(1)).toString()) ? 0 : 1;
            }
            return -1;
        } catch (Exception e16) {
            m2.n("MicroMsg.OppoShortcutInstallAdapter", e16, "checkPermissionStatus fail", new Object[0]);
            return -1;
        }
    }

    @Override // nq3.b
    public boolean b() {
        PackageManager packageManager = a3.f181960a.getPackageManager();
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.oppo.launcher", "com.oppo.launcher.shortcut.ShortcutSettingsActivity"));
        intent.setAction("coloros.intent.action.launcher.SHORTCUT_SETTINGS");
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
        return !ue.c.a(listQueryIntentActivities) && listQueryIntentActivities.get(0).activityInfo.exported;
    }

    @Override // nq3.b
    public void c(Context context) {
        o.g(context, "context");
        g.f313340a.b(context);
    }
}
