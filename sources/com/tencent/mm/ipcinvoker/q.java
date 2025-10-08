package com.tencent.mm.ipcinvoker;

import android.content.ServiceConnection;
import android.os.Handler;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class q {

    /* renamed from: g */
    public static volatile q f64385g;

    /* renamed from: h */
    public static c0 f64386h;

    /* renamed from: i */
    public static ThreadLocal f64387i;

    /* renamed from: b */
    public final Handler f64389b;

    /* renamed from: d */
    public final Map f64391d;

    /* renamed from: e */
    public final Map f64392e;

    /* renamed from: f */
    public final Map f64393f;

    /* renamed from: a */
    public final Map f64388a = new HashMap();

    /* renamed from: c */
    public final Map f64390c = new ConcurrentHashMap();

    public q() {
        r0 r0Var = r0.f64395b;
        this.f64389b = new Handler(r0.f64397d.getLooper());
        this.f64391d = new HashMap();
        this.f64393f = new HashMap();
        this.f64392e = new HashMap();
    }

    public static q b() {
        if (f64385g == null) {
            synchronized (q.class) {
                if (f64385g == null) {
                    f64385g = new q();
                }
            }
        }
        return f64385g;
    }

    /* JADX WARN: Removed duplicated region for block: B:272:0x020c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ue0.c a(java.lang.String r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 573
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ipcinvoker.q.a(java.lang.String, boolean):ue0.c");
    }

    public void c(String str) {
        p pVar;
        if (y.b(str)) {
            af0.c.b("IPC.IPCBridgeManager", "the same process(%s), do not need to release IPCBridge.", str);
            return;
        }
        synchronized (this.f64390c) {
            pVar = (p) ((ConcurrentHashMap) this.f64390c).get(str);
        }
        if (pVar == null) {
            af0.c.b("IPC.IPCBridgeManager", "releaseIPCBridge(%s) failed, IPCBridgeWrapper is null.", str);
            return;
        }
        try {
            if (pVar.f64383c) {
                synchronized (pVar) {
                    pVar.f64383c = false;
                    pVar.notifyAll();
                }
            }
            ServiceConnection serviceConnection = pVar.f64382b;
            if (serviceConnection == null) {
                af0.c.b("IPC.IPCBridgeManager", "releaseIPCBridge(%s) failed, ServiceConnection is null.", str);
                synchronized (this.f64390c) {
                    ((ConcurrentHashMap) this.f64390c).remove(str, pVar);
                }
                synchronized (pVar) {
                    pVar.f64381a = null;
                    pVar.f64383c = false;
                    pVar.f64382b = null;
                }
                return;
            }
            try {
                af0.c.b("IPC.IPCBridgeManager", "unbind service for proc: " + str, new Object[0]);
                af0.c.b("IPC.IPCBridgeManager", "unbind bw(%s) conn(%s)", Integer.valueOf(pVar.hashCode()), Integer.valueOf(serviceConnection.hashCode()));
                nh5.a.d("IPCInvoker not initialize.", y.f64468a);
                y.f64468a.unbindService(serviceConnection);
            } catch (Exception e16) {
                af0.c.a("IPC.IPCBridgeManager", "unbindService(%s) error, %s", str, Log.getStackTraceString(e16));
            }
            synchronized (this.f64390c) {
                ((ConcurrentHashMap) this.f64390c).remove(str, pVar);
            }
            synchronized (pVar) {
                pVar.f64381a = null;
                pVar.f64383c = false;
                pVar.f64382b = null;
            }
        } catch (Throwable th6) {
            synchronized (this.f64390c) {
                ((ConcurrentHashMap) this.f64390c).remove(str, pVar);
                synchronized (pVar) {
                    pVar.f64381a = null;
                    pVar.f64383c = false;
                    pVar.f64382b = null;
                    throw th6;
                }
            }
        }
    }
}
