package com.tencent.mm.ipcinvoker;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class m implements ServiceConnection {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f64368d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f64369e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f64370f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f64371g;

    public m(q qVar, String str, p pVar, Context context) {
        this.f64371g = qVar;
        this.f64368d = str;
        this.f64369e = pVar;
        this.f64370f = context;
    }

    public final void a(String str) {
        LinkedList linkedList;
        af0.c.b("IPC.IPCBridgeManager", "%s(%s, tid : %s)", str, Integer.valueOf(this.f64369e.hashCode()), Long.valueOf(Thread.currentThread().getId()));
        this.f64371g.c(this.f64368d);
        ye0.a.a(this.f64368d);
        q qVar = this.f64371g;
        String str2 = this.f64368d;
        synchronized (qVar.f64391d) {
            Set set = (Set) ((HashMap) qVar.f64391d).get(str2);
            linkedList = set != null ? new LinkedList(set) : null;
        }
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((t0) it.next()).h();
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName componentName) {
        a("onBindingDied");
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName componentName) {
        a("onNullBinding");
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) throws RemoteException {
        String str;
        LinkedList linkedList;
        if (iBinder == null) {
            af0.c.b("IPC.IPCBridgeManager", "[%s]->[%s] onServiceConnected(%s) (%s), but service is null", y.a(), this.f64368d, Integer.valueOf(this.f64369e.hashCode()), Integer.valueOf(this.f64369e.f64382b.hashCode()));
            this.f64370f.unbindService(this.f64369e.f64382b);
            ((ConcurrentHashMap) this.f64371g.f64390c).remove(this.f64368d);
            p pVar = this.f64369e;
            pVar.f64382b = null;
            pVar.f64381a = null;
        } else {
            p pVar2 = this.f64369e;
            int i16 = ue0.b.f372558d;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.tencent.mm.ipcinvoker.aidl.AIDL_IPCInvokeBridge");
            pVar2.f64381a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ue0.c)) ? new ue0.a(iBinder) : (ue0.c) iInterfaceQueryLocalInterface;
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(this.f64369e.hashCode());
            if (this.f64369e.f64381a == null) {
                str = "null";
            } else {
                str = "@" + this.f64369e.f64381a.hashCode();
            }
            objArr[1] = str;
            af0.c.b("IPC.IPCBridgeManager", "onServiceConnected(%s), bridge:%s", objArr);
            try {
                iBinder.linkToDeath(new l(this, this.f64369e.hashCode(), iBinder), 0);
            } catch (RemoteException e16) {
                af0.c.a("IPC.IPCBridgeManager", "binder register linkToDeath listener error, %s", Log.getStackTraceString(e16));
            }
        }
        Runnable runnable = this.f64369e.f64384d;
        if (runnable != null) {
            this.f64371g.f64389b.removeCallbacks(runnable);
        }
        synchronized (this.f64369e) {
            this.f64369e.f64383c = false;
            this.f64369e.notifyAll();
            p pVar3 = this.f64369e;
            pVar3.f64384d = null;
            pVar3.f64382b = this;
        }
        af0.c.f2836a.a(2, "IPC.IPCBridgeManager", "onServiceConnected: [%s]->[%s] success", y.a(), this.f64368d);
        synchronized (this.f64371g.f64390c) {
            ((ConcurrentHashMap) this.f64371g.f64390c).put(this.f64368d, this.f64369e);
        }
        q qVar = this.f64371g;
        String str2 = this.f64368d;
        synchronized (qVar.f64392e) {
            Set set = (Set) ((HashMap) qVar.f64392e).get(str2);
            linkedList = set != null ? new LinkedList(set) : null;
        }
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((u0) it.next()).P();
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        a("onServiceDisconnected");
    }
}
