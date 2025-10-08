package g32;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import wq4.ei2;
import wq4.kd;
import wq4.kh2;
import wq4.lh2;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class g2 extends qp2.j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(FinderItem finderItem) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(finderItem, "finderItem");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        kh2 kh2Var = new kh2();
        kh2Var.set(2, finderItem.field_username);
        kh2Var.set(3, finderItem.getClientId());
        im2.e0 e0Var = im2.e0.f270956a;
        kh2Var.set(5, Long.valueOf(e0Var.j(finderItem)));
        kh2Var.set(6, Integer.valueOf(e0Var.k(finderItem)));
        ei2 ei2Var = new ei2();
        ei2Var.set(7, Integer.valueOf(finderItem.getPostInfo().getInteger(16)));
        kh2Var.set(4, ei2Var);
        lVar.f66574a = kh2Var;
        lh2 lh2Var = new lh2();
        lh2Var.set(0, new kd());
        kd kdVar = (kd) lh2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = lh2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderpostconfirm";
        lVar.f66577d = 11561;
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("[init] username:");
        sb6.append(kh2Var.getString(2));
        sb6.append(" clientId:");
        sb6.append(kh2Var.getString(3));
        sb6.append(" postFlag:");
        sb6.append(kh2Var.getLong(5));
        sb6.append(" postScene:");
        sb6.append(kh2Var.getInteger(6));
        sb6.append(" findPostTime:");
        ei2 ei2Var2 = (ei2) kh2Var.getCustom(4);
        sb6.append(ei2Var2 != null ? Integer.valueOf(ei2Var2.getInteger(7)) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LogPost.CgiFinderPostConfirm", sb6.toString(), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        lh2 resp = (lh2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LogPost.CgiFinderPostConfirm", "[onCgiEnd] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str, null);
    }
}
