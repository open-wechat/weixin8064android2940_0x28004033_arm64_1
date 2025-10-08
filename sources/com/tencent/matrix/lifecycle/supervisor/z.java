package com.tencent.matrix.lifecycle.supervisor;

import android.app.Application;
import android.content.ComponentName;
import android.content.IntentFilter;
import android.os.Build;
import com.tencent.matrix.lifecycle.IForegroundStatefulOwner;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public final class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a0 f34309d;

    /* renamed from: e */
    public final /* synthetic */ ComponentName f34310e;

    public z(a0 a0Var, ComponentName componentName) {
        this.f34309d = a0Var;
        this.f34310e = componentName;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vi.j.b(d0.f34247k.b(), "onServiceDisconnected " + this.f34310e, new Object[0]);
        d0.f34242f = null;
        com.tencent.matrix.lifecycle.owners.f0.f34155x.h(null);
        DispatcherStateOwner.Companion.getClass();
        Iterator it = DispatcherStateOwner.dispatchOwners.entrySet().iterator();
        while (it.hasNext()) {
            DispatcherStateOwner dispatcherStateOwner = (DispatcherStateOwner) ((Map.Entry) it.next()).getValue();
            com.tencent.matrix.lifecycle.k kVar = dispatcherStateOwner.attachedObserver;
            if (kVar != null) {
                dispatcherStateOwner.getAttachedSource().removeObserver(kVar);
            }
            dispatcherStateOwner.attachedObserver = null;
        }
        d0 d0Var = d0.f34247k;
        vi.j.c(d0Var.b(), "DispatcherStateOwners detached", new Object[0]);
        SupervisorPacemaker.f34217d.a(this.f34309d.f34231d);
        a0 a0Var = this.f34309d;
        String strB = d0Var.b();
        try {
            this.f34309d.f34231d.unbindService(a0Var);
        } catch (Throwable th6) {
            vi.j.d(strB, th6, "", new Object[0]);
        }
        a0 a0Var2 = this.f34309d;
        try {
            a0Var2.f34231d.bindService(a0Var2.f34232e, a0Var2, 32);
            vi.j.b(d0.f34247k.b(), "rebound supervisor", new Object[0]);
        } catch (Throwable th7) {
            d0 d0Var2 = d0.f34247k;
            vi.j.d(d0Var2.b(), th7, "rebound supervisor failed", new Object[0]);
            SubordinatePacemaker subordinatePacemaker = SubordinatePacemaker.f34213e;
            Application context = this.f34309d.f34231d;
            y yVar = new y(this);
            subordinatePacemaker.getClass();
            kotlin.jvm.internal.o.g(context, "context");
            if (SubordinatePacemaker.f34211c != null) {
                vi.j.b(d0Var2.b(), "SubordinatePacemaker: already installed", new Object[0]);
                return;
            }
            if (d0Var2.d()) {
                return;
            }
            SubordinatePacemaker.f34212d = yVar;
            String packageName = vi.m.f381934b;
            if (packageName == null) {
                packageName = context.getPackageName();
                vi.m.f381934b = packageName;
            }
            SubordinatePacemaker.f34209a = packageName;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("SUPERVISOR_INSTALLED");
            if (Build.VERSION.SDK_INT < 33 || context.getApplicationInfo().targetSdkVersion < 34) {
                context.registerReceiver(subordinatePacemaker, intentFilter, (String) ((oh5.n) SubordinatePacemaker.f34210b).getValue(), null);
            } else {
                context.registerReceiver(subordinatePacemaker, intentFilter, (String) ((oh5.n) SubordinatePacemaker.f34210b).getValue(), null, 4);
            }
            SubordinatePacemaker.f34211c = new g0(yVar);
            IForegroundStatefulOwner iForegroundStatefulOwner = com.tencent.matrix.lifecycle.owners.f0.f34146o;
            com.tencent.matrix.lifecycle.k kVar2 = SubordinatePacemaker.f34211c;
            kotlin.jvm.internal.o.d(kVar2);
            iForegroundStatefulOwner.observeForever(kVar2);
        }
    }
}
