package com.tencent.mm.booter;

import com.tencent.mars.smc.IDKey;
import com.tencent.mm.booter.NotifyReceiver;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class v0 extends de5.n {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f60673d;

    public v0(NotifyReceiver.NotifyReceiverService notifyReceiverService, ArrayList arrayList) {
        this.f60673d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        IDKey iDKey = new IDKey();
        iDKey.SetID(1042);
        iDKey.SetKey(63);
        iDKey.SetValue(1L);
        ArrayList arrayList = this.f60673d;
        arrayList.add(iDKey);
        ql3.f.INSTANCE.b(arrayList, false);
    }
}
