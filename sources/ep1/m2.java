package ep1;

import android.os.Bundle;
import com.tencent.mm.autogen.events.UniPcPayUseCaseEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.mz;
import dl.nz;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class m2 extends com.tencent.mm.sdk.event.n {
    public m2() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        UniPcPayUseCaseEvent event = (UniPcPayUseCaseEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        StringBuilder sb6 = new StringBuilder("code url: ");
        mz mzVar = event.f52249g;
        sb6.append(mzVar.f213621a);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanPayCodeListener", sb6.toString(), null);
        WeakReference weakReference = mzVar.f213631k;
        if (weakReference == null || weakReference.get() == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanPayCodeListener", "context has destroyed", null);
            nz nzVar = event.f52250h;
            if (nzVar != null) {
                nzVar.f213723a = 2;
            }
            Runnable runnable = mzVar.f213632l;
            if (runnable == null) {
                return false;
            }
            ((go3.p0) runnable).run();
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putString("qrcode_url", mzVar.f213621a);
        bundle.putInt("pay_channel", mzVar.f213622b);
        bundle.putInt("pay_scene", mzVar.f213623c);
        bundle.putInt("qrcode_session_type", mzVar.f213624d);
        bundle.putString("qrcode_session_name", mzVar.f213625e);
        bundle.putString("qrcode_sender_name", mzVar.f213626f);
        bundle.putString("qrcode_timeline_objid", mzVar.f213627g);
        bundle.putInt("chat_type", mzVar.f213628h);
        bundle.putInt("send_type", mzVar.f213629i);
        bundle.putString("msg_svr_id", mzVar.f213630j);
        ((mq4.p) bv4.n0.c(mq4.p.class)).startUniPcPay(bundle, new l2(event));
        return false;
    }
}
