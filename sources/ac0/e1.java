package ac0;

import com.tencent.mm.autogen.events.WxaPkgDownloadCompleteNotifyEvent;
import com.tencent.mm.plugin.appbrand.service.i5;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import dl.g30;
import wq4.vq;

/* loaded from: classes6.dex */
public final class e1 extends com.tencent.mm.sdk.event.n {
    public e1() {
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
        ih4.z zVar = ih4.z.f270130a;
        if (zVar.j().contains(str)) {
            i5 i5Var = (i5) bv4.n0.c(i5.class);
            if (i5Var != null) {
                i5Var.ve(str, event.f52347g.f212905d);
            }
            m2.j("WebCanvasPkgUpdateEventListener", "pkgUpdateEventListener appId=%s, version=%d, md5=%s", str, Integer.valueOf(event.f52347g.f212905d), event.f52347g.f212904c);
            ql3.f.INSTANCE.t(1454L, 62L, 1L);
            kotlin.jvm.internal.o.d(str);
            String filePath = event.f52347g.f212903b;
            kotlin.jvm.internal.o.f(filePath, "filePath");
            ((rd5.t0) rd5.t0.f344539d).g(new ih4.k(filePath, str, 0));
            if (w6.k(event.f52347g.f212903b)) {
                String str2 = ih4.z.f270131b + '/' + str;
                if (!w6.k(str2)) {
                    w6.v(str2);
                }
                String str3 = str2 + '/' + System.currentTimeMillis() + ".wcpkg";
                w6.c(event.f52347g.f212903b, str3);
                vq vqVar = new vq();
                vqVar.f412730d = str;
                vqVar.f412731e = new r6(str3).o();
                g30 g30Var2 = event.f52347g;
                vqVar.f412732f = g30Var2.f212905d;
                vqVar.f412733g = g30Var2.f212906e;
                vqVar.f412734h = g30Var2.f212904c;
                try {
                    zVar.n(str, vqVar);
                } catch (Exception e16) {
                    m2.e("WebCanvasPkgUpdateEventListener", "save pkg info fail " + e16.getMessage(), null);
                }
            }
        }
        return false;
    }
}
