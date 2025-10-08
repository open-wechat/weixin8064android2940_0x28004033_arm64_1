package jh1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.affroam.e2;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes7.dex */
public final class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f280018d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f280019e;

    public u0(v0 v0Var, CountDownLatch countDownLatch) {
        this.f280018d = v0Var;
        this.f280019e = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("do stop now, pkgId=");
        v0 v0Var = this.f280018d;
        sb6.append(v0Var.f279950i);
        oh5.f0 f0Var = null;
        m2.j("MicroMsg.RoamBackupTask", sb6.toString(), null);
        v0Var.f279960s = false;
        e2 e2Var = v0Var.f279946e;
        CountDownLatch countDownLatch = this.f280019e;
        if (e2Var != null) {
            m2.j("MicroMsg.RoamBackupTask", "stop roam task now, pkgId=" + v0Var.f279950i, null);
            e2Var.g(new t0(countDownLatch));
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            countDownLatch.countDown();
        }
    }
}
