package tj3;

import bv4.m;
import bv4.n0;
import com.tencent.mm.modelbase.i;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import oh5.l;
import pp2.f5;
import wq4.fr0;
import wq4.gr0;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes9.dex */
public final class a extends i {
    public a(int i16, int i17, g gVar, long j16, g gVar2, LinkedList linkedList, List list, String str, String str2, int i18, kotlin.jvm.internal.i iVar) {
        gVar = (i18 & 4) != 0 ? null : gVar;
        j16 = (i18 & 8) != 0 ? 0L : j16;
        gVar2 = (i18 & 16) != 0 ? null : gVar2;
        linkedList = (i18 & 32) != 0 ? null : linkedList;
        list = (i18 & 64) != 0 ? null : list;
        str = (i18 & 128) != 0 ? null : str;
        str2 = (i18 & 256) != 0 ? null : str2;
        fr0 fr0Var = new fr0();
        gr0 gr0Var = new gr0();
        gr0Var.setBaseResponse(new kd());
        gr0Var.getBaseResponse().f403045e = new oh5();
        fr0Var.f399319d = i16;
        fr0Var.f399320e = i17;
        fr0Var.f399321f = gVar;
        m mVarC = n0.c(f5.class);
        o.f(mVarC, "getService(...)");
        l lVarLd = ((w6) ((f5) mVarC)).Ld(false);
        fr0Var.f399323h = ((Number) lVarLd.f319907d).floatValue();
        fr0Var.f399322g = ((Number) lVarLd.f319908e).floatValue();
        fr0Var.f399324i = j16;
        fr0Var.f399325m = gVar2;
        fr0Var.f399329q = linkedList;
        if (list != null && (!list.isEmpty())) {
            fr0Var.f399326n.addAll(list);
        }
        fr0Var.f399327o = str;
        fr0Var.f399328p = str2;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = fr0Var;
        lVar.f66575b = gr0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderbgmlist";
        lVar.f66577d = 21113;
        k(lVar.a());
        m2.j("Finder.CgiFinderBgmList", "type:" + i16 + " count:" + i17 + " location:" + lVarLd + " videoDuration:" + j16 + " searchQuery:" + str2 + " forRecommendExtraInfo:" + str + " miaoJianMusicIdList:" + list, null);
    }
}
