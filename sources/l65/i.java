package l65;

import java.util.Iterator;
import java.util.List;
import ph5.n0;

/* loaded from: classes13.dex */
public final class i {
    public i(kotlin.jvm.internal.i iVar) {
    }

    public final void a(List trackList) {
        kotlin.jvm.internal.o.g(trackList, "trackList");
        if (trackList.isEmpty()) {
            return;
        }
        Iterator it = trackList.iterator();
        j jVar = null;
        long j16 = 0;
        long j17 = 0;
        while (it.hasNext()) {
            j jVar2 = (j) it.next();
            long j18 = (long) ((jVar2.f296192g - jVar2.f296191f) / jVar2.f296193h);
            long jMin = Math.min(jVar2.f296202q.a() ? jVar2.f296202q.f296218c : 0L, Math.min(j16, j18));
            if (jVar != null) {
                jVar.f296204s = j17 - (jMin / 2);
            }
            jVar2.f296203r = j17 - (jMin / 2);
            jVar2.c(j17 - jMin);
            jVar2.b(jVar2.f296189d + j18);
            j17 = jVar2.f296190e;
            jVar = jVar2;
            j16 = j18;
        }
        j jVar3 = (j) n0.g0(trackList);
        jVar3.f296204s = jVar3.f296190e;
    }
}
