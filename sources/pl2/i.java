package pl2;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.trtc.hardwareearmonitor.honor.HonorResultCode;
import java.util.concurrent.Future;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes2.dex */
public final class i implements a {
    @Override // pl2.a
    public void a(String name) {
        o.g(name, "name");
        m2.j("MicroMsg.FinderLifecycleCallback", "onFinderForeground: ".concat(name), null);
        if (j.f328147f != null) {
            g0.INSTANCE.y(HonorResultCode.BLUETOOTH_HD_FB_NOT_SUPPORT, 1);
        }
        Future future = j.f328148g;
        if (future != null) {
            future.cancel(false);
        }
        Future future2 = j.f328149h;
        if (future2 != null) {
            future2.cancel(false);
        }
    }

    @Override // pl2.a
    public void b(String name) {
        o.g(name, "name");
        m2.j("MicroMsg.FinderLifecycleCallback", "onFinderBackground: ".concat(name), null);
        j jVar = j.f328145d;
        Future future = j.f328148g;
        if (future != null) {
            future.cancel(false);
        }
        j.f328148g = jVar.a(g.f328143d, ((Number) ((o32.g) ((n) a20.f119081j7).getValue()).p()).intValue(), "releaseUnFocusView");
        Future future2 = j.f328149h;
        if (future2 != null) {
            future2.cancel(false);
        }
        j.f328149h = jVar.a(e.f328141d, ((Number) ((o32.g) ((n) a20.f119096k7).getValue()).p()).intValue(), "releaseAllView");
    }
}
