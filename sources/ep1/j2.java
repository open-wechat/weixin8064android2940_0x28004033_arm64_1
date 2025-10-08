package ep1;

import android.app.Dialog;
import android.content.Context;
import com.tencent.mm.autogen.events.ScanMaterialCodeEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.us;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public class j2 extends com.tencent.mm.sdk.event.n {

    /* renamed from: d, reason: collision with root package name */
    public Dialog f222779d;

    public j2() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ScanMaterialCodeEvent scanMaterialCodeEvent = (ScanMaterialCodeEvent) iEvent;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanMaterialCodeListener", "scan material code type: %s", Integer.valueOf(scanMaterialCodeEvent.f52077g.f214290c));
        us usVar = scanMaterialCodeEvent.f52077g;
        WeakReference weakReference = usVar.f214291d;
        if (weakReference == null || weakReference.get() == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanMaterialCodeListener", "context has destroyed", null);
            ((go3.t0) usVar.f214292e).run();
        } else {
            Context context = (Context) usVar.f214291d.get();
            int i16 = usVar.f214290c;
            if (i16 == 0) {
                this.f222779d = com.tencent.mm.wallet_core.ui.b2.h(context, false, null);
                q1 q1Var = new q1(usVar.f214288a, usVar.f214289b);
                rg0.j1.d().a(1800, new h2(this, scanMaterialCodeEvent, context));
                rg0.j1.d().g(q1Var);
            } else if (i16 == 1) {
                this.f222779d = com.tencent.mm.wallet_core.ui.b2.h(context, false, null);
                fp1.e eVar = new fp1.e(usVar.f214288a, usVar.f214289b);
                rg0.j1.d().a(2811, new i2(this, scanMaterialCodeEvent, context));
                rg0.j1.d().g(eVar);
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanMaterialCodeListener", "unknown type: %d", Integer.valueOf(i16));
            }
        }
        return false;
    }
}
