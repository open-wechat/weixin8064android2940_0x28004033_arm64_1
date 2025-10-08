package m71;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public abstract class e0 {

    /* renamed from: a */
    public static String f302989a;

    public static String a(Context context) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo;
        if (!x8.K0(f302989a)) {
            return f302989a;
        }
        f302989a = context.getPackageName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(f302989a, 0);
            if (packageInfo != null && (applicationInfo = packageInfo.applicationInfo) != null && !x8.K0(applicationInfo.name)) {
                f302989a = packageInfo.applicationInfo.name;
            }
        } catch (PackageManager.NameNotFoundException e16) {
            m2.n("MicroMsg.AppBrand.Video.Utils", e16, "getUserAgent exception", new Object[0]);
        }
        return j9.d0.h(context, f302989a);
    }
}
