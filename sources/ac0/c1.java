package ac0;

import com.tencent.mm.autogen.events.WxaPkgDownloadCompleteNotifyEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.g30;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public final class c1 extends com.tencent.mm.sdk.event.n {
    public c1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        WxaPkgDownloadCompleteNotifyEvent event = (WxaPkgDownloadCompleteNotifyEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        g30 g30Var = event.f52347g;
        String str = g30Var.f212902a;
        if (g30Var.f212906e != 0) {
            return true;
        }
        ih4.i iVar = ih4.i.f270105a;
        if (((LinkedList) ((oh5.n) ih4.i.f270106b).getValue()).contains(str)) {
            ql3.f.INSTANCE.t(1454L, 55L, 1L);
            kotlin.jvm.internal.o.d(str);
            iVar.b(str, g30Var.f212905d);
            m2.j("WebCanvasDownPkgUpdateEventListener", "pkgUpdateEventListener appId=%s, version=%d, md5=%s", str, Integer.valueOf(g30Var.f212905d), g30Var.f212904c);
        }
        return false;
    }
}
