package xd;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f422582d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f422583e;

    public w(z zVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f422583e = zVar;
        this.f422582d = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("Luggage.LockStepNativeInstallHelper", "initConfigLockStep initConfig ", null);
        if (this.f422583e.f422597a == null) {
            m2.j("Luggage.LockStepNativeInstallHelper", "initConfigLockStep lockStepNative is null", null);
            return;
        }
        h21.o0 o0Var = (h21.o0) this.f422582d.b(h21.o0.class);
        if (o0Var == null) {
            m2.e("Luggage.LockStepNativeInstallHelper", "initConfigLockStep sysConfig is null", null);
            return;
        }
        m2.j("Luggage.LockStepNativeInstallHelper", "lockstep appId:%s,pkgDebugType:%d,pkgVersion:%d,mbzType:%s", o0Var.f258267e, Integer.valueOf(o0Var.f258277r.f71036d + 1), Integer.valueOf(o0Var.f258277r.pkgVersion), this.f422583e.f422598b);
        HashMap<String, String> map = new HashMap<>();
        map.put("appid", o0Var.f258267e);
        map.put("appstate", String.valueOf(o0Var.f258277r.f71036d + 1));
        map.put("appversion", String.valueOf(o0Var.f258277r.pkgVersion));
        map.put("apptype", this.f422583e.f422598b);
        this.f422583e.f422597a.initConfig(map);
    }
}
