package com.tencent.mm.booter;

import com.tencent.mars.smc.IDKey;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class q0 extends de5.n {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f60644d;

    public q0(NotifyReceiver notifyReceiver, ArrayList arrayList) {
        this.f60644d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = this.f60644d;
        try {
            IDKey iDKey = new IDKey();
            iDKey.SetID(1042);
            iDKey.SetKey(61);
            iDKey.SetValue(1L);
            arrayList.add(iDKey);
            ql3.f.INSTANCE.b(arrayList, false);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NotifyReceiver", th6, "", new Object[0]);
        }
    }
}
