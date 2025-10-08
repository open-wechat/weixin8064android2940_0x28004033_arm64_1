package com.tencent.mm.ui.contact;

import android.os.Process;
import com.tencent.mm.ui.contact.OpenIMAddressUI;

/* loaded from: classes7.dex */
public class p7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OpenIMAddressUI.OpenIMAddressUIFragment f194151d;

    public p7(OpenIMAddressUI.OpenIMAddressUIFragment openIMAddressUIFragment) {
        this.f194151d = openIMAddressUIFragment;
    }

    @Override // java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(10);
        int i16 = OpenIMAddressUI.OpenIMAddressUIFragment.f193592v;
        this.f194151d.S();
    }
}
