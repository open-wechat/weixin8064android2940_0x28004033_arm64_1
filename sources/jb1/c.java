package jb1;

import com.tencent.mm.plugin.appbrand.permission.appidABTest.AppRuntimeAppidABTestPermissionBundle;
import com.tencent.mm.sdk.platformtools.m2;
import ge.n;
import ib1.g;

/* loaded from: classes6.dex */
public abstract class c {
    public static final boolean a(n nVar) {
        byte[] bArr = null;
        if (nVar == null) {
            m2.j("MicroMsg.AppBrandPermission.AppidABTestConfig", "fail:runtime is nil", null);
        } else {
            g gVar = nVar.O1;
            if (gVar == null) {
                m2.e("MicroMsg.AppBrandPermission.AppidABTestConfig", "NULL permissionController with appId:%s", nVar.f70470m);
            } else {
                AppRuntimeAppidABTestPermissionBundle appRuntimeAppidABTestPermissionBundleF = gVar.f(nVar.f70470m, 1, nVar.f70472o.f72851g);
                if (appRuntimeAppidABTestPermissionBundleF != null) {
                    bArr = appRuntimeAppidABTestPermissionBundleF.f82299d;
                }
            }
        }
        return bArr != null && bArr.length > 2 && bArr[2] == 1;
    }

    public static byte[] b(n nVar) {
        if (nVar == null) {
            m2.j("MicroMsg.AppBrandPermission.AppidABTestConfig", "fail:runtime is nil", null);
            return null;
        }
        g gVar = nVar.O1;
        if (gVar == null) {
            m2.e("MicroMsg.AppBrandPermission.AppidABTestConfig", "NULL permissionController with appId:%s", nVar.f70470m);
            return null;
        }
        AppRuntimeAppidABTestPermissionBundle appRuntimeAppidABTestPermissionBundleF = gVar.f(nVar.f70470m, 1, nVar.f70472o.f72851g);
        if (appRuntimeAppidABTestPermissionBundleF != null) {
            return appRuntimeAppidABTestPermissionBundleF.f82300e;
        }
        return null;
    }
}
