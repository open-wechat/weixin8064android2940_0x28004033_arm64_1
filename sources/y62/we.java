package y62;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.fk1;
import wq4.k42;

/* loaded from: classes3.dex */
public final class we extends qb2.y8 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ze f432065b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we(ze zeVar, Class cls) {
        super(cls);
        this.f432065b = zeVar;
    }

    @Override // qb2.y8
    public void a(int i16, String errMsg) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        com.tencent.mm.sdk.platformtools.m2.j(this.f432065b.f432336m, "startPollingBannerData onPollingFail ret:" + i16 + ",errMsg:" + errMsg, null);
    }

    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) {
        LinkedList linkedList;
        Object objValueOf;
        k42 result = (k42) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        ze zeVar = this.f432065b;
        com.tencent.mm.sdk.platformtools.m2.j(zeVar.f432336m, "startPollingBannerData onPollingSuccess", null);
        h62.n nVar = (h62.n) zeVar.business(h62.n.class);
        LinkedList<FinderJumpInfo> list = result.getList(0);
        kotlin.jvm.internal.o.f(list, "getJump_infos(...)");
        nVar.getClass();
        boolean zIsEmpty = list.isEmpty();
        String str = nVar.f259283f;
        if (zIsEmpty) {
            linkedList = null;
        } else {
            linkedList = null;
            for (FinderJumpInfo finderJumpInfo : list) {
                fk1 fk1VarB3 = nVar.B3(finderJumpInfo.getExt_info());
                if (fk1VarB3 != null) {
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                    }
                    String string = fk1VarB3.getString(0);
                    if (string == null || string.length() == 0) {
                        com.tencent.mm.sdk.platformtools.m2.e(str, "convertJumpInfoListToGameDataList err,ext info id is null!", null);
                        objValueOf = oh5.f0.f319900a;
                    } else {
                        String string2 = fk1VarB3.getString(0);
                        if (string2 == null) {
                            string2 = "";
                        }
                        objValueOf = Boolean.valueOf(linkedList.add(new h62.j(string2, fk1VarB3, finderJumpInfo)));
                    }
                    if (objValueOf == null) {
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.e(str, "convertJumpInfoListToGameDataList err,convert extInfo fail!", null);
            }
        }
        if (linkedList != null) {
            Iterator it = nVar.D3().iterator();
            kotlin.jvm.internal.o.f(it, "iterator(...)");
            while (it.hasNext()) {
                h62.j jVar = (h62.j) it.next();
                Iterator it5 = linkedList.iterator();
                int i16 = 0;
                while (true) {
                    if (!it5.hasNext()) {
                        i16 = -1;
                        break;
                    } else if (kotlin.jvm.internal.o.b(((h62.j) it5.next()).f259275a, jVar.f259275a)) {
                        break;
                    } else {
                        i16++;
                    }
                }
                if (!(i16 != -1)) {
                    it.remove();
                    com.tencent.mm.sdk.platformtools.m2.j(str, "delete game data banner:" + jVar, null);
                }
            }
            Iterator it6 = linkedList.iterator();
            while (it6.hasNext()) {
                ah0.v.V(new h62.l(nVar, (h62.j) it6.next()));
            }
        }
    }
}
