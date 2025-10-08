package ah1;

import com.tencent.mm.plugin.backup.roambackup.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.e2;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.r3;

/* loaded from: classes7.dex */
public final class t1 implements com.tencent.wechat.aff.affroam.j0, bh1.d {

    /* renamed from: a, reason: collision with root package name */
    public com.tencent.wechat.aff.affroam.i0 f3487a;

    /* renamed from: b, reason: collision with root package name */
    public ExecutorService f3488b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f3489c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f3490d;

    /* renamed from: e, reason: collision with root package name */
    public kotlinx.coroutines.x0 f3491e;

    /* renamed from: f, reason: collision with root package name */
    public e2 f3492f;

    /* renamed from: g, reason: collision with root package name */
    public ExecutorService f3493g;

    /* renamed from: h, reason: collision with root package name */
    public final wg1.a f3494h = new wg1.a(true, false);

    public final void a() {
        m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "initRecover", null);
        u1 u1Var = u1.f87319a;
        File file = new File(u1.f87324f);
        ai5.q.e(file);
        file.mkdirs();
        long jD = x8.D(a3.f181960a);
        int i16 = qy1.d.g().l("clicfg_roam_recover_thread_pool_4_num", false, true, true) ? 4 : jD < 10 ? 8 : 12;
        m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "[initRecover] insertThreadNum=" + i16 + ", totalMemInGb=" + jD, null);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f3492f = new f2(new ThreadPoolExecutor(i16, i16, 0L, timeUnit, new LinkedBlockingQueue(64), new b1("Roam-Recover-Pool1")));
        Object objA = r3.a(null, 1, null);
        e2 e2Var = this.f3492f;
        kotlin.jvm.internal.o.d(e2Var);
        this.f3491e = kotlinx.coroutines.y0.a(th5.g.a((b3) objA, e2Var));
        this.f3493g = new ThreadPoolExecutor(i16, i16, 0L, timeUnit, new LinkedBlockingQueue(128), new b1("Roam-Recover-Pool2"));
        ((rd5.t0) rd5.t0.f344539d).q(yg1.i.f436607d, "RoamBackup.MediaPullObserver");
    }

    public void b(boolean z16, com.tencent.wechat.aff.affroam.q0 state, jh1.i0 error) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(error, "error");
        if (state == com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_PAUSED || state == com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_QUIT || state == com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_STOPPED || state == com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_COMPLETED) {
            if (z16) {
                if (!(jh1.i1.f279987a.b(jh1.f1.f279963d) > 0)) {
                    m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "RoamBackupTask release, onTaskStateChanged state = " + state.name() + ", hasInitRecover = " + this.f3489c, null);
                    synchronized (this) {
                        if (this.f3490d) {
                            this.f3490d = false;
                            ExecutorService executorService = this.f3488b;
                            if (executorService != null) {
                                executorService.shutdownNow();
                            }
                            this.f3488b = null;
                        }
                    }
                    return;
                }
            }
            m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "RoamRestoreTask release, onTaskStateChanged state = " + state.name() + ", hasInitRecover = " + this.f3489c, null);
            synchronized (this) {
                if (this.f3489c) {
                    this.f3489c = false;
                    kotlinx.coroutines.x0 x0Var = this.f3491e;
                    if (x0Var != null) {
                        kotlinx.coroutines.y0.c(x0Var, null);
                    }
                    this.f3491e = null;
                    e2 e2Var = this.f3492f;
                    if (e2Var != null) {
                        ((f2) e2Var).close();
                    }
                    this.f3492f = null;
                    ExecutorService executorService2 = this.f3493g;
                    if (executorService2 != null) {
                        ((ThreadPoolExecutor) executorService2).shutdownNow();
                    }
                    this.f3493g = null;
                }
            }
        }
    }
}
