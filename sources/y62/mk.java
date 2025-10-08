package y62;

import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.ak1;
import wq4.se2;
import wq4.w75;
import wq4.x56;
import wq4.xa1;
import wq4.y56;

/* loaded from: classes.dex */
public final class mk extends qb2.y8 {

    /* renamed from: b */
    public final /* synthetic */ nk f431271b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk(nk nkVar, Class cls) {
        super(cls);
        this.f431271b = nkVar;
    }

    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) {
        ArrayList<String> arrayList;
        boolean z16;
        LinkedList linkedList;
        LinkedList<FinderCommentInfo> list;
        LinkedList list2;
        y56 result = (y56) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        nk nkVar = this.f431271b;
        com.tencent.mm.sdk.platformtools.m2.j(nkVar.f431342p, "[startPollingFriendLikeMsg] onPollingSuccess = " + ah0.b0.g(result), null);
        nkVar.I = (se2) result.getCustom(0);
        se2 se2Var = (se2) result.getCustom(0);
        if (se2Var == null || (list2 = se2Var.getList(3)) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(ph5.d0.q(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((FinderCommentInfo) it.next()).getUsername());
            }
        }
        String str = nkVar.f431342p;
        if (arrayList != null) {
            for (String str2 : arrayList) {
                if (str2 != null && !nkVar.f431341J.contains(str2)) {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "[startPollingFriendLikeMsg] hasNewLike userName = " + str2 + " }", null);
                    z16 = true;
                    break;
                }
            }
            z16 = false;
        } else {
            z16 = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "[startPollingFriendLikeMsg] hasNewLike = " + z16, null);
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "[startPollingFriendLikeMsg] insert bullet", null);
            xa1 xa1Var = new xa1();
            xa1Var.set(1, 1000067);
            ak1 ak1Var = new ak1();
            se2 se2Var2 = (se2) result.getCustom(0);
            if (se2Var2 == null || (list = se2Var2.getList(3)) == null) {
                linkedList = null;
            } else {
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
                for (FinderCommentInfo finderCommentInfo : list) {
                    w75 w75Var = new w75();
                    w75Var.set(1, finderCommentInfo.getUsername());
                    arrayList2.add(w75Var);
                }
                linkedList = new LinkedList(arrayList2);
            }
            ak1Var.set(0, linkedList);
            xa1Var.set(4, new com.tencent.mm.protobuf.g(ak1Var.toByteArray()));
            qb2.j jVar = new qb2.j(xa1Var);
            LinkedList linkedList2 = new LinkedList();
            linkedList2.add(jVar);
            com.tencent.mm.plugin.finder.live.plugin.vf vfVar = (com.tencent.mm.plugin.finder.live.plugin.vf) nkVar.E3(com.tencent.mm.plugin.finder.live.plugin.vf.class);
            if (vfVar != null) {
                vfVar.G1(linkedList2);
            }
        } else {
            linkedList = null;
        }
        if (arrayList != null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "[startPollingFriendLikeMsg] update ".concat(ph5.n0.e0(arrayList, "|", null, null, 0, null, lk.f431192d, 30, null)), null);
            nkVar.f431341J = new LinkedList(arrayList);
            if (linkedList != null) {
                if (nkVar.H == null) {
                    nkVar.H = new ak1();
                }
                ak1 ak1Var2 = nkVar.H;
                if (ak1Var2 != null) {
                    ak1Var2.set(0, linkedList);
                }
            }
        }
        qb2.p9 p9Var = qb2.nc.f334695h;
        x56 x56Var = new x56();
        x56Var.set(0, nkVar.I);
        p9Var.h(42, x56Var);
    }
}
