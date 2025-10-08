package com.tencent.mm.plugin.backup.roambackup;

import android.os.ParcelFileDescriptor;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f87228d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ParcelFileDescriptor f87229e;

    public m(int i16, ParcelFileDescriptor parcelFileDescriptor) {
        this.f87228d = i16;
        this.f87229e = parcelFileDescriptor;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        m2.j("MicroMsg.MmAoaManager", "open accessory successfully, fd=" + this.f87228d, null);
        MmAoaManager mmAoaManager = MmAoaManager.f87130a;
        int i16 = this.f87228d;
        mmAoaManager.getClass();
        ArrayList arrayList = MmAoaManager.f87134e;
        synchronized (arrayList) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((k) it.next()).a(true);
            }
        }
        if (i16 >= 0) {
            m2.j("MicroMsg.MmAoaManager", "Notify affroam a new fd=" + i16 + " is opened", null);
            com.tencent.wechat.aff.affroam.e0 e0Var = new com.tencent.wechat.aff.affroam.e0();
            e0Var.f202427e = true;
            e0Var.f202426d = 2;
            e0Var.f202430h = i16;
            e0Var.f202429g = true;
            u.f87310a.d().j(e0Var);
        }
        this.f87229e.close();
    }
}
