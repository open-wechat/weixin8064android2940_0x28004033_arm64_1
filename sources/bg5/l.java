package bg5;

import android.content.Context;
import com.tencent.cso.CsoLoader;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.xweb.pinus.sdk.JNIUtils;
import com.tencent.xweb.u1;
import gg5.t0;
import gg5.t3;
import gg5.w3;
import java.io.File;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class l {

    /* renamed from: c */
    public ClassLoader f15786c;

    /* renamed from: a */
    public boolean f15784a = false;

    /* renamed from: b */
    public boolean f15785b = false;

    /* renamed from: d */
    public long f15787d = -1;

    /* renamed from: e */
    public Boolean f15788e = null;

    public l(i iVar) {
    }

    public Class a(String str) {
        try {
            ClassLoader classLoaderB = b();
            if (classLoaderB == null) {
                w3.g("PinusStandAloneChannel", "getBridgeClass, classloader is null");
                return null;
            }
            return classLoaderB.loadClass("com.tencent.xweb.pinus." + str);
        } catch (Throwable th6) {
            w3.g("PinusStandAloneChannel", "getBridgeClass failed, class:" + str + ", error:" + th6);
            return null;
        }
    }

    public synchronized ClassLoader b() {
        ClassLoader classLoader = this.f15786c;
        if (classLoader != null) {
            return classLoader;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f15786c = u1.b(XWalkEnvironment.d());
            this.f15787d = System.currentTimeMillis() - jCurrentTimeMillis;
            w3.a("PinusStandAloneChannel", "getClassLoader, classLoader:" + this.f15786c + ", costTime:" + this.f15787d);
            return this.f15786c;
        } catch (Throwable th6) {
            w3.d("PinusStandAloneChannel", "getClassLoader error", th6);
            return null;
        }
    }

    public synchronized boolean c(boolean z16, boolean z17) {
        Object objB;
        boolean z18;
        if (this.f15784a) {
            w3.g("PinusStandAloneChannel", "initChannels, already inited, result:" + this.f15785b);
            return this.f15785b;
        }
        this.f15785b = false;
        dg5.p pVar = new dg5.p();
        pVar.f211266d = System.currentTimeMillis();
        pVar.f211263a = 4;
        int iD = XWalkEnvironment.d();
        pVar.f211264b = iD;
        pVar.f211265c = z16;
        w3.a("PinusStandAloneChannel", "initChannels, isStandAloneMode:" + z16 + ", apkVersion:" + iD);
        if (z16) {
            t0.e(1749L, 59L, 1L);
        } else {
            t0.e(1749L, 61L, 1L);
        }
        if (iD == -1) {
            pVar.a(2);
            t0.e(1749L, 49L, 1L);
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ClassLoader classLoaderB = b();
        if (classLoaderB == null) {
            pVar.a(3);
            w3.a("PinusStandAloneChannel", "initChannels, create class loader failed");
            t0.e(1749L, 50L, 1L);
            return false;
        }
        pVar.f211270h = System.currentTimeMillis() - jCurrentTimeMillis;
        pVar.f211276n = this.f15787d;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (!k(classLoaderB)) {
            JNIUtils.setClassLoader(classLoaderB);
        }
        pVar.f211277o = System.currentTimeMillis() - jCurrentTimeMillis2;
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        boolean zD = d();
        w3.a("PinusStandAloneChannel", "initChannels, initCoreBridgeResult:" + zD);
        if (!zD) {
            pVar.a(4);
            t0.e(1749L, 51L, 1L);
            return false;
        }
        pVar.f211271i = System.currentTimeMillis() - jCurrentTimeMillis3;
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        if (z16) {
            try {
                objB = new gg5.j0(a("PSCoreBridge"), "isSupportStandAloneMode", new Class[0]).b(new Object[0]);
            } catch (Throwable th6) {
                w3.d("PinusStandAloneChannel", "isSupportStandAloneMode error", th6);
            }
            boolean zBooleanValue = objB instanceof Boolean ? ((Boolean) objB).booleanValue() : false;
            w3.a("PinusStandAloneChannel", "initChannels, isSupportStandAloneMode:" + zBooleanValue);
            if (!zBooleanValue) {
                t0.e(1749L, 58L, 1L);
                w3.a("PinusStandAloneChannel", "initChannels, enable fullscreen video try runtime:" + z17);
                return z17;
            }
            boolean zJ = j(true);
            w3.a("PinusStandAloneChannel", "initChannels, setStandAloneModeResult:" + zJ);
            if (!zJ) {
                pVar.a(5);
                t0.e(1749L, 57L, 1L);
                return false;
            }
        } else {
            w3.a("PinusStandAloneChannel", "initChannels, setStandAloneModeResult:" + j(false));
            h();
            w3.a("PinusStandAloneChannel", "initChannels, loadLibraryResult:true");
            if (new File(t3.b(XWalkEnvironment.d())).exists()) {
                w3.f("PinusStandAloneChannel", "pinus core apk matched");
                z18 = true;
            } else {
                w3.c("PinusStandAloneChannel", "checkCoreApk, apk not exists");
                z18 = false;
            }
            if (!z18) {
                pVar.a(5);
                t0.e(1749L, 55L, 1L);
                return false;
            }
            pVar.f211272j = System.currentTimeMillis() - jCurrentTimeMillis4;
        }
        long jCurrentTimeMillis5 = System.currentTimeMillis();
        boolean zF = f();
        w3.a("PinusStandAloneChannel", "initChannels, initNotifyChannelResult:" + zF);
        if (!zF) {
            t0.e(1749L, 52L, 1L);
        }
        pVar.f211273k = System.currentTimeMillis() - jCurrentTimeMillis5;
        long jCurrentTimeMillis6 = System.currentTimeMillis();
        w3.f("PinusStandAloneChannel", "initRuntimeToSdkChannel start");
        g(80005, new Object[]{new com.tencent.xweb.k0()});
        w3.a("PinusStandAloneChannel", "initChannels, initRuntimeToSdkChannelResult:true");
        pVar.f211274l = System.currentTimeMillis() - jCurrentTimeMillis6;
        long jCurrentTimeMillis7 = System.currentTimeMillis();
        boolean zE = e();
        w3.a("PinusStandAloneChannel", "initChannels, initLogChannelResult:" + zE);
        if (!zE) {
            t0.e(1749L, 54L, 1L);
        }
        pVar.f211275m = System.currentTimeMillis() - jCurrentTimeMillis7;
        this.f15784a = true;
        this.f15785b = true;
        if (z16) {
            t0.e(1749L, 60L, 1L);
        } else {
            t0.e(1749L, 62L, 1L);
        }
        pVar.a(1);
        w3.f("PinusStandAloneChannel", "###### initChannels, costTime:" + pVar.f211268f);
        return this.f15785b;
    }

    public final boolean d() {
        w3.f("PinusStandAloneChannel", "initCoreBridge start");
        try {
            new gg5.j0(a("PSCoreBridge"), APMidasPluginInfo.LAUNCH_INTERFACE_INIT, Context.class, Object.class).b(null, this);
            return true;
        } catch (Throwable th6) {
            w3.d("PinusStandAloneChannel", "initCoreBridge error", th6);
            return false;
        }
    }

    public final boolean e() {
        w3.f("PinusStandAloneChannel", "initLogChannel start");
        try {
            new gg5.j0(a("PSViewDelegate"), "setLogCallBack", Object.class).b(new j(this));
            return true;
        } catch (Throwable th6) {
            w3.d("PinusStandAloneChannel", "setLogCallBack error", th6);
            return false;
        }
    }

    public final boolean f() {
        w3.f("PinusStandAloneChannel", "initNotifyChannel start");
        try {
            new gg5.j0(a("PSViewDelegate"), "setNotifyCallBackChannel", Object.class).b(new i(this));
            return true;
        } catch (Throwable th6) {
            w3.d("PinusStandAloneChannel", "setNotifyCallBackChannel error", th6);
            return false;
        }
    }

    public Object g(int i16, Object[] objArr) {
        try {
            return new gg5.j0(a("PSViewDelegate"), "invokeRuntimeChannel", Integer.TYPE, Object[].class).b(Integer.valueOf(i16), objArr);
        } catch (ClassCircularityError e16) {
            w3.c("PinusStandAloneChannel", "invokeRuntimeChannel ClassCircularityError:" + e16);
            t0.e(938L, 90L, 1L);
            return null;
        } catch (RuntimeException e17) {
            w3.c("PinusStandAloneChannel", "invokeRuntimeChannel RuntimeException:" + e17);
            t0.e(938L, 89L, 1L);
            return null;
        } catch (Throwable th6) {
            w3.d("PinusStandAloneChannel", "invokeRuntimeChannel error", th6);
            t0.e(938L, 91L, 1L);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x00e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean h() {
        /*
            Method dump skipped, instructions count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bg5.l.h():boolean");
    }

    public final void i() {
        try {
            String strF = t3.f(XWalkEnvironment.d());
            StringBuilder sb6 = new StringBuilder("loadNativeLibrary, path:");
            sb6.append(strF);
            String str = File.separator;
            sb6.append(str);
            sb6.append("libxwebcore.so");
            w3.f("PinusStandAloneChannel", sb6.toString());
            CsoLoader.g(strF + str + "libxwebcore.so");
        } catch (Error e16) {
            w3.c("PinusStandAloneChannel", "loadNativeLibraryInternal, error:" + e16);
            throw new RuntimeException(e16);
        }
    }

    public final boolean j(boolean z16) {
        try {
            new gg5.j0(a("PSCoreBridge"), "setStandAloneMode", Boolean.TYPE).b(Boolean.valueOf(z16));
            return true;
        } catch (Throwable th6) {
            w3.d("PinusStandAloneChannel", "setStandAloneMode error", th6);
            return false;
        }
    }

    public boolean k(ClassLoader classLoader) {
        if (this.f15788e == null) {
            boolean zBooleanValue = false;
            try {
                gg5.j0 j0Var = new gg5.j0((Class) classLoader.loadClass("com.tencent.xweb.pinus.PSViewDelegate"), "supportLoadXWebLibrary", new Class[0]);
                if (j0Var.f246961e == null) {
                    w3.f("PinusStandAloneChannel", "supportLoadXWebLibraryInRuntime, no such method");
                } else {
                    Object objB = j0Var.b(new Object[0]);
                    if (objB instanceof Boolean) {
                        w3.f("PinusStandAloneChannel", "supportLoadXWebLibraryInRuntime, result:" + objB);
                        zBooleanValue = ((Boolean) objB).booleanValue();
                    } else {
                        w3.f("PinusStandAloneChannel", "supportLoadXWebLibraryInRuntime, result:false");
                    }
                }
            } catch (Exception e16) {
                w3.d("PinusStandAloneChannel", "supportLoadXWebLibraryInRuntime, error", e16);
            }
            this.f15788e = Boolean.valueOf(zBooleanValue);
        }
        return this.f15788e.booleanValue();
    }
}
