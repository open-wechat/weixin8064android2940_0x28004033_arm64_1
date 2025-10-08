package go3;

import com.tencent.mm.autogen.events.UniPcPayUseCaseEvent;
import dl.mz;
import dl.nz;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public class p0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ UniPcPayUseCaseEvent f255008d;

    /* renamed from: e */
    public final /* synthetic */ p f255009e;

    public p0(p pVar, UniPcPayUseCaseEvent uniPcPayUseCaseEvent) {
        this.f255009e = pVar;
        this.f255008d = uniPcPayUseCaseEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        nz nzVar;
        UniPcPayUseCaseEvent uniPcPayUseCaseEvent = this.f255008d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBarStringHandler", "[do UniPcPay] callback\uff0cerrorCode\uff1a%s", Integer.valueOf(uniPcPayUseCaseEvent.f52250h.f213723a));
        WeakReference weakReference = uniPcPayUseCaseEvent.f52249g.f213631k;
        if (weakReference == null || weakReference.get() == null || (nzVar = uniPcPayUseCaseEvent.f52250h) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.QBarStringHandler", "[do UniPcPay] event.data.contextRef.get() == null || event.result == null ", null);
            return;
        }
        int i16 = nzVar.f213723a;
        p pVar = this.f255009e;
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBarStringHandler", "[do UniPcPay] callback\uff0cscan continue ", null);
            pVar.z(true);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBarStringHandler", "[do UniPcPay] callback\uff0cscan finish", null);
        mz mzVar = uniPcPayUseCaseEvent.f52249g;
        mzVar.f213631k = null;
        mzVar.f213632l = null;
        pVar.z(false);
    }
}
