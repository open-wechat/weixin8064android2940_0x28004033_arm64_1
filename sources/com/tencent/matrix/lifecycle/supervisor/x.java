package com.tencent.matrix.lifecycle.supervisor;

import android.app.Application;
import android.os.IBinder;
import android.os.IInterface;
import com.tencent.matrix.lifecycle.IForegroundStatefulOwner;
import com.tencent.matrix.lifecycle.IStatefulOwner;
import java.util.Map;

/* loaded from: classes11.dex */
public final class x implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a0 f34301d;

    /* renamed from: e */
    public final /* synthetic */ IBinder f34302e;

    public x(a0 a0Var, IBinder iBinder) {
        this.f34301d = a0Var;
        this.f34302e = iBinder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SupervisorPacemaker.f34217d.getClass();
        j hVar = null;
        if (SupervisorPacemaker.f34216c != null) {
            IForegroundStatefulOwner iForegroundStatefulOwner = com.tencent.matrix.lifecycle.owners.f0.f34146o;
            com.tencent.matrix.lifecycle.k kVar = SupervisorPacemaker.f34216c;
            kotlin.jvm.internal.o.d(kVar);
            iForegroundStatefulOwner.removeObserver(kVar);
            SupervisorPacemaker.f34216c = null;
            vi.j.c(d0.f34247k.b(), "pacemaker: uninstall pacemaker", new Object[0]);
        }
        SubordinatePacemaker.f34213e.a(this.f34301d.f34231d);
        d0 d0Var = d0.f34247k;
        IBinder iBinder = this.f34302e;
        int i16 = i.f34255d;
        if (iBinder != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.tencent.matrix.lifecycle.supervisor.ISupervisorProxy");
            hVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof j)) ? new h(iBinder) : (j) iInterfaceQueryLocalInterface;
        }
        d0Var.getClass();
        d0.f34242f = hVar;
        String strB = d0Var.b();
        StringBuilder sb6 = new StringBuilder("on Supervisor Connected ");
        d0Var.getClass();
        sb6.append(d0.f34242f);
        vi.j.c(strB, sb6.toString(), new Object[0]);
        com.tencent.matrix.lifecycle.owners.f0.f34155x.h(new w());
        d0Var.getClass();
        j jVar = d0.f34242f;
        if (jVar != null) {
            String strB2 = d0Var.b();
            StringBuilder sb7 = new StringBuilder("supervisor is ");
            d0Var.getClass();
            sb7.append(d0.f34242f);
            String string = sb7.toString();
            try {
                ProcessToken[] processTokenArrA = DispatcherStateOwner.Companion.a(this.f34301d.f34231d);
                oh5.g gVar = v.f34291a;
                Application app = this.f34301d.f34231d;
                kotlin.jvm.internal.o.g(app, "app");
                jVar.v6(processTokenArrA, new r(app));
            } catch (Throwable th6) {
                vi.j.d(strB2, th6, string, new Object[0]);
            }
        }
        c cVar = DispatcherStateOwner.Companion;
        d0.f34247k.getClass();
        Application application = d0.f34239c;
        kotlin.jvm.internal.o.d(application);
        cVar.getClass();
        for (Map.Entry entry : DispatcherStateOwner.dispatchOwners.entrySet()) {
            DispatcherStateOwner dispatcherStateOwner = (DispatcherStateOwner) entry.getValue();
            com.tencent.matrix.lifecycle.k kVar2 = dispatcherStateOwner.attachedObserver;
            if (kVar2 != null) {
                dispatcherStateOwner.getAttachedSource().removeObserver(kVar2);
            }
            dispatcherStateOwner.attachedObserver = new a(entry, application);
            IStatefulOwner attachedSource = dispatcherStateOwner.getAttachedSource();
            com.tencent.matrix.lifecycle.k kVar3 = dispatcherStateOwner.attachedObserver;
            kotlin.jvm.internal.o.d(kVar3);
            attachedSource.observeForever(kVar3);
        }
        vi.j.c(d0.f34247k.b(), "DispatcherStateOwners attached", new Object[0]);
    }
}
