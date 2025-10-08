package g32;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import gf5.nd0;
import gf5.oj;
import gf5.vk;
import gf5.wk;
import gf5.yo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.a72;

/* loaded from: classes2.dex */
public final class y1 extends qp2.j {

    /* renamed from: t */
    public final String f235804t;

    /* renamed from: u */
    public final int f235805u;

    /* renamed from: v */
    public final String f235806v;

    /* renamed from: w */
    public final LinkedList f235807w;

    /* renamed from: x */
    public final int f235808x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(FinderItem finderItem, nd0 scene, String str, LinkedList linkedList, String str2, String str3, LinkedList linkedList2, int i16, String str4, LinkedList linkedList3, int i17, a72 a72Var) {
        char c16;
        oj ojVar;
        ArrayList arrayList;
        ArrayList arrayList2;
        yo yoVar;
        super(null, null, 3, null);
        kotlin.jvm.internal.o.g(finderItem, "finderItem");
        kotlin.jvm.internal.o.g(scene, "scene");
        this.f235804t = str3;
        this.f235805u = i16;
        this.f235806v = str4;
        this.f235807w = linkedList3;
        this.f235808x = i17;
        vk vkVar = new vk();
        vkVar.f245549f = finderItem.getId();
        boolean[] zArr = vkVar.f245562v;
        zArr[3] = true;
        vkVar.f245550g = finderItem.getUserName();
        zArr[4] = true;
        vkVar.f245551h = 1;
        zArr[5] = true;
        vkVar.f245552i = str;
        zArr[6] = true;
        vkVar.f245553m = str2;
        zArr[7] = true;
        vkVar.f245554n = linkedList2;
        zArr[8] = true;
        vkVar.f245560t = i16;
        zArr[14] = true;
        vkVar.f245555o = str3;
        zArr[9] = true;
        vkVar.f245556p = linkedList;
        zArr[10] = true;
        vkVar.f245557q = str4;
        zArr[11] = true;
        vkVar.f245558r = linkedList3;
        zArr[12] = true;
        vkVar.f245559s = i17;
        zArr[13] = true;
        if (a72Var != null) {
            ojVar = new oj();
            ojVar.f243075d = a72Var.getFloat(0);
            boolean[] zArr2 = ojVar.f243092x;
            zArr2[1] = true;
            ojVar.f243076e = a72Var.getFloat(1);
            zArr2[2] = true;
            ojVar.f243077f = a72Var.getString(2);
            zArr2[3] = true;
            ojVar.f243078g = a72Var.getString(3);
            zArr2[4] = true;
            ojVar.f243079h = a72Var.getString(4);
            zArr2[5] = true;
            ojVar.f243080i = a72Var.getString(5);
            zArr2[6] = true;
            ojVar.f243085q = a72Var.getInteger(10);
            zArr2[11] = true;
            c16 = 15;
            ojVar.f243090v = a72Var.getList(15);
            zArr2[16] = true;
            ojVar.f243091w = a72Var.getInteger(16);
            zArr2[17] = true;
        } else {
            c16 = 15;
            ojVar = null;
        }
        vkVar.f245561u = ojVar;
        zArr[c16] = true;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = vkVar;
        lVar.f66575b = new wk();
        lVar.f66577d = 22561;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findermodfeed";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("feedId:");
        sb6.append(ah0.v.t(vkVar.f245549f));
        sb6.append(" description:");
        sb6.append(str);
        sb6.append(" shortTitle:");
        sb6.append((linkedList == null || (yoVar = (yo) ph5.n0.X(linkedList)) == null) ? null : yoVar.f246431e[1] ? yoVar.f246430d : "");
        sb6.append(" coverUrl:");
        sb6.append(str2);
        sb6.append(" coverUrlWord:[");
        if (linkedList2 != null) {
            arrayList = new ArrayList(ph5.d0.q(linkedList2, 10));
            Iterator it = linkedList2.iterator();
            while (it.hasNext()) {
                arrayList.add(((String) it.next()) + '#');
            }
        } else {
            arrayList = null;
        }
        sb6.append(arrayList);
        sb6.append("] cardShowStyle:");
        sb6.append(this.f235805u);
        sb6.append(" fullCoverUrl:");
        sb6.append(this.f235804t);
        sb6.append(" shareCoverUrl:");
        sb6.append(this.f235806v);
        sb6.append(" shareCoverUrlWord:[");
        LinkedList linkedList4 = this.f235807w;
        if (linkedList4 != null) {
            arrayList2 = new ArrayList(ph5.d0.q(linkedList4, 10));
            Iterator it5 = linkedList4.iterator();
            while (it5.hasNext()) {
                arrayList2.add(((String) it5.next()) + '#');
            }
        } else {
            arrayList2 = null;
        }
        sb6.append(arrayList2);
        sb6.append("] shareCoverShowStyle:");
        sb6.append(this.f235808x);
        com.tencent.mm.sdk.platformtools.m2.j("CgiFinderModFeed", sb6.toString(), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        wk resp = (wk) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("CgiFinderModFeed", "[onCgiEnd] " + i16 + ":errType errCode:" + i17 + " errMsg:" + str, null);
    }
}
