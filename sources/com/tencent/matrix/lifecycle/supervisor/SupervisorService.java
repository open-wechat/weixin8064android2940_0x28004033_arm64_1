package com.tencent.matrix.lifecycle.supervisor;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import com.tencent.matrix.lifecycle.StatefulOwner;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/matrix/lifecycle/supervisor/SupervisorService;", "Landroid/app/Service;", "<init>", "()V", "com/tencent/matrix/lifecycle/supervisor/m0", "RemoteProcessLifecycleProxy", "com/tencent/matrix/lifecycle/supervisor/r0", "matrix-android-lib_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes11.dex */
public final class SupervisorService extends Service {

    /* renamed from: i */
    public static volatile boolean f34218i = false;

    /* renamed from: m */
    public static volatile boolean f34219m = false;

    /* renamed from: n */
    public static volatile String f34220n = "";

    /* renamed from: o */
    public static int f34221o;

    /* renamed from: p */
    public static volatile SupervisorService f34222p;

    /* renamed from: q */
    public static final m0 f34223q = new m0(null);

    /* renamed from: g */
    public di5.q f34227g;

    /* renamed from: d */
    public final Handler f34224d = com.tencent.matrix.lifecycle.q0.f34198f.a();

    /* renamed from: e */
    public final r0 f34225e = new r0();

    /* renamed from: f */
    public final oh5.g f34226f = oh5.h.b(oh5.i.f319903d, s0.f34285d);

    /* renamed from: h */
    public final z0 f34228h = new z0(this);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016R\u0017\u0010\t\u001a\u00020\b8\u0006\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/matrix/lifecycle/supervisor/SupervisorService$RemoteProcessLifecycleProxy;", "Lcom/tencent/matrix/lifecycle/StatefulOwner;", "", "state", "Loh5/f0;", "onStateChanged", "", "toString", "Lcom/tencent/matrix/lifecycle/supervisor/ProcessToken;", "token", "Lcom/tencent/matrix/lifecycle/supervisor/ProcessToken;", "getToken", "()Lcom/tencent/matrix/lifecycle/supervisor/ProcessToken;", "<init>", "(Lcom/tencent/matrix/lifecycle/supervisor/ProcessToken;)V", "Companion", "com/tencent/matrix/lifecycle/supervisor/o0", "matrix-android-lib_release"}, k = 1, mv = {1, 4, 2})
    public static final class RemoteProcessLifecycleProxy extends StatefulOwner {
        public static final o0 Companion = new o0(null);
        private static final oh5.g processProxies$delegate = oh5.h.a(n0.f34273d);
        private final ProcessToken token;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RemoteProcessLifecycleProxy(ProcessToken token) {
            super(false, 1, null);
            kotlin.jvm.internal.o.g(token, "token");
            this.token = token;
            DispatcherStateOwner.Companion.getClass();
            String name = token.f34207g;
            kotlin.jvm.internal.o.g(name, "name");
            DispatcherStateOwner dispatcherStateOwner = (DispatcherStateOwner) DispatcherStateOwner.dispatchOwners.get(name);
            if (dispatcherStateOwner != null) {
                dispatcherStateOwner.addSourceOwner(this);
            }
        }

        public final ProcessToken getToken() {
            return this.token;
        }

        public final void onStateChanged(boolean z16) {
            if (z16) {
                turnOn();
            } else {
                turnOff();
            }
        }

        public String toString() {
            return "OwnerProxy_" + this.token.f34207g + '_' + active() + '@' + hashCode() + '_' + this.token.f34206f + '_' + this.token.f34205e;
        }
    }

    public static final String a(SupervisorService supervisorService, ConcurrentLinkedQueue concurrentLinkedQueue) {
        supervisorService.getClass();
        Iterator it = concurrentLinkedQueue.iterator();
        kotlin.jvm.internal.o.f(it, "iterator()");
        if (!it.hasNext()) {
            return "[]";
        }
        StringBuilder sb6 = new StringBuilder("[");
        while (true) {
            ProcessToken processToken = (ProcessToken) it.next();
            sb6.append(processToken.f34205e + '-' + processToken.f34206f);
            if (!it.hasNext()) {
                sb6.append(']');
                String string = sb6.toString();
                kotlin.jvm.internal.o.f(string, "sb.append(']').toString()");
                return string;
            }
            sb6.append(", ");
        }
    }

    public final ConcurrentLinkedQueue b() {
        return (ConcurrentLinkedQueue) this.f34226f.getValue();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        vi.j.c("Matrix.ProcessSupervisor.Service", "onBind", new Object[0]);
        return this.f34228h;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        f34219m = false;
        vi.j.c("Matrix.ProcessSupervisor.Service", "onCreate", new Object[0]);
        f34218i = true;
        f34222p = this;
        d0.f34247k.getClass();
        j0 j0Var = d0.f34240d;
        if (j0Var == null || true != j0Var.f34257a) {
            vi.j.b("Matrix.ProcessSupervisor.Service", "onCreate: supervisor was disabled", new Object[0]);
            return;
        }
        c cVar = DispatcherStateOwner.Companion;
        a1 a1Var = new a1(this);
        cVar.getClass();
        for (Map.Entry entry : DispatcherStateOwner.dispatchOwners.entrySet()) {
            ((DispatcherStateOwner) entry.getValue()).observeForever(new b(entry, a1Var));
        }
        SubordinatePacemaker subordinatePacemaker = SubordinatePacemaker.f34213e;
        Context applicationContext = getApplicationContext();
        kotlin.jvm.internal.o.f(applicationContext, "applicationContext");
        subordinatePacemaker.getClass();
        String packageName = vi.m.f381934b;
        if (packageName == null) {
            packageName = applicationContext.getPackageName();
            vi.m.f381934b = packageName;
        }
        SubordinatePacemaker.f34209a = packageName;
        Intent intent = new Intent("SUPERVISOR_INSTALLED");
        if (Build.VERSION.SDK_INT >= 33 && applicationContext.getApplicationInfo().targetSdkVersion >= 34) {
            intent.setPackage(applicationContext.getPackageName());
        }
        applicationContext.sendBroadcast(intent, (String) ((oh5.n) SubordinatePacemaker.f34210b).getValue());
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        vi.j.b("Matrix.ProcessSupervisor.Service", "SupervisorService destroyed!!!", new Object[0]);
        v vVar = v.f34296f;
        p pVarC = vVar.c();
        pVarC.getClass();
        vi.j.b(v.a(vVar), "clear ProcessSubordinate.manager", new Object[0]);
        pVarC.c().clear();
        RemoteProcessLifecycleProxy.Companion.getClass();
        vi.j.b("Matrix.ProcessSupervisor.Service", "clear RemoteProcessLifecycleProxy", new Object[0]);
        Iterator it = ((ConcurrentHashMap) RemoteProcessLifecycleProxy.processProxies$delegate.getValue()).entrySet().iterator();
        while (it.hasNext()) {
            for (Map.Entry entry : ((Map) ((Map.Entry) it.next()).getValue()).entrySet()) {
                vi.j.b("Matrix.ProcessSupervisor.Service", "remove proxy " + ((String) entry.getKey()), new Object[0]);
                c cVar = DispatcherStateOwner.Companion;
                StatefulOwner owner = (StatefulOwner) entry.getValue();
                cVar.getClass();
                kotlin.jvm.internal.o.g(owner, "owner");
                vi.j.b(d0.f34247k.b(), "DispatcherStateOwner clearSourceOwners", new Object[0]);
                Set setEntrySet = DispatcherStateOwner.dispatchOwners.entrySet();
                kotlin.jvm.internal.o.f(setEntrySet, "dispatchOwners.entries");
                Iterator it5 = setEntrySet.iterator();
                while (it5.hasNext()) {
                    ((DispatcherStateOwner) ((Map.Entry) it5.next()).getValue()).removeSourceOwner(owner);
                }
            }
        }
        ((ConcurrentHashMap) RemoteProcessLifecycleProxy.processProxies$delegate.getValue()).clear();
        f34222p = null;
        f34219m = true;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i16, int i17) {
        return 2;
    }
}
