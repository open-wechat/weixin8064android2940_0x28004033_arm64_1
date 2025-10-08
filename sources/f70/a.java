package f70;

import android.os.CancellationSignal;
import com.tencent.mm.feature.performance.scheduler.c;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class a extends jo3.a {
    @Override // jo3.a
    public void onTaskCanceled() {
    }

    @Override // jo3.a
    public boolean onTaskExecute(CancellationSignal cancellationSignal) throws Throwable {
        o.g(cancellationSignal, "cancellationSignal");
        m2.j("MicroMsg.VFSMaintainTask", "VFSMaintainTask invoked, wait for account ready...", null);
        c cVar = c.f63732d;
        if (cVar == null) {
            o.o("INSTANCE");
            throw null;
        }
        cVar.requireAccountInitialized();
        m2.j("MicroMsg.VFSMaintainTask", "VFSMaintainTask account ready", null);
        a3.f199467a.i(cancellationSignal);
        m2.j("MicroMsg.VFSMaintainTask", "VFSMaintainTask done: canceled = " + cancellationSignal.isCanceled(), null);
        return !cancellationSignal.isCanceled();
    }
}
