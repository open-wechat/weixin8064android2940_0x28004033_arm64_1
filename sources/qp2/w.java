package qp2;

import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import g32.r6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import ph5.d0;
import wq4.al2;
import wq4.yq0;
import wq4.zd2;

/* loaded from: classes2.dex */
public abstract class w extends u {
    public w(al2 al2Var, int i16, kotlin.jvm.internal.i iVar) {
        super((i16 & 1) != 0 ? null : al2Var);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        List listO = O(v0Var);
        Iterator it = listO.iterator();
        while (true) {
            int type = 0;
            if (!it.hasNext()) {
                break;
            }
            FinderItem finderItem = (FinderItem) it.next();
            cl2.k kVar = cl2.k.f24702a;
            if (v0Var != null) {
                type = v0Var.getType();
            }
            kVar.n(finderItem, new cl2.i(type, P()));
        }
        StringBuilder sb6 = new StringBuilder("request: ");
        sb6.append(P());
        sb6.append(", allowSimpleResult: ");
        boolean z16 = this instanceof r6;
        sb6.append(z16);
        sb6.append(", switch: ");
        a20 a20Var = a20.f118939a;
        sb6.append(((Boolean) a20Var.k0().p()).booleanValue());
        m2.j("NetSceneFinderFeedBase", sb6.toString(), null);
        a20Var.k0().j();
        ArrayList<FinderItem> arrayList = new ArrayList();
        Iterator it5 = listO.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next = it5.next();
            zd2 object_extend = ((FinderItem) next).getFeedObject().getObject_extend();
            if (object_extend != null && object_extend.getInteger(40) == 1) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
        for (FinderItem finderItem2 : arrayList) {
            yq0 yq0Var = new yq0();
            m2.j("FinderFeedCgi", "getBatchFeed: ".concat(ah0.v.t(finderItem2.getId())), null);
            yq0Var.set(0, Long.valueOf(finderItem2.getId()));
            arrayList2.add(yq0Var);
        }
        if (((Boolean) a20.f118939a.k0().p()).booleanValue() && z16 && (!arrayList2.isEmpty())) {
            m2.j("NetSceneFinderFeedBase", "listSize: " + arrayList2.size(), null);
            LinkedList linkedList = new LinkedList();
            linkedList.addAll(arrayList2);
            new a(linkedList, this.f338769d, 5).j().K(new v(v0Var, this));
        }
    }

    public abstract List O(v0 v0Var);

    public abstract long P();
}
