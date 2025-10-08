package com.tencent.mm.plugin.exdevice.model;

import android.os.Looper;
import com.tencent.mm.autogen.events.ExDeviceSimpleBTOnConnectStateEvent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class i0 implements c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f93374a;

    public i0(o0 o0Var) {
        this.f93374a = o0Var;
    }

    public void a(long j16, int i16, int i17, int i18, long j17) {
        LinkedList linkedList;
        o0 o0Var = this.f93374a;
        String strF = ew1.i.f(j16);
        synchronized (o0Var.f93467a) {
            linkedList = new LinkedList(o0Var.f93467a);
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((m0) it.next()).W0(strF, i17, j17);
        }
        linkedList.clear();
        Iterator it5 = ((HashMap) o0Var.f93468b).values().iterator();
        while (it5.hasNext()) {
            ((m0) it5.next()).W0(strF, i17, j17);
        }
        ExDeviceSimpleBTOnConnectStateEvent exDeviceSimpleBTOnConnectStateEvent = new ExDeviceSimpleBTOnConnectStateEvent();
        exDeviceSimpleBTOnConnectStateEvent.f51521g.getClass();
        exDeviceSimpleBTOnConnectStateEvent.f51521g.getClass();
        exDeviceSimpleBTOnConnectStateEvent.f51521g.getClass();
        exDeviceSimpleBTOnConnectStateEvent.b(Looper.getMainLooper());
    }
}
