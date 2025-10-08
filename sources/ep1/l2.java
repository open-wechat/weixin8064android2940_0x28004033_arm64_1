package ep1;

import android.content.Intent;
import com.tencent.mm.autogen.events.UniPcPayUseCaseEvent;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import dl.nz;

/* loaded from: classes9.dex */
public final class l2 implements mq4.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UniPcPayUseCaseEvent f222801a;

    public l2(UniPcPayUseCaseEvent uniPcPayUseCaseEvent) {
        this.f222801a = uniPcPayUseCaseEvent;
    }

    @Override // mq4.i
    public final void onKindaBusinessCallback(Intent intent) {
        int intExtra = intent.getIntExtra(StateEvent.Name.ERROR_CODE, 0);
        UniPcPayUseCaseEvent uniPcPayUseCaseEvent = this.f222801a;
        nz nzVar = uniPcPayUseCaseEvent.f52250h;
        if (nzVar != null) {
            nzVar.f213723a = intExtra;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanPayCodeListener", "[callback] retcode : " + intExtra, null);
        Runnable runnable = uniPcPayUseCaseEvent.f52249g.f213632l;
        if (runnable != null) {
            runnable.run();
        }
    }
}
