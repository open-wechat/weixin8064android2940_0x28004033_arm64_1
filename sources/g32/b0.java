package g32;

import com.google.android.gms.wearable.WearableStatusCodes;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.js2;
import wq4.kd;
import wq4.nw0;
import wq4.oh5;
import wq4.ow0;
import wq4.rq0;
import wq4.u06;

/* loaded from: classes2.dex */
public final class b0 extends qp2.o {

    /* renamed from: t, reason: collision with root package name */
    public final List f235369t;

    /* renamed from: u, reason: collision with root package name */
    public final nw0 f235370u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(al2 al2Var, FinderObject enhanceFeed, com.tencent.mm.protobuf.g gVar, List statsList, List unreadFeedList, int i16, int i17, int i18, long j16) {
        super(al2Var, null, 2, null);
        kotlin.jvm.internal.o.g(enhanceFeed, "enhanceFeed");
        kotlin.jvm.internal.o.g(statsList, "statsList");
        kotlin.jvm.internal.o.g(unreadFeedList, "unreadFeedList");
        this.f235369t = unreadFeedList;
        nw0 nw0Var = new nw0();
        this.f235370u = nw0Var;
        oh5.l lVarC3 = ((to2.c0) d05.u.f207372a.e(dz0.w6.class).a(to2.c0.class)).C3();
        i4 i4Var = i4.f235504a;
        nw0Var.f406071d = i4Var.b(WearableStatusCodes.INVALID_TARGET_NODE, al2Var);
        nw0Var.f406072e = gVar;
        Object obj = lVarC3.f319907d;
        nw0Var.f406075h = ((Number) obj).floatValue();
        Object obj2 = lVarC3.f319908e;
        nw0Var.f406076i = ((Number) obj2).floatValue();
        nw0Var.f406073f = enhanceFeed.getId();
        nw0Var.f406077m = enhanceFeed.getObjectNonceId();
        nw0Var.f406078n.addAll(statsList);
        nw0Var.f406079o.addAll(unreadFeedList);
        nw0Var.f406074g = i16;
        nw0Var.f406081q = i17;
        nw0Var.f406080p = i4Var.m();
        nw0Var.f406082r = i18;
        nw0Var.f406083s = j16;
        if (1 <= com.tencent.mm.sdk.platformtools.m2.g()) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (vs4.c.a()) {
                Iterator it = statsList.iterator();
                while (it.hasNext()) {
                    fk2.d4.f230249p0.c((u06) it.next(), "Cgi.FinderEnhanceStream");
                }
            }
        }
        oh5.l[] lVarArr = new oh5.l[1];
        int i19 = 5;
        boolean z16 = false;
        lVarArr[0] = new oh5.l(Integer.valueOf(al2Var != null ? al2Var.getInteger(5) : 0), Long.valueOf(this.f235370u.f406073f));
        List listK = ph5.c0.k(lVarArr);
        LinkedList mark_unread_object_list = this.f235370u.f406079o;
        kotlin.jvm.internal.o.f(mark_unread_object_list, "mark_unread_object_list");
        ArrayList arrayList = new ArrayList(ph5.d0.q(mark_unread_object_list, 10));
        Iterator it5 = mark_unread_object_list.iterator();
        while (it5.hasNext()) {
            arrayList.add(new oh5.l(Integer.valueOf(al2Var != null ? al2Var.getInteger(i19) : 0), Long.valueOf(((js2) it5.next()).getLong(0))));
            i19 = 5;
        }
        listK.addAll(arrayList);
        i4.f235504a.h(this.f235370u.f406071d, listK, null);
        StringBuilder sb6 = new StringBuilder("[INIT] tabType=");
        sb6.append(i16);
        sb6.append(" listen_event_type=");
        sb6.append(i17);
        sb6.append(" enhanceStreamType:");
        sb6.append(i18);
        sb6.append(" lastStreamBuffer=");
        sb6.append(gVar != null ? gVar.f181696a.length : 0);
        sb6.append(" object_id=");
        sb6.append(ah0.v.t(enhanceFeed.getId()));
        sb6.append(" statsList=");
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(statsList, 10));
        Iterator it6 = statsList.iterator();
        while (it6.hasNext()) {
            arrayList2.add(ah0.v.t(((u06) it6.next()).getLong(0)));
        }
        sb6.append(arrayList2);
        sb6.append(" unreadFeedList=");
        List list = this.f235369t;
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(list, 10));
        Iterator it7 = list.iterator();
        while (it7.hasNext()) {
            arrayList3.add(ah0.v.t(((js2) it7.next()).getLong(0)));
        }
        sb6.append(arrayList3);
        sb6.append(" poi=");
        if (!(((Number) obj).floatValue() == 0.0f)) {
            if (!(((Number) obj2).floatValue() == 0.0f)) {
                z16 = true;
            }
        }
        sb6.append(z16);
        sb6.append(" objBaseInfoList=[");
        sb6.append(ph5.n0.e0(listK, null, null, null, 0, null, a0.f235356d, 31, null));
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j("Cgi.FinderEnhanceStream", sb6.toString(), null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = this.f235370u;
        ow0 ow0Var = new ow0();
        ow0Var.setBaseResponse(new kd());
        kd baseResponse = ow0Var.getBaseResponse();
        if (baseResponse != null) {
            baseResponse.f403045e = new oh5();
        }
        lVar.f66575b = ow0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderenhance";
        lVar.f66577d = WearableStatusCodes.INVALID_TARGET_NODE;
        k(lVar.a());
    }

    @Override // qp2.o
    public List A(com.tencent.mm.protobuf.f fVar) {
        ow0 resp = (ow0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        LinkedList<FinderObject> object = resp.f406848d;
        kotlin.jvm.internal.o.f(object, "object");
        ArrayList arrayList = new ArrayList(ph5.d0.q(object, 10));
        for (FinderObject finderObject : object) {
            o30 o30Var = FinderItem.Companion;
            kotlin.jvm.internal.o.d(finderObject);
            arrayList.add(o30Var.a(finderObject, 0));
        }
        return arrayList;
    }

    @Override // qp2.o
    public long B() {
        rq0 rq0Var = this.f235370u.f406071d;
        if (rq0Var != null) {
            return rq0Var.getLong(5);
        }
        return 0L;
    }

    @Override // qp2.o, qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        ow0 resp = (ow0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        super.z(i16, i17, str, resp, n1Var);
        StringBuilder sb6 = new StringBuilder("[onCgiBack] errType=");
        sb6.append(i16);
        sb6.append(" errCode=");
        sb6.append(i17);
        sb6.append(" errMsg=");
        sb6.append(str);
        sb6.append(' ');
        LinkedList object = resp.f406848d;
        kotlin.jvm.internal.o.f(object, "object");
        ArrayList arrayList = new ArrayList(ph5.d0.q(object, 10));
        Iterator it = object.iterator();
        while (it.hasNext()) {
            arrayList.add(ah0.v.t(((FinderObject) it.next()).getId()));
        }
        sb6.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j("Cgi.FinderEnhanceStream", sb6.toString(), null);
    }
}
