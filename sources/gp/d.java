package gp;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ConfigurationInfo;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.os.LocaleList;
import android.view.Display;
import android.view.WindowManager;
import bv4.w;
import com.tencent.mm.autogen.mmdata.rpt.DeviceSupportStruct;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import dz0.w8;
import iw1.c0;
import iw1.e0;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import ph5.z;
import rd5.t0;
import um0.n;
import vn.r;
import vn.w0;
import wk5.i0;
import wk5.n0;
import y00.v0;

@cv4.b
/* loaded from: classes13.dex */
public final class d extends w {

    /* renamed from: d */
    public final r4 f255089d = r4.G();

    public static final void aa(d dVar, DeviceSupportStruct deviceSupportStruct) {
        dVar.getClass();
        deviceSupportStruct.f53076m = n.f374270d.f();
        Object systemService = a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        o.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
        long j16 = 1024;
        deviceSupportStruct.f53077n = (int) ((memoryInfo.totalMem / j16) / j16);
        String str = (String) ((HashMap) w0.e()).get("hardware");
        deviceSupportStruct.f53078o = deviceSupportStruct.b("CPUName", str != null ? i0.r(str, ",", ";", false) : "", true);
        int iA = r.a();
        deviceSupportStruct.f53079p = (iA >> 12) & 15;
        deviceSupportStruct.f53080q = iA & 255;
        m2.j("MicroMsg.DeviceSupportTask", "checkCPUSupport name:" + deviceSupportStruct.f53078o + " freq:" + deviceSupportStruct.f53080q + " core:" + deviceSupportStruct.f53079p + " memB:" + deviceSupportStruct.f53077n + " gpuScore:" + deviceSupportStruct.f53076m, null);
    }

    public static final void da(d dVar, DeviceSupportStruct deviceSupportStruct) {
        dVar.getClass();
        Object systemService = a3.f181960a.getSystemService("window");
        o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display.HdrCapabilities hdrCapabilities = ((WindowManager) systemService).getDefaultDisplay().getHdrCapabilities();
        if (hdrCapabilities == null) {
            return;
        }
        int[] supportedHdrTypes = hdrCapabilities.getSupportedHdrTypes();
        o.f(supportedHdrTypes, "getSupportedHdrTypes(...)");
        deviceSupportStruct.f53067d = deviceSupportStruct.b("ScreenSupportedHdrType", z.X(supportedHdrTypes, "|", null, null, 0, null, null, 62, null), true);
        float f16 = 100;
        deviceSupportStruct.f53068e = (int) (hdrCapabilities.getDesiredMinLuminance() * f16);
        deviceSupportStruct.f53069f = (int) (hdrCapabilities.getDesiredMaxLuminance() * f16);
        deviceSupportStruct.f53070g = (int) (hdrCapabilities.getDesiredMaxAverageLuminance() * f16);
        m2.j("MicroMsg.DeviceSupportTask", "screen hdr type:" + deviceSupportStruct.f53067d + " minLuminance:" + hdrCapabilities.getDesiredMinLuminance() + " maxLuminance:" + hdrCapabilities.getDesiredMaxLuminance() + " maxAverageLuminance:" + hdrCapabilities.getDesiredMaxAverageLuminance(), null);
    }

    public static final boolean fa(d dVar, DeviceSupportStruct deviceSupportStruct) {
        dVar.getClass();
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (o.b(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            m2.e("MicroMsg.DeviceSupportTask", "eglGetDisplay EGL_NO_DISPLAY", null);
            return false;
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            m2.e("MicroMsg.DeviceSupportTask", "eglInitialize failed", null);
            return false;
        }
        String strEglQueryString = EGL14.eglQueryString(eGLDisplayEglGetDisplay, 12373);
        o.d(strEglQueryString);
        boolean zY = n0.y(strEglQueryString, "EGL_EXT_gl_colorspace_bt2020_pq", false);
        boolean zY2 = n0.y(strEglQueryString, "EGL_EXT_gl_colorspace_bt2020_hlg", false);
        m2.j("MicroMsg.DeviceSupportTask", "supportPQExt:" + zY + " supportHlgExt:" + zY2, null);
        deviceSupportStruct.f53085v = zY ? 1 : 2;
        deviceSupportStruct.f53086w = zY2 ? 1 : 2;
        int[] iArr2 = new int[1];
        if (!EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12352, 4, 12324, 10, 12323, 10, 12322, 10, 12321, 2, 12344}, 0, null, 0, 0, iArr2, 0)) {
            m2.e("MicroMsg.DeviceSupportTask", "eglChooseConfig error", null);
            deviceSupportStruct.f53087x = 3;
            return false;
        }
        m2.j("MicroMsg.DeviceSupportTask", "eglChooseConfig result:" + iArr2[0], null);
        deviceSupportStruct.f53087x = iArr2[0] > 0 ? 1 : 2;
        if (!EGL14.eglTerminate(eGLDisplayEglGetDisplay)) {
            m2.e("MicroMsg.DeviceSupportTask", "eglTerminate error", null);
        }
        return zY && zY2 && iArr2[0] > 0;
    }

    public static final void ga(d dVar, DeviceSupportStruct deviceSupportStruct) {
        dVar.getClass();
        ((w8) ((v0) bv4.n0.c(v0.class))).getClass();
        zi2.e eVar = zi2.e.f445008a;
        deviceSupportStruct.f53071h = eVar.a() ? 1 : 2;
        deviceSupportStruct.f53072i = eVar.b() ? 1 : 2;
        StringBuilder sb6 = new StringBuilder("isSupportHDR10PLUS:");
        boolean z16 = zi2.e.f445011d;
        sb6.append(z16);
        m2.j("HdrCapability", sb6.toString(), null);
        deviceSupportStruct.f53073j = z16 ? 1 : 2;
        deviceSupportStruct.f53074k = eVar.c() ? 1 : 2;
        m2.j("MicroMsg.DeviceSupportTask", "checkHdrPlaySupport Dolby:" + deviceSupportStruct.f53071h + " HDR10:" + deviceSupportStruct.f53072i + " HDR10Plus:" + deviceSupportStruct.f53073j + " HDRHLG:" + deviceSupportStruct.f53074k, null);
    }

    public static final void ma(d dVar, DeviceSupportStruct deviceSupportStruct, Context context) {
        dVar.getClass();
        StringBuilder sb6 = new StringBuilder();
        LocaleList locales = context.getResources().getConfiguration().getLocales();
        o.f(locales, "getLocales(...)");
        int size = locales.size();
        for (int i16 = 0; i16 < size; i16++) {
            sb6.append(locales.get(i16).toString());
            sb6.append("|");
        }
        deviceSupportStruct.f53083t = deviceSupportStruct.b("ConfigLocale", sb6.toString(), true);
        deviceSupportStruct.f53082s = deviceSupportStruct.b("WechatLocale", k2.f(context), true);
        m2.j("MicroMsg.DeviceSupportTask", "configLocale:" + deviceSupportStruct.f53083t + " wechatLocale:" + deviceSupportStruct.f53082s, null);
    }

    public static final void sa(d dVar, DeviceSupportStruct deviceSupportStruct) {
        dVar.getClass();
        Object systemService = a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        o.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ConfigurationInfo deviceConfigurationInfo = ((ActivityManager) systemService).getDeviceConfigurationInfo();
        if (deviceConfigurationInfo == null) {
            return;
        }
        deviceSupportStruct.f53075l = deviceSupportStruct.b("OpenGLVersion", deviceConfigurationInfo.getGlEsVersion(), true);
        m2.j("MicroMsg.DeviceSupportTask", "checkOpenGLVersion:" + deviceSupportStruct.f53075l, null);
    }

    public static final void ya(d dVar, DeviceSupportStruct deviceSupportStruct) {
        dVar.getClass();
        Object systemService = a3.f181960a.getSystemService("window");
        o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        deviceSupportStruct.f53081r = (int) ((WindowManager) systemService).getDefaultDisplay().getRefreshRate();
        m2.j("MicroMsg.DeviceSupportTask", "checkScreenFPS:" + deviceSupportStruct.f53081r, null);
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        o.g(context, "context");
        super.onAccountInitialized(context);
        boolean z16 = true;
        if (((oy1.e) ((e0) bv4.n0.c(e0.class))).Na(c0.clicfg_android_device_support, true)) {
            ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).aa();
            long jP = this.f255089d.p("MicroMsg.DeviceSupportTask", 0L);
            if (!v9.f182561c) {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                z16 = false;
            }
            if (z16 || System.currentTimeMillis() - jP > 86400000) {
                this.f255089d.y("MicroMsg.DeviceSupportTask", System.currentTimeMillis());
                ((t0) t0.f344539d).g(new c(this, context));
            }
        }
    }
}
