package nq3;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class f implements b {

    /* renamed from: a, reason: collision with root package name */
    public static final f f313338a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static final Method f313339b;

    static {
        Class<?> cls;
        Method method = null;
        try {
            cls = Class.forName("android.hsm.HwSystemManager");
        } catch (Exception e16) {
            m2.n("MicroMsg.HuaweiShortcutInstallAdapter", e16, "reflect hwSystemManagerClass fail", new Object[0]);
            cls = null;
        }
        if (cls != null) {
            try {
                method = cls.getMethod("allowOp", Integer.TYPE);
            } catch (Exception e17) {
                m2.n("MicroMsg.HuaweiShortcutInstallAdapter", e17, "reflect allowOpMethod fail", new Object[0]);
            }
        }
        f313339b = method;
    }

    @Override // nq3.b
    public int a() {
        Object objInvoke;
        try {
            Method method = f313339b;
            objInvoke = method != null ? method.invoke(null, Integer.valueOf(TPMediaCodecProfileLevel.HEVCMainTierLevel62)) : null;
        } catch (Exception e16) {
            m2.n("MicroMsg.HuaweiShortcutInstallAdapter", e16, "reflect call allowOp fail", new Object[0]);
        }
        Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
        m2.j("MicroMsg.HuaweiShortcutInstallAdapter", "checkPermissionStatus, isAllowed: " + bool, null);
        if (o.b(bool, Boolean.TRUE)) {
            return 0;
        }
        if (o.b(bool, Boolean.FALSE)) {
            return 1;
        }
        if (bool == null) {
            return -1;
        }
        throw new oh5.j();
    }

    @Override // nq3.b
    public boolean b() {
        List<ResolveInfo> listQueryIntentActivities = a3.f181960a.getPackageManager().queryIntentActivities(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + a3.f181961b)), 0);
        return !ue.c.a(listQueryIntentActivities) && listQueryIntentActivities.get(0).activityInfo.exported;
    }

    @Override // nq3.b
    public void c(Context context) {
        o.g(context, "context");
        e.f313337a.b(context);
    }
}
