package ux2;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ConfigurationInfo;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.view.Display;
import android.view.WindowManager;
import b31.q;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.service.x4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import e65.u;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import rg0.j1;
import vn.i1;
import vn.t;
import vn.w0;
import wq4.bj5;
import wq4.cm3;
import wq4.d20;
import wq4.ed;
import wq4.eq;
import wq4.i16;
import wq4.pm0;
import wq4.rb4;
import wq4.vw2;
import wq4.w94;

/* loaded from: classes13.dex */
public class a implements a65.a {

    /* renamed from: a */
    public Context f376810a = null;

    public static String i(String str) {
        i1 i1VarD = null;
        try {
            try {
                i1VarD = i1.d(str, true);
                String strL = i1VarD.l();
                try {
                    i1VarD.q();
                } catch (Exception e16) {
                    m2.n("MicroMsg.TaskFindHardwareInfo", e16, "codec release exception", new Object[0]);
                }
                return strL;
            } catch (Throwable th6) {
                if (i1VarD != null) {
                    try {
                        i1VarD.q();
                    } catch (Exception e17) {
                        m2.n("MicroMsg.TaskFindHardwareInfo", e17, "codec release exception", new Object[0]);
                    }
                }
                throw th6;
            }
        } catch (Exception e18) {
            m2.n("MicroMsg.TaskFindHardwareInfo", e18, "hy: error in handle media codec", new Object[0]);
            if (i1VarD != null) {
                try {
                    i1VarD.q();
                } catch (Exception e19) {
                    m2.n("MicroMsg.TaskFindHardwareInfo", e19, "codec release exception", new Object[0]);
                }
            }
            return "undefined";
        }
    }

    public final void b() throws IOException {
        eq eqVar = new eq();
        eqVar.f398381f = Build.CPU_ABI;
        Map mapC = t.c();
        String str = (String) mapC.get("Processor");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        eqVar.f398379d = str;
        eqVar.f398382g = (String) mapC.get("model name");
        eqVar.f398383h = (String) mapC.get("Hardware");
        RandomAccessFile randomAccessFileB = null;
        try {
            try {
                randomAccessFileB = w6.B(z7.a("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq"), false);
                eqVar.f398380e = x8.O(randomAccessFileB.readLine(), -1) / 1000;
                try {
                    randomAccessFileB.close();
                } catch (IOException e16) {
                    m2.n("MicroMsg.TaskFindHardwareInfo", e16, "hy: error when close read cpu files", new Object[0]);
                }
            } catch (Throwable th6) {
                if (randomAccessFileB != null) {
                    try {
                        randomAccessFileB.close();
                    } catch (IOException e17) {
                        m2.n("MicroMsg.TaskFindHardwareInfo", e17, "hy: error when close read cpu files", new Object[0]);
                    }
                }
                throw th6;
            }
        } catch (IOException e18) {
            m2.n("MicroMsg.TaskFindHardwareInfo", e18, "hy: error when reading cpu frequency", new Object[0]);
            if (randomAccessFileB != null) {
                try {
                    randomAccessFileB.close();
                } catch (IOException e19) {
                    m2.n("MicroMsg.TaskFindHardwareInfo", e19, "hy: error when close read cpu files", new Object[0]);
                }
            }
        }
        tx2.a.b().a().f396557e = eqVar;
    }

    public final void c() {
        pm0 pm0Var = new pm0();
        pm0Var.f407457d = this.f376810a.getPackageManager().hasSystemFeature("android.hardware.bluetooth");
        pm0Var.f407458e = this.f376810a.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
        pm0Var.f407459f = this.f376810a.getPackageManager().hasSystemFeature("android.hardware.location.gps");
        pm0Var.f407460g = this.f376810a.getPackageManager().hasSystemFeature("android.hardware.camera.flash");
        pm0Var.f407461h = this.f376810a.getPackageManager().hasSystemFeature("android.hardware.camera.front");
        pm0Var.f407462i = this.f376810a.getPackageManager().hasSystemFeature("android.hardware.microphone");
        pm0Var.f407463m = this.f376810a.getPackageManager().hasSystemFeature("android.hardware.nfc");
        pm0Var.f407474x = this.f376810a.getPackageManager().hasSystemFeature("android.hardware.nfc.hce");
        pm0Var.f407464n = this.f376810a.getPackageManager().hasSystemFeature("android.hardware.nfc");
        pm0Var.f407465o = this.f376810a.getPackageManager().hasSystemFeature("android.hardware.fingerprint");
        pm0Var.f407466p = this.f376810a.getPackageManager().hasSystemFeature("android.hardware.telephony.cdma");
        pm0Var.f407467q = this.f376810a.getPackageManager().hasSystemFeature("android.hardware.telephony.gsm");
        pm0Var.f407468r = this.f376810a.getPackageManager().hasSystemFeature("android.software.sip");
        pm0Var.f407469s = this.f376810a.getPackageManager().hasSystemFeature("android.software.sip.voip");
        pm0Var.f407470t = this.f376810a.getPackageManager().hasSystemFeature("android.hardware.sensor.stepdetector");
        pm0Var.f407471u = this.f376810a.getPackageManager().hasSystemFeature("android.hardware.sensor.stepcounter");
        pm0Var.f407472v = this.f376810a.getPackageManager().hasSystemFeature("android.hardware.sensor.accelerometer");
        pm0Var.f407473w = this.f376810a.getPackageManager().hasSystemFeature("android.hardware.sensor.light");
        tx2.a.b().a().f396562m = pm0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        this.f376810a = (Context) obj;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            cm3 cm3VarK = k();
            if (cm3VarK != null) {
                tx2.a.b().f368003a = cm3VarK;
            } else {
                ed edVar = new ed();
                edVar.f398107d = w0.g(false);
                edVar.f398108e = Build.MANUFACTURER;
                edVar.f398109f = w0.m();
                edVar.f398110g = Build.VERSION.INCREMENTAL;
                tx2.a.b().a().f396556d = edVar;
                b();
                f();
                h();
                d();
                g();
                e();
                c();
                j();
            }
            m2.j("MicroMsg.TaskFindHardwareInfo", "hy: calc hardware using: %d ms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
            return tx2.a.b().a();
        } catch (Exception e16) {
            m2.n("MicroMsg.TaskFindHardwareInfo", e16, "hy: exception when find hardware info", new Object[0]);
            e65.b bVarC = u.c();
            if (bVarC != null) {
                bVarC.a(null);
            }
            return null;
        }
    }

    public final void d() {
        EGLDisplay eGLDisplayEglGetDisplay;
        boolean z16 = x8.f182599a;
        SystemClock.elapsedRealtime();
        ConfigurationInfo deviceConfigurationInfo = ((ActivityManager) this.f376810a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getDeviceConfigurationInfo();
        vw2 vw2Var = new vw2();
        int i16 = deviceConfigurationInfo.reqGlEsVersion;
        vw2Var.f412918d = i16 >= 131072;
        vw2Var.f412919e = i16 >= 196608;
        try {
            ((q) ((x4) n0.c(x4.class))).getClass();
            vw2Var.f412920f = ((ActivityManager) a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getDeviceConfigurationInfo().reqGlEsVersion >= 196608 && a3.f181960a.getPackageManager().hasSystemFeature("android.hardware.vulkan.version");
        } catch (Throwable th6) {
            m2.n("MicroMsg.TaskFindHardwareInfo", th6, "hy: error when retrieve vulkan support!", new Object[0]);
            vw2Var.f412920f = false;
        }
        try {
            eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        } catch (Throwable th7) {
            m2.n("MicroMsg.TaskFindHardwareInfo", th7, "hy: failed in getting info", new Object[0]);
        }
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            throw new RuntimeException("Unable to get EGL14 display");
        }
        int[] iArr = new int[1];
        int[] iArr2 = new int[1];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr2, 0)) {
            throw new RuntimeException("Unable to initialize EGL14");
        }
        vw2Var.f412921g = String.format("%d.%d", Integer.valueOf(iArr[0]), Integer.valueOf(iArr2[0]));
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr3 = new int[1];
        if (!EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344}, 0, eGLConfigArr, 0, 1, iArr3, 0) || iArr3[0] == 0) {
            throw new RuntimeException("Unable to choose EGLConfig");
        }
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 3, 12344}, 0);
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplayEglGetDisplay, eGLConfigArr[0], new int[]{12375, 1, 12374, 1, 12344}, 0);
        if (!EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext)) {
            throw new RuntimeException("Unable to make EGL context current");
        }
        String strGlGetString = GLES20.glGetString(7937);
        String strGlGetString2 = GLES20.glGetString(7938);
        String strGlGetString3 = GLES20.glGetString(35724);
        String strGlGetString4 = GLES20.glGetString(7939);
        String strGlGetString5 = GLES20.glGetString(7936);
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
        EGL14.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
        EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
        EGL14.eglTerminate(eGLDisplayEglGetDisplay);
        vw2Var.f412924m = strGlGetString;
        vw2Var.f412925n = strGlGetString2;
        vw2Var.f412926o = strGlGetString3;
        vw2Var.f412922h = strGlGetString4;
        vw2Var.f412923i = strGlGetString5;
        tx2.a.b().a().f396563n = vw2Var;
        SystemClock.elapsedRealtime();
    }

    public final void e() {
        d20 d20Var = new d20();
        d20Var.f396979d = i("video/avc");
        d20Var.f396980e = i("video/hevc");
        int codecCount = MediaCodecList.getCodecCount();
        LinkedList linkedList = new LinkedList();
        HashMap map = new HashMap();
        for (int i16 = 0; i16 < codecCount; i16++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i16);
            if (codecInfoAt.isEncoder()) {
                for (String str : codecInfoAt.getSupportedTypes()) {
                    Set hashSet = (Set) map.get(str.toLowerCase());
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(codecInfoAt.getName());
                    map.put(str.toLowerCase(), hashSet);
                }
            }
        }
        m2.j("MicroMsg.TaskFindHardwareInfo", "hy: allCodecNames: %s", map);
        for (Map.Entry entry : map.entrySet()) {
            rb4 rb4Var = new rb4();
            rb4Var.f408940d = (String) entry.getKey();
            LinkedList linkedList2 = new LinkedList();
            if (entry.getValue() != null) {
                linkedList2.addAll((Collection) entry.getValue());
            }
            rb4Var.f408941e = linkedList2;
            linkedList.add(rb4Var);
        }
        d20Var.f396981f = linkedList;
        tx2.a.b().a().f396561i = d20Var;
        LinkedList linkedList3 = d20Var.f396981f;
        if (linkedList3 != null) {
            linkedList3.size();
        }
    }

    public final void f() {
        ActivityManager activityManager = (ActivityManager) this.f376810a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        w94 w94Var = new w94();
        w94Var.f413216d = (int) ((memoryInfo.totalMem / 1024) / 1024);
        w94Var.f413217e = (int) ((memoryInfo.threshold / 1024) / 1024);
        w94Var.f413218f = ((ActivityManager) this.f376810a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getLargeMemoryClass();
        w94Var.f413219g = ((ActivityManager) this.f376810a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getMemoryClass();
        tx2.a.b().a().f396558f = w94Var;
    }

    public final void g() {
        Display defaultDisplay = ((WindowManager) this.f376810a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        int i16 = point.x;
        int i17 = point.y;
        bj5 bj5Var = new bj5();
        bj5Var.f395614d = i16 + "x" + i17;
        bj5Var.f395615e = (int) this.f376810a.getResources().getDisplayMetrics().density;
        tx2.a.b().a().f396560h = bj5Var;
    }

    public final void h() {
        StatFs statFs = new StatFs(vj0.b.f0());
        i16 i16Var = new i16();
        i16Var.f401253d = (int) ((statFs.getTotalBytes() / 1024) / 1024);
        i16Var.f401254e = Environment.getExternalStorageState().equals("mounted");
        tx2.a.b().a().f396559g = i16Var;
    }

    public final void j() {
        try {
            cm3 cm3VarA = tx2.a.b().a();
            if (cm3VarA != null) {
                if (cm3VarA.f396557e != null) {
                    j1.u().d().x(y2.USERINFO_HARDWARE_CPU_FREQUENCY_MHZ_INT_SYNC, Integer.valueOf(cm3VarA.f396557e.f398380e));
                }
                if (cm3VarA.f396558f != null) {
                    j1.u().d().x(y2.USERINFO_HARDWARE_MEMORY_IN_MB_INT_SYNC, Integer.valueOf(cm3VarA.f396558f.f413216d));
                }
                String str = String.format("%s#%s", "KEY_PREFIX", z.f182622g);
                m2.j("MicroMsg.TaskFindHardwareInfo", "hy: try saving hardware info with key %s", str);
                r4.H("HARDWARE_INFO_MMKV").D(str, cm3VarA.toByteArray());
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.TaskFindHardwareInfo", e16, "save hardware info to config storage exception", new Object[0]);
        }
    }

    public final cm3 k() {
        String str = String.format("%s#%s", "KEY_PREFIX", z.f182622g);
        m2.j("MicroMsg.TaskFindHardwareInfo", "hy: try parse hardware info from %s", str);
        byte[] bArrJ = r4.H("HARDWARE_INFO_MMKV").j(str);
        if (bArrJ == null) {
            m2.j("MicroMsg.TaskFindHardwareInfo", "hy: no former saved hardwareInfo", null);
            return null;
        }
        try {
            cm3 cm3Var = (cm3) new cm3().parseFrom(bArrJ);
            m2.j("MicroMsg.TaskFindHardwareInfo", "hy: got info from mmkv", null);
            return cm3Var;
        } catch (IOException unused) {
            m2.e("MicroMsg.TaskFindHardwareInfo", "hy: can not parse from mmkv data!", null);
            return null;
        } catch (ClassCastException unused2) {
            m2.e("MicroMsg.TaskFindHardwareInfo", "hy: can not parse to hardware info", null);
            return null;
        }
    }
}
