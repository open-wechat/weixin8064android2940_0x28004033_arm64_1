package vx0;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public abstract class i {
    public static boolean a() {
        PackageInfo packageInfo;
        try {
            packageInfo = a3.f181960a.getPackageManager().getPackageInfo("com.tencent.wework", 0);
        } catch (PackageManager.NameNotFoundException e16) {
            m2.s("MicroMsg.PackageUtil", e16.getMessage(), null);
            packageInfo = null;
        }
        return packageInfo != null;
    }
}
