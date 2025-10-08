package gh1;

import ah0.v;
import bv4.n0;
import com.tencent.mm.plugin.backup.roambackup.o1;
import com.tencent.mm.plugin.backup.roambackup.service.RoamForegroundService;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.i;
import tt.x;

/* loaded from: classes7.dex */
public final class c {
    public c(i iVar) {
    }

    public final void a() {
        if (((o1) ((x) n0.c(x.class))).ya()) {
            v.V(a.f247110d);
        } else {
            m2.j("MircoMsg.RoamForegroundService", "Skip to start foreground service, roam is not enable", null);
        }
    }

    public final void b() {
        if (!((o1) ((x) n0.c(x.class))).ya()) {
            m2.j("MircoMsg.RoamForegroundService", "Skip to stop foreground service, roam is not enable", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("stop: ");
        sb6.append(RoamForegroundService.f87298g != null);
        m2.j("MircoMsg.RoamForegroundService", sb6.toString(), null);
        v.V(b.f247111d);
    }
}
