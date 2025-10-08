package com.tencent.mm.plugin.exdevice.model;

import android.os.Looper;
import android.os.RemoteException;
import com.tencent.mm.autogen.events.ExDeviceSimpleBTOnRecvDataFromDeviceEvent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class d1 extends yv1.c1 {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f93326g = 0;

    /* renamed from: d, reason: collision with root package name */
    public boolean f93327d = false;

    /* renamed from: e, reason: collision with root package name */
    public final yv1.w f93328e = new yv1.w();

    /* renamed from: f, reason: collision with root package name */
    public final yv1.f0 f93329f = new a1(this);

    @Override // yv1.d1
    public void T9(long j16, byte[] bArr) {
        LinkedList linkedList;
        if (bArr == null || bArr.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("com.tencent.mm.plugin.exdevice.model.d1", "data is null or nil", null);
            return;
        }
        ew1.i.a(bArr);
        o0 o0VarGa = l3.ga();
        String strF = ew1.i.f(j16);
        synchronized (o0VarGa.f93467a) {
            linkedList = new LinkedList(o0VarGa.f93467a);
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((m0) it.next()).s1(strF, bArr, true);
        }
        linkedList.clear();
        Iterator it5 = ((HashMap) o0VarGa.f93468b).values().iterator();
        while (it5.hasNext()) {
            ((m0) it5.next()).s1(strF, bArr, true);
        }
        ExDeviceSimpleBTOnRecvDataFromDeviceEvent exDeviceSimpleBTOnRecvDataFromDeviceEvent = new ExDeviceSimpleBTOnRecvDataFromDeviceEvent();
        exDeviceSimpleBTOnRecvDataFromDeviceEvent.f51522g.getClass();
        exDeviceSimpleBTOnRecvDataFromDeviceEvent.f51522g.getClass();
        exDeviceSimpleBTOnRecvDataFromDeviceEvent.b(Looper.getMainLooper());
    }

    public void e() {
        boolean zSd;
        if (this.f93327d) {
            d0 d0VarFa = l3.fa();
            yv1.f0 f0Var = this.f93329f;
            if (d0VarFa.f93320a == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "exdevice process is dead, just leave", null);
            } else if (yv1.h1.c().f93461a == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceConnectManager", "dispatcher is null.", null);
            } else {
                yv1.k1 k1Var = (yv1.k1) yv1.h1.c().f93461a;
                k1Var.getClass();
                try {
                    zSd = k1Var.f439925a.sd(0, f0Var);
                } catch (RemoteException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.exdevice.RDeviceTaskDispatcher", e16, "", new Object[0]);
                    zSd = false;
                }
                if (!zSd) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceConnectManager", "stopScan failed!!!", null);
                }
            }
            this.f93327d = false;
        }
    }
}
