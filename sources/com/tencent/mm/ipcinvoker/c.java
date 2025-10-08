package com.tencent.mm.ipcinvoker;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.tencent.mm.plugin.appbrand.appusage.n1;
import com.tencent.mm.plugin.appbrand.appusage.o1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

/* loaded from: classes6.dex */
public class c implements r, xe0.a {

    /* renamed from: d, reason: collision with root package name */
    public ue0.f f64336d;

    /* renamed from: e, reason: collision with root package name */
    public final List f64337e = new LinkedList();

    public c(ue0.f fVar) throws RemoteException {
        this.f64336d = fVar;
        if (fVar != null) {
            af0.c.b("IPC.IPCInvokeCallbackProxy", "keep ref of callback(%s)", Integer.valueOf(fVar.hashCode()));
            Set set = ye0.a.f435040a;
            synchronized (set) {
                ((HashSet) set).add(fVar);
            }
            final int iHashCode = fVar.hashCode();
            try {
                this.f64336d.asBinder().linkToDeath(new IBinder.DeathRecipient() { // from class: com.tencent.mm.ipcinvoker.c$$a
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() {
                        try {
                            af0.c.b("IPC.IPCInvokeCallbackProxy", "binderDied(%s)", Integer.valueOf(iHashCode));
                        } catch (Exception e16) {
                            af0.c.b("IPC.IPCInvokeCallbackProxy", "DeathRecipient %s", e16.getMessage());
                        }
                    }
                }, 0);
            } catch (RemoteException e16) {
                af0.c.b("IPC.IPCInvokeCallbackProxy", "%s", e16.getMessage());
            }
        }
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Parcelable parcelable = (Parcelable) obj;
        ue0.f fVar = this.f64336d;
        if (fVar == null) {
            return;
        }
        try {
            af0.c.b("IPC.IPCInvokeCallbackProxy", "onCallback(%d) invoke", Integer.valueOf(fVar.hashCode()));
            af0.c.b("IPC.IPCInvokeCallbackProxy", "onCallback(%d), isBinderAlive:%b, pingBinder:%b", Integer.valueOf(this.f64336d.hashCode()), Boolean.valueOf(this.f64336d.asBinder().isBinderAlive()), Boolean.valueOf(this.f64336d.asBinder().pingBinder()));
        } catch (Exception e16) {
            af0.c.b("IPC.IPCInvokeCallbackProxy", "onCallback %s", e16.getMessage());
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putParcelable("__remote_task_result_data", parcelable);
            this.f64336d.f(bundle);
        } catch (RemoteException e17) {
            af0.c.a("IPC.IPCInvokeCallbackProxy", "%s", Log.getStackTraceString(e17));
            if (this.f64337e.isEmpty()) {
                return;
            }
            synchronized (this.f64337e) {
                Iterator it = new LinkedList(this.f64337e).iterator();
                while (it.hasNext()) {
                    o1 o1Var = (o1) ((xe0.b) it.next());
                    o1Var.getClass();
                    if (e17 instanceof DeadObjectException) {
                        new q3(Looper.myLooper()).post(new n1(o1Var));
                    } else {
                        if (e17 instanceof RuntimeException) {
                            throw ((RuntimeException) e17);
                        }
                        m2.e("MicroMsg.AppBrandLocalUsageStorageIPCImpl", "onExceptionOccur(%s)", Log.getStackTraceString(e17));
                    }
                }
            }
        }
    }

    @Override // xe0.a
    public void c(xe0.b bVar) {
        if (bVar == null) {
            return;
        }
        synchronized (this.f64337e) {
            if (((LinkedList) this.f64337e).contains(bVar)) {
                return;
            }
            ((LinkedList) this.f64337e).add(bVar);
        }
    }

    public void finalize() throws Throwable {
        try {
            if (this.f64336d != null) {
                r0.a(new d(this.f64336d));
                this.f64336d = null;
            }
        } finally {
            try {
            } finally {
            }
        }
    }
}
