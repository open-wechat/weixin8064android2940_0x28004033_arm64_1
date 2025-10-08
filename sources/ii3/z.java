package ii3;

import wq4.fg;
import wq4.gg;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes6.dex */
public final class z extends com.tencent.mm.modelbase.i {
    public z(long j16, String query, int i16, long j17, int i17, int i18, int i19, kotlin.jvm.internal.i iVar) {
        j17 = (i19 & 8) != 0 ? 0L : j17;
        i17 = (i19 & 16) != 0 ? 10 : i17;
        kotlin.jvm.internal.o.g(query, "query");
        fg fgVar = new fg();
        gg ggVar = new gg();
        ggVar.setBaseResponse(new kd());
        ggVar.getBaseResponse().f403045e = new oh5();
        fgVar.f399032e = j16;
        fgVar.f399033f = query;
        fgVar.f399034g = i16;
        fgVar.f399035h = i17;
        fgVar.f399036i = j17;
        fgVar.f399037m = i18;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = fgVar;
        lVar.f66575b = ggVar;
        lVar.f66576c = "/cgi-bin/micromsg-bin/sprbgmsearch";
        lVar.f66577d = 3645;
        k(lVar.a());
    }
}
