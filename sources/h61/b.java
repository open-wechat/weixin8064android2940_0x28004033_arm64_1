package h61;

import com.tencent.mm.plugin.appbrand.ipc.MMToClientEvent;
import com.tencent.mm.plugin.appbrand.v0;

/* loaded from: classes8.dex */
public class b extends v0 {

    /* renamed from: d */
    public final /* synthetic */ c f259220d;

    public b(c cVar) {
        this.f259220d = cVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        c cVar = this.f259220d;
        MMToClientEvent.B(cVar.f259223c.getAppId(), cVar.f259221a);
    }
}
