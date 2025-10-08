package x61;

import android.app.Activity;
import android.os.PowerManager;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class t0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "setKeepScreenOn";

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.jsapi.l f420980g;

    /* renamed from: h, reason: collision with root package name */
    public PowerManager.WakeLock f420981h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f420982i = false;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.v0 f420983m;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiSetKeepScreenOn", "setKeepScreenOn data is null", null);
            lVar.a(i16, o("fail:data is null"));
            return;
        }
        if (lVar.getContext() == null) {
            m2.e("MicroMsg.JsApiSetKeepScreenOn", "setKeepScreenOn, server context is nul", null);
            lVar.a(i16, o("fail:context is null"));
            return;
        }
        if (!(lVar.getContext() instanceof Activity)) {
            m2.e("MicroMsg.JsApiSetKeepScreenOn", "setKeepScreenOn, server context is not activity, don't do invoke", null);
            lVar.a(i16, o("fail:context is null"));
            return;
        }
        boolean zE = false;
        boolean zOptBoolean = jSONObject.optBoolean("keepScreenOn", false);
        this.f420982i = zOptBoolean;
        m2.j("MicroMsg.JsApiSetKeepScreenOn", "setKeepScreenOn, keepScreenOn:%b, appId:%s", Boolean.valueOf(zOptBoolean), lVar.getAppId());
        synchronized (this) {
            this.f420980g = lVar;
        }
        if (zOptBoolean) {
            if (this.f420983m == null) {
                this.f420983m = new s0(this, lVar);
            }
            com.tencent.mm.plugin.appbrand.x0.a(lVar.getAppId(), this.f420983m);
            if (com.tencent.mm.plugin.appbrand.x0.b(lVar.getAppId()) == com.tencent.mm.plugin.appbrand.u0.INIT || com.tencent.mm.plugin.appbrand.x0.b(lVar.getAppId()) == com.tencent.mm.plugin.appbrand.u0.ON_CREATE || com.tencent.mm.plugin.appbrand.x0.b(lVar.getAppId()) == com.tencent.mm.plugin.appbrand.u0.ON_RESUME) {
                zE = C();
            } else {
                m2.e("MicroMsg.JsApiSetKeepScreenOn", "background status, don't acquire", null);
            }
        } else if (!D()) {
            m2.e("MicroMsg.JsApiSetKeepScreenOn", "fail, has not set screen", null);
            lVar.a(i16, o("fail:has not set screen"));
            return;
        } else {
            m2.j("MicroMsg.JsApiSetKeepScreenOn", "reset screen off", null);
            zE = E();
        }
        if (zE) {
            m2.j("MicroMsg.JsApiSetKeepScreenOn", "setKeepScreenOn ok", null);
            lVar.a(i16, o("ok"));
        } else {
            m2.e("MicroMsg.JsApiSetKeepScreenOn", "setKeepScreenOn fail", null);
            lVar.a(i16, o("fail"));
        }
    }

    public final synchronized boolean C() {
        if (this.f420980g.getContext() == null) {
            m2.e("MicroMsg.JsApiSetKeepScreenOn", "acquire fail, server context is nul", null);
            return false;
        }
        m2.e("MicroMsg.JsApiSetKeepScreenOn", "acquire ok", null);
        Activity activity = (Activity) this.f420980g.getContext();
        if (this.f420981h == null) {
            this.f420981h = ((PowerManager) activity.getSystemService("power")).newWakeLock(536870922, "MicroMsg.JsApiSetKeepScreenOn");
        }
        if (this.f420981h.isHeld()) {
            m2.j("MicroMsg.JsApiSetKeepScreenOn", "wakeLock has held ", null);
        } else {
            PowerManager.WakeLock wakeLock = this.f420981h;
            ie0.a.c(wakeLock, "com/tencent/mm/plugin/appbrand/jsapi/system/JsApiSetKeepScreenOn", "acquire", "()Z", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
            wakeLock.acquire();
            ie0.a.f(wakeLock, "com/tencent/mm/plugin/appbrand/jsapi/system/JsApiSetKeepScreenOn", "acquire", "()Z", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
            m2.j("MicroMsg.JsApiSetKeepScreenOn", "wakeLock acquire", null);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized boolean D() {
        /*
            r1 = this;
            monitor-enter(r1)
            android.os.PowerManager$WakeLock r0 = r1.f420981h     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto Ld
            boolean r0 = r0.isHeld()     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            monitor-exit(r1)
            return r0
        L10:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: x61.t0.D():boolean");
    }

    public final synchronized boolean E() {
        m2.e("MicroMsg.JsApiSetKeepScreenOn", "release", null);
        PowerManager.WakeLock wakeLock = this.f420981h;
        if (wakeLock == null || !wakeLock.isHeld()) {
            m2.e("MicroMsg.JsApiSetKeepScreenOn", "wakeLock is  null", null);
            return false;
        }
        PowerManager.WakeLock wakeLock2 = this.f420981h;
        ie0.a.c(wakeLock2, "com/tencent/mm/plugin/appbrand/jsapi/system/JsApiSetKeepScreenOn", "release", "()Z", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
        wakeLock2.release();
        ie0.a.f(wakeLock2, "com/tencent/mm/plugin/appbrand/jsapi/system/JsApiSetKeepScreenOn", "release", "()Z", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
        this.f420981h = null;
        return true;
    }
}
