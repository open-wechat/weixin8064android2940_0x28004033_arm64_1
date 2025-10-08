package az2;

import com.tencent.mm.sdk.platformtools.m2;
import nt0.n8;
import yy2.l;

/* loaded from: classes13.dex */
public class g extends ty2.b {
    @Override // ty2.b
    public int[] d() {
        return new int[]{227};
    }

    @Override // ty2.b
    public int e() {
        return 7;
    }

    @Override // ty2.b
    public void g() {
    }

    @Override // ty2.b
    public void h() {
    }

    @Override // ty2.b
    public void i(ty2.g gVar) {
        if (gVar != null) {
            n8.e().g(new l(gVar.f368064a, gVar.f368066c, gVar.M));
            m2.j("MicroMsg.IPCallReportService", "start report, roomid: %d, callseq: %d, isAccept: %b", Integer.valueOf(gVar.f368064a), Long.valueOf(gVar.f368066c), Boolean.valueOf(gVar.M));
        }
    }
}
