package jh1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes7.dex */
public final class v0 extends f0 {

    /* renamed from: y */
    public static final /* synthetic */ int f280021y = 0;

    /* renamed from: w */
    public final String f280022w;

    /* renamed from: x */
    public volatile boolean f280023x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(com.tencent.wechat.aff.affroam.g pkgInfo, com.tencent.wechat.aff.affroam.r0 taskType) {
        super(pkgInfo, taskType);
        kotlin.jvm.internal.o.g(pkgInfo, "pkgInfo");
        kotlin.jvm.internal.o.g(taskType, "taskType");
        this.f280022w = "MicroMsg.RoamBackupTask-" + this.f279950i;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0014  */
    @Override // jh1.j0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f279951j
            monitor-enter(r0)
            com.tencent.wechat.aff.affroam.q0 r1 = r3.f279952k     // Catch: java.lang.Throwable -> L17
            com.tencent.wechat.aff.affroam.q0 r2 = com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_PREPARING     // Catch: java.lang.Throwable -> L17
            if (r1 == r2) goto L14
            com.tencent.wechat.aff.affroam.q0 r2 = com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_DELETING     // Catch: java.lang.Throwable -> L17
            if (r1 == r2) goto L14
            com.tencent.wechat.aff.affroam.q0 r2 = com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_RUNNING     // Catch: java.lang.Throwable -> L17
            if (r1 != r2) goto L12
            goto L14
        L12:
            r1 = 0
            goto L15
        L14:
            r1 = 1
        L15:
            monitor-exit(r0)
            return r1
        L17:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jh1.v0.b():boolean");
    }

    @Override // jh1.f0
    public String n() {
        return this.f280022w;
    }

    @Override // jh1.f0
    public void s() {
        if (k()) {
            return;
        }
        this.f279957p = false;
        this.f279959r = this.f279942a;
        this.f279958q = new s0(this);
        i();
    }

    public final void t() throws InterruptedException {
        m2.j("MicroMsg.RoamBackupTask", "[stopSync] pkgId=" + this.f279950i, null);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ((rd5.t0) rd5.t0.f344539d).g(new u0(this, countDownLatch));
        countDownLatch.await();
    }
}
