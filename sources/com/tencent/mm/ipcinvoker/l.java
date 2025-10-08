package com.tencent.mm.ipcinvoker;

import android.os.IBinder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes6.dex */
public class l implements IBinder.DeathRecipient {

    /* renamed from: d */
    public final /* synthetic */ int f64363d;

    /* renamed from: e */
    public final /* synthetic */ IBinder f64364e;

    /* renamed from: f */
    public final /* synthetic */ m f64365f;

    public l(m mVar, int i16, IBinder iBinder) {
        this.f64365f = mVar;
        this.f64363d = i16;
        this.f64364e = iBinder;
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        af0.c.b("IPC.IPCBridgeManager", "binderDied(%d, tid:%d)", Integer.valueOf(this.f64363d), Long.valueOf(Thread.currentThread().getId()));
        m mVar = this.f64365f;
        String str = mVar.f64368d;
        mVar.f64371g.c(str);
        af0.c.b("IPC.DeathRecipientImpl", "binderDied(%s)", str);
        if (str != null && str.length() != 0) {
            ye0.a.a(str);
        }
        m mVar2 = this.f64365f;
        q qVar = mVar2.f64371g;
        String str2 = mVar2.f64368d;
        synchronized (qVar.f64393f) {
            Set set = (Set) ((HashMap) qVar.f64393f).get(str2);
            if (set != null) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    ((s0) it.next()).a();
                }
            }
        }
        this.f64364e.unlinkToDeath(this, 0);
    }
}
