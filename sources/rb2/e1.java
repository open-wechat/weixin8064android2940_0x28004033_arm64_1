package rb2;

import java.util.ArrayList;
import java.util.Iterator;
import wq4.a22;
import wq4.gt1;
import wq4.hp1;
import wq4.ht1;
import wq4.ms0;
import wq4.pt1;
import wq4.ra2;
import wq4.rt1;

/* loaded from: classes3.dex */
public final class e1 {
    public e1(kotlin.jvm.internal.i iVar) {
    }

    public final ms0 a(ArrayList commentDataList) {
        kotlin.jvm.internal.o.g(commentDataList, "commentDataList");
        ms0 ms0Var = new ms0();
        ms0Var.set(0, 5);
        ra2 ra2Var = new ra2();
        a22 a22Var = new a22();
        Iterator it = commentDataList.iterator();
        while (true) {
            if (!it.hasNext()) {
                ra2Var.set(0, a22Var);
                ms0Var.set(1, com.tencent.mm.protobuf.g.b(ra2Var.toByteArray()));
                return ms0Var;
            }
            String str = (String) it.next();
            if (str.length() > 0) {
                a22Var.getList(0).add(str);
            }
        }
    }

    public final ms0 b(String appid, boolean z16) {
        kotlin.jvm.internal.o.g(appid, "appid");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveModBasicInfo", "makeCmdItemForGameRank appid:" + appid + ", turnOn:" + z16, null);
        gt1 gt1Var = new gt1();
        gt1Var.set(0, appid);
        gt1Var.set(1, Integer.valueOf(z16 ? 1 : 2));
        ms0 ms0Var = new ms0();
        ms0Var.set(0, 2);
        ms0Var.set(1, com.tencent.mm.protobuf.g.b(gt1Var.toByteArray()));
        return ms0Var;
    }

    public final ms0 c(String desc, String str) {
        kotlin.jvm.internal.o.g(desc, "desc");
        ms0 ms0Var = new ms0();
        ms0Var.set(0, 3);
        rt1 rt1Var = new rt1();
        rt1Var.set(0, desc);
        rt1Var.set(1, str);
        ms0Var.set(1, com.tencent.mm.protobuf.g.b(rt1Var.toByteArray()));
        return ms0Var;
    }

    public final ms0 d(hp1 info) {
        kotlin.jvm.internal.o.g(info, "info");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveModBasicInfo", "makeCmdItemForModifyLiveCoverImage", null);
        pt1 pt1Var = new pt1();
        pt1Var.getList(0).add(info);
        ms0 ms0Var = new ms0();
        ms0Var.set(0, 15);
        ms0Var.set(1, com.tencent.mm.protobuf.g.b(pt1Var.toByteArray()));
        return ms0Var;
    }

    public final ms0 e(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveModBasicInfo", "makeCmdItemForVisitorHonorRank isEnable:" + z16, null);
        ht1 ht1Var = new ht1();
        ht1Var.set(0, Integer.valueOf(z16 ? 1 : 0));
        ms0 ms0Var = new ms0();
        ms0Var.set(0, 13);
        ms0Var.set(1, com.tencent.mm.protobuf.g.b(ht1Var.toByteArray()));
        return ms0Var;
    }
}
