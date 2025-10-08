package com.tencent.mm.ipcinvoker;

import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public class d implements Runnable {

    /* renamed from: e, reason: collision with root package name */
    public static final Bundle f64339e;

    /* renamed from: d, reason: collision with root package name */
    public ue0.f f64340d;

    static {
        Bundle bundle = new Bundle();
        f64339e = bundle;
        bundle.putBoolean("__command_release_ref", true);
    }

    public d(ue0.f fVar) {
        this.f64340d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            af0.c.b("IPC.IPCInvokeCallbackProxy", "notify release ref of callback(%s).", Integer.valueOf(this.f64340d.hashCode()));
            this.f64340d.f(f64339e);
            ue0.f fVar = this.f64340d;
            if (fVar == null) {
                Set set = ye0.a.f435040a;
            } else {
                Set set2 = ye0.a.f435040a;
                synchronized (set2) {
                    ((HashSet) set2).remove(fVar);
                }
            }
            this.f64340d = null;
        } catch (RemoteException e16) {
            af0.c.a("IPC.IPCInvokeCallbackProxy", "notify release ref error, %s", Log.getStackTraceString(e16));
        } catch (Exception e17) {
            af0.c.a("IPC.IPCInvokeCallbackProxy", "notify release ref error, %s\n %s", e17.getMessage(), Log.getStackTraceString(e17));
        }
    }
}
