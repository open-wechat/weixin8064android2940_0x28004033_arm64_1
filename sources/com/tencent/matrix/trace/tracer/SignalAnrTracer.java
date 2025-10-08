package com.tencent.matrix.trace.tracer;

import android.app.ActivityManager;
import android.app.Application;
import android.os.Process;
import com.tencent.mapsdk.internal.rv;
import com.tencent.matrix.lifecycle.owners.f0;
import com.tencent.mm.app.v3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import ie0.a;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import ki.b;
import org.json.JSONException;
import org.json.JSONObject;
import pg.d;
import ql3.f;
import ri.a0;
import ri.g0;
import ri.w;
import ri.x;
import ri.z;
import vi.j;
import vi.m;
import yh.d0;

/* loaded from: classes11.dex */
public class SignalAnrTracer extends g0 {

    /* renamed from: e */
    public static long f34418e = 20000;

    /* renamed from: f */
    public static boolean f34419f = false;

    /* renamed from: g */
    public static String f34420g = "";

    /* renamed from: h */
    public static String f34421h = "";

    /* renamed from: i */
    public static x f34422i = null;

    /* renamed from: m */
    public static Application f34423m = null;

    /* renamed from: n */
    public static boolean f34424n = false;

    /* renamed from: o */
    public static boolean f34425o = false;

    /* renamed from: p */
    public static long f34426p = 0;

    /* renamed from: q */
    public static String f34427q = "";

    /* renamed from: r */
    public static String f34428r = "";

    /* renamed from: s */
    public static String f34429s = "";

    /* renamed from: t */
    public static String f34430t = "";

    /* renamed from: u */
    public static long f34431u;

    /* renamed from: v */
    public static long f34432v;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("trace-canary");
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/matrix/trace/tracer/SignalAnrTracer", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        System.loadLibrary((String) arrayList.get(0));
        a.f(obj, "com/tencent/matrix/trace/tracer/SignalAnrTracer", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    public SignalAnrTracer(Application application, String str, String str2) {
        f34425o = true;
        f34420g = str;
        f34421h = str2;
        f34423m = application;
    }

    public static boolean h() {
        try {
            j.c("SignalAnrTracer", "[checkErrorState] start", new Object[0]);
            Application application = f34423m;
            if (application == null) {
                application = d.d().f326958b;
            }
            List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = ((ActivityManager) application.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getProcessesInErrorState();
            if (processesInErrorState == null) {
                j.c("SignalAnrTracer", "[checkErrorState] procs == null", new Object[0]);
                return false;
            }
            for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                j.c("SignalAnrTracer", "[checkErrorState] found Error State proccessName = %s, proc.condition = %d", processErrorStateInfo.processName, Integer.valueOf(processErrorStateInfo.condition));
                if (processErrorStateInfo.uid != Process.myUid() && processErrorStateInfo.condition == 2) {
                    j.c("SignalAnrTracer", "maybe received other apps ANR signal", new Object[0]);
                    return false;
                }
                if (processErrorStateInfo.pid == Process.myPid() && processErrorStateInfo.condition == 2) {
                    j.c("SignalAnrTracer", "error sate longMsg = %s", processErrorStateInfo.longMsg);
                    return true;
                }
            }
            return false;
        } catch (Throwable th6) {
            j.b("SignalAnrTracer", "[checkErrorState] error : %s", th6.getMessage());
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void i(boolean r8) throws java.lang.NoSuchFieldException, java.lang.SecurityException {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "confirmRealAnr, isSigQuit = "
            r0.<init>(r1)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.String r3 = "SignalAnrTracer"
            vi.j.c(r3, r0, r2)
            java.lang.String r0 = "anrMessageString = "
            android.os.Looper r2 = android.os.Looper.getMainLooper()     // Catch: java.lang.Exception -> L6f
            android.os.MessageQueue r2 = r2.getQueue()     // Catch: java.lang.Exception -> L6f
            java.lang.Class r4 = r2.getClass()     // Catch: java.lang.Exception -> L6f
            java.lang.String r5 = "mMessages"
            java.lang.reflect.Field r4 = r4.getDeclaredField(r5)     // Catch: java.lang.Exception -> L6f
            r5 = 1
            r4.setAccessible(r5)     // Catch: java.lang.Exception -> L6f
            java.lang.Object r2 = r4.get(r2)     // Catch: java.lang.Exception -> L6f
            android.os.Message r2 = (android.os.Message) r2     // Catch: java.lang.Exception -> L6f
            if (r2 == 0) goto L71
            java.lang.String r4 = r2.toString()     // Catch: java.lang.Exception -> L6f
            com.tencent.matrix.trace.tracer.SignalAnrTracer.f34427q = r4     // Catch: java.lang.Exception -> L6f
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L6f
            r4.<init>(r0)     // Catch: java.lang.Exception -> L6f
            java.lang.String r0 = com.tencent.matrix.trace.tracer.SignalAnrTracer.f34427q     // Catch: java.lang.Exception -> L6f
            r4.append(r0)     // Catch: java.lang.Exception -> L6f
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> L6f
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch: java.lang.Exception -> L6f
            vi.j.c(r3, r0, r4)     // Catch: java.lang.Exception -> L6f
            long r2 = r2.getWhen()     // Catch: java.lang.Exception -> L6f
            r6 = 0
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 != 0) goto L5a
            goto L6f
        L5a:
            long r6 = android.os.SystemClock.uptimeMillis()     // Catch: java.lang.Exception -> L6f
            long r2 = r2 - r6
            com.tencent.matrix.trace.tracer.SignalAnrTracer.f34426p = r2     // Catch: java.lang.Exception -> L6f
            boolean r0 = com.tencent.matrix.trace.tracer.SignalAnrTracer.f34419f     // Catch: java.lang.Exception -> L6f
            if (r0 == 0) goto L68
            r6 = -2000(0xfffffffffffff830, double:NaN)
            goto L6a
        L68:
            r6 = -10000(0xffffffffffffd8f0, double:NaN)
        L6a:
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 >= 0) goto L6f
            goto L79
        L6f:
            r5 = r1
            goto L79
        L71:
            java.lang.String r0 = "mMessage is null"
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch: java.lang.Exception -> L6f
            vi.j.c(r3, r0, r2)     // Catch: java.lang.Exception -> L6f
            goto L6f
        L79:
            if (r5 == 0) goto L7f
            k(r1, r8)
            goto L8e
        L7f:
            java.lang.Thread r0 = new java.lang.Thread
            ri.v r1 = new ri.v
            r1.<init>(r8)
            java.lang.String r8 = "Check-ANR-State-Thread"
            r0.<init>(r1, r8)
            r0.start()
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.matrix.trace.tracer.SignalAnrTracer.i(boolean):void");
    }

    public static void j() {
        if (!f34425o) {
            j.b("SignalAnrTracer", "SignalAnrTracer has not been initialize", new Object[0]);
        } else if (f34421h.equals("")) {
            j.b("SignalAnrTracer", "PrintTraceFilePath has not been set", new Object[0]);
        } else {
            nativePrintTrace();
        }
    }

    public static void k(boolean z16, boolean z17) {
        x xVar;
        try {
            try {
                xVar = f34422i;
            } catch (JSONException e16) {
                j.b("SignalAnrTracer", "[JSONException error: %s", e16);
            }
            if (xVar == null) {
                b bVar = (b) d.d().a(b.class);
                if (bVar != null) {
                    String str = f0.f34153v;
                    JSONObject jSONObject = new JSONObject();
                    vi.d.d(jSONObject, d.d().f326958b);
                    if (z17) {
                        jSONObject.put("detail", mi.a.SIGNAL_ANR);
                        jSONObject.put("threadStack", f34429s);
                    } else {
                        jSONObject.put("detail", mi.a.SIGNAL_ANR_NATIVE_BACKTRACE);
                        jSONObject.put("threadStack", f34430t);
                    }
                    jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, str);
                    jSONObject.put("isProcessForeground", f34419f);
                    d0 d0Var = new d0();
                    d0Var.f436677b = "Trace_EvilMethod";
                    d0Var.f436679d = jSONObject;
                    bVar.d(d0Var);
                    j.b("SignalAnrTracer", "happens real ANR : %s ", jSONObject.toString());
                }
            } else if (z17) {
                ((v3) xVar).a(f34429s, f34427q, f34426p, z16, f34428r);
            } else {
                ((v3) xVar).c(f34430t, f34427q, f34426p, z16);
            }
        } finally {
            f34431u = System.currentTimeMillis();
        }
    }

    private static native void nativeFreeSignalAnrDetective();

    private static native void nativeInitSignalAnrDetective(String str, String str2);

    private static native void nativePrintTrace();

    private static void onANRDumpTrace() {
        z zVar;
        z zVar2;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File(f34420g)), rv.f32703b));
            try {
                a0 a0Var = new a0(null);
                HashMap map = a0Var.f345997d;
                LinkedList linkedList = a0Var.f345998e;
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    a0Var.d(line);
                    j.c("SignalAnrTracer", line, new Object[0]);
                }
                if (f34422i != null) {
                    if (a0Var.c()) {
                        x xVar = f34422i;
                        String str = a0Var.f345999f;
                        String str2 = "";
                        String str3 = (linkedList == null || linkedList.size() == 0 || (zVar2 = (z) map.get(Integer.valueOf(((z) linkedList.get(0)).f346098a))) == null) ? "" : zVar2.f346099b;
                        if (linkedList != null && linkedList.size() != 0 && (zVar = (z) map.get(Integer.valueOf(((z) linkedList.get(linkedList.size() - 1)).f346098a))) != null) {
                            str2 = zVar.f346099b;
                        }
                        ((v3) xVar).b(str, str3, str2, a0Var.b());
                    } else if (a0Var.f345999f.contains("android.os.MessageQueue.nativePollOnce")) {
                        x xVar2 = f34422i;
                        String str4 = a0Var.f345999f;
                        ((v3) xVar2).getClass();
                        f.INSTANCE.c(28391, str4, "", "", "", f0.f34153v, 10, com.tencent.mm.app.z.f51272c);
                    }
                }
                bufferedReader.close();
            } finally {
            }
        } catch (Throwable th6) {
            try {
                j.b("SignalAnrTracer", "printFileByLine failed e : " + th6.getMessage(), new Object[0]);
            } catch (Throwable th7) {
                j.b("SignalAnrTracer", "onANRDumpTrace error: %s", th7.getMessage());
            }
        }
    }

    private static synchronized void onANRDumped() {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        new Thread(new w(countDownLatch), "ANR-Dump-Thread").start();
        try {
            countDownLatch.await(f34418e, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
        }
    }

    private static void onNativeBacktraceDumped() throws NoSuchFieldException, SecurityException {
        j.c("SignalAnrTracer", "happens onNativeBacktraceDumped", new Object[0]);
        if (System.currentTimeMillis() - f34431u < 20000) {
            j.c("SignalAnrTracer", "report SIGQUIT recently, just return", new Object[0]);
            return;
        }
        f34430t = si.f.a();
        j.c("SignalAnrTracer", "happens onNativeBacktraceDumped, mainThreadStackTrace = " + f34429s, new Object[0]);
        i(false);
    }

    private static void onPrintTrace() {
        try {
            m.f("SignalAnrTracer", f34421h);
        } catch (Throwable th6) {
            j.b("SignalAnrTracer", "onPrintTrace error: %s", th6.getMessage());
        }
    }

    @Override // ri.g0
    public void d() {
        super.d();
        if (f34424n) {
            return;
        }
        nativeInitSignalAnrDetective(f34420g, f34421h);
        si.a aVar = si.a.INSTANCE;
        if (!aVar.f356498d) {
            aVar.f356498d = true;
        }
        f34424n = true;
    }

    @Override // ri.g0
    public void f() {
        super.f();
        nativeFreeSignalAnrDetective();
    }
}
