package r11;

import android.app.ActivityManager;
import android.content.ComponentCallbacks2;
import android.content.ComponentName;
import android.content.res.Configuration;
import android.os.Message;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.backgroundrunning.g1;
import com.tencent.mm.plugin.appbrand.backgroundrunning.h1;
import com.tencent.mm.plugin.appbrand.backgroundrunning.i1;
import com.tencent.mm.plugin.appbrand.jsapi.lbs.f1;
import com.tencent.mm.plugin.appbrand.w0;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.plugin.appbrand.xb;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public abstract class i0 extends j0 implements ComponentCallbacks2 {

    /* renamed from: e, reason: collision with root package name */
    public final AppBrandRuntime f341418e;

    /* renamed from: f, reason: collision with root package name */
    public int f341419f;

    public i0(k0 k0Var, AppBrandRuntime appBrandRuntime) {
        super(k0Var);
        this.f341419f = 0;
        this.f341418e = appBrandRuntime;
    }

    @Override // r11.j0, gt4.c
    public void a() {
        boolean z16;
        f1 f1Var;
        this.f341419f = 0;
        String str = this.f341418e.f70470m;
        a aVar = (a) this.f341418e.b(a.class);
        if (!(aVar != null && aVar.f341379d)) {
            com.tencent.mm.plugin.appbrand.media.music.d.f80821c.c(str);
        } else if (com.tencent.mm.plugin.appbrand.media.music.d.a(str)) {
            d(1);
        }
        boolean z17 = ((a) this.f341418e.b(a.class)).f341380e;
        m2.j("MicroMsg.MultipleConditionBackgroundState", "addKeepFlagLocationIfNeed, canKeepAliveLocation:%s", Boolean.valueOf(z17));
        if (z17 && (f1Var = (f1) this.f341418e.Y(f1.class)) != null) {
            boolean z18 = f1Var.f76632q && f1Var.f76631p;
            m2.j("MicroMsg.MultipleConditionBackgroundState", "addKeepFlagLocationIfNeed, isBackgroundMode:%s, isListening:%s", Boolean.valueOf(f1Var.f76632q), Boolean.valueOf(f1Var.f76631p));
            if (z18) {
                d(32);
            }
        }
        h1 h1Var = (h1) this.f341418e.Y(h1.class);
        if (h1Var != null) {
            boolean zA = h1Var.a();
            m2.j("MicroMsg.MultipleConditionBackgroundState", "addKeepFlagAppBrandLiveVOIPIfNeed, isVOIPing:%s", Boolean.valueOf(zA));
            if (zA) {
                d(64);
            }
        }
        g1 g1Var = (g1) this.f341418e.Y(g1.class);
        if (g1Var != null) {
            h81.f fVar = (h81.f) g1Var;
            synchronized (fVar.f259789o) {
                z16 = !fVar.f259796v.isEmpty();
            }
            m2.j("MicroMsg.MultipleConditionBackgroundState", "addKeepFlagAppBrandAudioBackgroundPlayIfNeed, isNeedKeepAlive:%b", Boolean.valueOf(z16));
            if (z16) {
                d(128);
            }
        }
        if (((i1) this.f341418e.Y(i1.class)) != null) {
            ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
            boolean z19 = o2.INSTANCE.S;
            boolean zAa = ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).aa();
            m2.j("MicroMsg.MultipleConditionBackgroundState", "addKeepFlagAppBrandVOIP1vIfNeed, isVOIPing:%b, isWaitingVoip:%b", Boolean.valueOf(z19), Boolean.valueOf(zAa));
            if (z19 || zAa) {
                d(256);
            }
        }
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.s sVarC = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.i.f75570b.c(this.f341418e);
        if (sVarC == null) {
            m2.j("MicroMsg.MultipleConditionBackgroundState", "addKeepFlagBluetoothIfNeed, client is null", null);
        } else {
            m2.j("MicroMsg.MultipleConditionBackgroundState", "addKeepFlagBluetoothIfNeed, client: " + sVarC.m3(), null);
            boolean zK3 = sVarC.k3();
            m2.j("MicroMsg.MultipleConditionBackgroundState", "addKeepFlagBluetoothIfNeed, isNeedKeepAlive: " + zK3, null);
            if (zK3) {
                d(512);
            }
        }
        if (this.f341418e.u0()) {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            m2.j("MicroMsg.MultipleConditionBackgroundState", "addKeepFlagForForegroundService processInfo.importance:%d, importanceReasonCode:%d, importanceReasonComponent:%s", Integer.valueOf(runningAppProcessInfo.importance), Integer.valueOf(runningAppProcessInfo.importanceReasonCode), runningAppProcessInfo.importanceReasonComponent);
            if (100 == runningAppProcessInfo.importance) {
                d(1024);
                a3.f181960a.registerComponentCallbacks(this);
            }
        }
        String str2 = this.f341418e.f70470m;
        w0 w0VarD = x0.d(str2);
        m2.j("MicroMsg.MultipleConditionBackgroundState", "addKeepFlagAdjustByPauseType, appId:%s, pauseType:%s", str2, w0VarD);
        int iOrdinal = w0VarD.ordinal();
        if (iOrdinal == 4) {
            AppBrandRuntime appBrandRuntime = this.f341418e;
            xb xbVar = appBrandRuntime.f70464e;
            if (xbVar != null && xbVar.getWindowAndroid().H2()) {
                try {
                    appBrandRuntime.f0();
                } catch (Throwable unused) {
                }
            }
        } else if (iOrdinal == 6) {
            d(4);
        } else if (iOrdinal == 7) {
            d(16);
        }
        this.f341419f = this.f341419f;
        super.a();
        f(0);
    }

    public final void d(int i16) {
        this.f341419f |= i16;
        m2.j("MicroMsg.MultipleConditionBackgroundState", "addFlag, appId:%s, flag: %d, result: %d", this.f341418e.f70470m, Integer.valueOf(i16), Integer.valueOf(this.f341419f));
    }

    public final void e(String str) {
        int i16;
        ComponentName componentName;
        int i17;
        boolean z16 = (this.f341419f & 1024) != 0;
        if (z16) {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            i16 = runningAppProcessInfo.importance;
            i17 = runningAppProcessInfo.importanceReasonCode;
            ComponentName componentName2 = runningAppProcessInfo.importanceReasonComponent;
            if (100 != i16) {
                f(1024);
            }
            componentName = componentName2;
        } else {
            i16 = -1;
            componentName = null;
            i17 = -1;
        }
        m2.j("MicroMsg.MultipleConditionBackgroundState", "checkRemoveFlagForForegroundService(%s), hasFlag?:%b, importance:%d, importanceReasonCode:%d, importanceReasonComponent:%s, currentPauseType:%s", str, Boolean.valueOf(z16), Integer.valueOf(i16), Integer.valueOf(i17), componentName, x0.d(this.f341418e.f70470m));
    }

    public final void f(int i16) {
        Message messageObtain;
        this.f341419f &= ~i16;
        m2.j("MicroMsg.MultipleConditionBackgroundState", "removeFlag, appId:%s, flag: %d, result: %d", this.f341418e.f70470m, Integer.valueOf(i16), Integer.valueOf(this.f341419f));
        if (this.f341419f == 0) {
            m2.j("MicroMsg.MultipleConditionBackgroundState", "onKeepFlagsCleared, appId:%s", this.f341418e.f70470m);
            x xVar = (x) this;
            if (xVar.f341468h.c() != null) {
                messageObtain = Message.obtain(xVar.f341468h.f255857e);
                messageObtain.copyFrom(xVar.f341468h.c());
            } else {
                messageObtain = null;
            }
            Object[] objArr = new Object[3];
            objArr[0] = "|Background";
            objArr[1] = Integer.valueOf(messageObtain == null ? -1 : messageObtain.what);
            objArr[2] = Boolean.valueOf(xVar.f341467g);
            m2.j("MicroMsg.MultipleConditionBackgroundState", "onKeepFlagsCleared %s, currentMsg.what:%d, mIsSystemScreenOff:%b", objArr);
            if (xVar.f341467g) {
                xVar.f341468h.t(u.ON_SYSTEM_SCREEN_OFF, null);
            } else {
                xVar.f341468h.t(u.ON_BACKGROUND_KEEP_FLAGS_CLEARED, messageObtain);
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        e("onLowMemory");
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i16) {
        m2.j("MicroMsg.MultipleConditionBackgroundState", "onTrimMemory level:%d", Integer.valueOf(i16));
        e("onTrimMemory");
    }
}
