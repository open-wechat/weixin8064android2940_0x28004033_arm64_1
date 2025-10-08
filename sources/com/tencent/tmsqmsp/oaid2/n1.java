package com.tencent.tmsqmsp.oaid2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.tencent.tmsqmsp.oaid2.l;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes8.dex */
public final class n1 implements ServiceConnection {

    /* renamed from: e */
    public m1 f202234e;

    /* renamed from: f */
    public k f202235f;

    /* renamed from: d */
    public final CountDownLatch f202233d = new CountDownLatch(2);

    /* renamed from: g */
    public final l.c f202236g = new l.c(this);

    /* renamed from: h */
    public final l.b f202237h = new l.b(this);

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f202234e = new m1();
        if (iBinder != null) {
            try {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.hihonor.cloudservice.oaid.IOAIDService");
                if (iInterfaceQueryLocalInterface instanceof k) {
                    this.f202235f = (k) iInterfaceQueryLocalInterface;
                } else {
                    this.f202235f = new j(iBinder);
                }
            } catch (Throwable unused) {
                CountDownLatch countDownLatch = this.f202233d;
                countDownLatch.countDown();
                countDownLatch.countDown();
                return;
            }
        }
        k kVar = this.f202235f;
        if (kVar == null) {
            return;
        }
        kVar.b(this.f202237h);
        this.f202235f.a(this.f202236g);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        CountDownLatch countDownLatch = this.f202233d;
        countDownLatch.countDown();
        countDownLatch.countDown();
    }
}
