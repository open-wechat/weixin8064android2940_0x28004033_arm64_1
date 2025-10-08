package nq3;

import android.app.AppOpsManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class m implements b {

    /* renamed from: a, reason: collision with root package name */
    public static final m f313347a = new m();

    /* renamed from: b, reason: collision with root package name */
    public static final Method f313348b;

    static {
        Method method;
        try {
            Class cls = Integer.TYPE;
            method = AppOpsManager.class.getMethod("noteOpNoThrow", cls, cls, String.class);
        } catch (Exception e16) {
            m2.n("MicroMsg.XiaomiShortcutInstallAdapter", e16, "reflect noteOpNoThrowMethod fail", new Object[0]);
            method = null;
        }
        f313348b = method;
    }

    @Override // nq3.b
    public int a() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Boolean boolValueOf;
        Method method;
        try {
            method = f313348b;
        } catch (Exception e16) {
            m2.n("MicroMsg.XiaomiShortcutInstallAdapter", e16, "reflect call noteOpNoThrow fail", new Object[0]);
            boolValueOf = null;
        }
        if (method == null) {
            m2.e("MicroMsg.XiaomiShortcutInstallAdapter", "checkPermissionStatus, noteOpNoThrowMethod is null", null);
            return -1;
        }
        Context context = a3.f181960a;
        Object systemService = context.getSystemService("appops");
        AppOpsManager appOpsManager = systemService instanceof AppOpsManager ? (AppOpsManager) systemService : null;
        if (appOpsManager == null) {
            m2.e("MicroMsg.XiaomiShortcutInstallAdapter", "checkPermissionStatus, appOpsManager is null", null);
            return -1;
        }
        Object objInvoke = method.invoke(appOpsManager, 10017, Integer.valueOf(context.getApplicationInfo().uid), context.getPackageName());
        Integer num = objInvoke instanceof Integer ? (Integer) objInvoke : null;
        m2.j("MicroMsg.XiaomiShortcutInstallAdapter", "checkPermissionStatus, mode: " + num, null);
        boolValueOf = Boolean.valueOf(num != null && num.intValue() == 0);
        m2.j("MicroMsg.XiaomiShortcutInstallAdapter", "checkPermissionStatus, isAllowed: " + boolValueOf, null);
        if (o.b(boolValueOf, Boolean.TRUE)) {
            return 0;
        }
        if (o.b(boolValueOf, Boolean.FALSE)) {
            return 1;
        }
        if (boolValueOf == null) {
            return -1;
        }
        throw new oh5.j();
    }

    @Override // nq3.b
    public boolean b() {
        PackageManager packageManager = a3.f181960a.getPackageManager();
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity"));
        intent.putExtra("extra_pkgname", a3.f181961b);
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
        return !ue.c.a(listQueryIntentActivities) && listQueryIntentActivities.get(0).activityInfo.exported;
    }

    @Override // nq3.b
    public void c(Context context) {
        o.g(context, "context");
        l.f313346a.b(context);
    }
}
