package com.tencent.mm.legacy.app;

import android.app.Application;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Application f64493d;

    public e(Application application) {
        this.f64493d = application;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (g.class) {
            if (!g.c()) {
                synchronized (g.class) {
                    g.f64496c = false;
                    g.b().remove("kLastCallOnStartClientVersion");
                    m2.s("MicroMsg.AccidentallyQuitMonitor", "[!] Process [%s] was quit accidentally last time, try to report it.", com.tencent.mm.app.z.f51272c);
                    Iterator it = ((ArrayList) g.f64499f).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            m2.s("MicroMsg.AccidentallyQuitMonitor", "[!] Process [%s] was quit accidentally last time and not handled by any handlers \uff01\uff01", com.tencent.mm.app.z.f51272c);
                            break;
                        }
                        f fVar = (f) it.next();
                        if (fVar.b()) {
                            fVar.a();
                            break;
                        }
                    }
                }
            } else {
                m2.j("MicroMsg.AccidentallyQuitMonitor", "[+] Process [%s] was quit normally last time, skip report.", com.tencent.mm.app.z.f51272c);
                synchronized (g.class) {
                    g.f64496c = false;
                    g.b().remove("kLastCallOnStartClientVersion");
                    synchronized (g.class) {
                        g.f64497d = false;
                        g.b().remove("kLastCallOnStopClientVersion");
                    }
                }
            }
        }
        this.f64493d.registerActivityLifecycleCallbacks(g.f64500g);
    }
}
