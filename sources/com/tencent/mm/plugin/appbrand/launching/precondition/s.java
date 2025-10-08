package com.tencent.mm.plugin.appbrand.launching.precondition;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.report.y2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class s extends a {

    /* renamed from: o */
    public static final Map f80150o = new ConcurrentHashMap();

    /* renamed from: i */
    public final String f80151i;

    /* renamed from: m */
    public final WeakReference f80152m;

    /* renamed from: n */
    public v f80153n;

    public s(Context context, String str, boolean z16) {
        this.f80151i = str;
        this.f80152m = new WeakReference(context);
        this.f80066f = z16;
        ((ConcurrentHashMap) f80150o).put(str, this);
        u uVar = new u(str);
        long millis = TimeUnit.SECONDS.toMillis(300L);
        uVar.c(millis, millis);
    }

    public static s l(String str) {
        if (x8.K0(str)) {
            return null;
        }
        return (s) ((ConcurrentHashMap) f80150o).remove(str);
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.precondition.a
    public void e(AppBrandInitConfigWC appBrandInitConfigWC, AppBrandStatObject appBrandStatObject) {
        super.e(appBrandInitConfigWC, appBrandStatObject);
        v vVar = this.f80153n;
        if (vVar != null) {
            f0 f0Var = (f0) vVar;
            if (f0Var.f80112a.a()) {
                Object[] objArr = new Object[3];
                LaunchParcel launchParcel = f0Var.f80113b;
                String str = launchParcel.f80015d;
                boolean z16 = x8.f182599a;
                if (str == null) {
                    str = "";
                }
                objArr[0] = str;
                String str2 = launchParcel.f80016e;
                objArr[1] = str2 != null ? str2 : "";
                objArr[2] = f0Var.f80114c;
                m2.j("MicroMsg.AppBrand.Precondition.MMLaunchEntry", "LaunchProxyUIDelegate.cancelDeferredStartActivityRequest, username:%s, appId:%s, instanceId:%s", objArr);
            }
            x3.l(f0Var.f80115d);
        }
        if (appBrandInitConfigWC != null) {
            y2.f83335a.c(appBrandInitConfigWC);
        }
        x3.h(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.launching.precondition.s$$a
            @Override // java.lang.Runnable
            public final void run() {
                s sVar = this.f80154d;
                s.l(sVar.f80151i);
                sVar.d();
            }
        });
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.precondition.a
    public Context h() {
        return (Context) this.f80152m.get();
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.precondition.a
    public void i() {
        v vVar = this.f80153n;
        if (vVar != null) {
            f0 f0Var = (f0) vVar;
            if (f0Var.f80112a.b()) {
                Object[] objArr = new Object[3];
                LaunchParcel launchParcel = f0Var.f80113b;
                String str = launchParcel.f80015d;
                boolean z16 = x8.f182599a;
                if (str == null) {
                    str = "";
                }
                objArr[0] = str;
                String str2 = launchParcel.f80016e;
                objArr[1] = str2 != null ? str2 : "";
                objArr[2] = f0Var.f80114c;
                m2.j("MicroMsg.AppBrand.Precondition.MMLaunchEntry", "LaunchProxyUIDelegate.fireStartActivityRequestImmediately, username:%s, appId:%s, instanceId:%s", objArr);
            }
        }
    }
}
