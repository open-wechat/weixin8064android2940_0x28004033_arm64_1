package com.tencent.mm.ui.contact;

import android.os.Process;
import com.tencent.mm.ui.contact.AddressUI;

/* loaded from: classes7.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AddressUI.AddressUIFragment f194198d;

    public r(AddressUI.AddressUIFragment addressUIFragment) {
        this.f194198d = addressUIFragment;
    }

    @Override // java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(10);
        AddressUI.AddressUIFragment addressUIFragment = this.f194198d;
        int i16 = AddressUI.AddressUIFragment.Y;
        synchronized (addressUIFragment) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            addressUIFragment.e0();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddressUI", "KEVIN updateBlockList() LAST" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (addressUIFragment.f193379q != null) {
                com.tencent.mm.sdk.platformtools.x3.h(new n(addressUIFragment));
            }
            if (addressUIFragment.f193380r != null) {
                com.tencent.mm.sdk.platformtools.x3.h(new o(addressUIFragment));
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddressUI", "KEVIN doRefresh() LAST" + (System.currentTimeMillis() - jCurrentTimeMillis2), null);
        }
    }
}
