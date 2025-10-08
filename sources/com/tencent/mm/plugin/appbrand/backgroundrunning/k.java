package com.tencent.mm.plugin.appbrand.backgroundrunning;

import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.HashSet;
import java.util.Iterator;

@cv4.b(dependencies = {PluginAppBrand.class})
/* loaded from: classes8.dex */
public class k extends bv4.w implements v0 {

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f72559d = new HashSet();

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f72560e = new HashSet();

    public void aa(u0 u0Var) {
        if (u0Var == null) {
            return;
        }
        synchronized (this.f72559d) {
            this.f72559d.add(u0Var);
        }
    }

    public void da(MMBackgroundRunningOperationParcel mMBackgroundRunningOperationParcel) {
        if (mMBackgroundRunningOperationParcel == null || x8.K0(mMBackgroundRunningOperationParcel.f72528d)) {
            return;
        }
        m2.j("MicroMsg.AppBrandBackgroundRunningManagerService", "receiveOperation in appbrand process, operation:%s", mMBackgroundRunningOperationParcel);
        synchronized (this.f72560e) {
            Iterator it = this.f72560e.iterator();
            while (it.hasNext()) {
                ((t0) it.next()).a(mMBackgroundRunningOperationParcel);
            }
        }
    }

    public void fa(u0 u0Var) {
        if (u0Var == null) {
            return;
        }
        synchronized (this.f72559d) {
            this.f72559d.remove(u0Var);
        }
    }

    public void ga(AppBrandBackgroundRunningOperationParcel appBrandBackgroundRunningOperationParcel) {
        if (appBrandBackgroundRunningOperationParcel != null) {
            m2.j("MicroMsg.AppBrandBackgroundRunningManagerService", "sendOperation from appbrand process, operation:%s", appBrandBackgroundRunningOperationParcel);
            synchronized (this.f72559d) {
                Iterator it = this.f72559d.iterator();
                while (it.hasNext()) {
                    ((u0) it.next()).a(appBrandBackgroundRunningOperationParcel);
                }
            }
            if (appBrandBackgroundRunningOperationParcel.f72526r) {
                return;
            }
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, appBrandBackgroundRunningOperationParcel, j.class, new i(this));
        }
    }
}
