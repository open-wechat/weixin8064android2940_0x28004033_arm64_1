package x74;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObjectDef;
import do5.u;
import f74.k8;
import kotlin.jvm.internal.o;
import pa0.i3;
import urgen.ur_2BA9.UR_5769;
import vj.i9;
import vj.v8;

/* loaded from: classes9.dex */
public final class j implements Runnable {

    /* renamed from: d */
    public static final j f421328d = new j();

    @Override // java.lang.Runnable
    public final void run() {
        if (o.b(l.f421334d, Boolean.TRUE)) {
            m2.j("MicroMsg.TingMusicUtils", "clearExploreSessionsContext but has update exploreSessionsContext", null);
            return;
        }
        if (((i3) ((v8) n0.c(v8.class))).fa()) {
            m2.j("MicroMsg.TingMusicUtils", "clearExploreSessionsContext but has ting instance", null);
            return;
        }
        l.f421335e = null;
        BaseObjectDef baseObjectDefIa = ((k8) ((i9) n0.c(i9.class))).Ia();
        if (baseObjectDefIa != null) {
            UR_5769.UR_82F8(((u) baseObjectDefIa).getCppPointer(), 1);
        }
        m2.j("MicroMsg.TingMusicUtils", "clearExploreSessionsContext", null);
    }
}
