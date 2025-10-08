package ii3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import wq4.e64;
import wq4.f64;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes4.dex */
public final class x extends com.tencent.mm.modelbase.i {
    public x(int i16, int i17, com.tencent.mm.protobuf.g gVar, long j16, long j17, com.tencent.mm.protobuf.g gVar2, List list, String str, int i18, kotlin.jvm.internal.i iVar) {
        gVar = (i18 & 4) != 0 ? null : gVar;
        j16 = (i18 & 8) != 0 ? 0L : j16;
        j17 = (i18 & 16) != 0 ? 0L : j17;
        gVar2 = (i18 & 32) != 0 ? null : gVar2;
        list = (i18 & 64) != 0 ? null : list;
        str = (i18 & 128) != 0 ? null : str;
        e64 e64Var = new e64();
        f64 f64Var = new f64();
        f64Var.setBaseResponse(new kd());
        f64Var.getBaseResponse().f403045e = new oh5();
        e64Var.f397970d = i16;
        e64Var.f397971e = i17;
        e64Var.f397972f = gVar;
        e64Var.f397976m = j16;
        e64Var.f397977n = j17;
        e64Var.f397978o = gVar2;
        if (list != null && (!list.isEmpty())) {
            e64Var.f397979p.addAll(list);
        }
        e64Var.f397980q = str;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = e64Var;
        lVar.f66575b = f64Var;
        lVar.f66576c = "/cgi-bin/mmlistenappsvr/listenvideobgmlist";
        lVar.f66577d = 4404;
        k(lVar.a());
        m2.j("CgiGetLikedListenVideoBgmList", "type:" + i16 + " count" + i17 + " forRecommendExtraInfo:" + str, null);
    }
}
