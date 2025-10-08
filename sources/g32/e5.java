package g32;

import com.tencent.mm.plugin.finder.feed.model.FinderMixAllFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.j11;
import wq4.k11;
import wq4.q61;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class e5 extends qp2.w {

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f235436g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f235437h;

    /* renamed from: i, reason: collision with root package name */
    public final String f235438i;

    /* renamed from: m, reason: collision with root package name */
    public List f235439m;

    /* renamed from: n, reason: collision with root package name */
    public LinkedList f235440n;

    /* renamed from: o, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f235441o;

    /* renamed from: p, reason: collision with root package name */
    public final int f235442p;

    /* renamed from: q, reason: collision with root package name */
    public final int f235443q;

    public e5(int i16, com.tencent.mm.protobuf.g gVar, al2 al2Var, int i17) {
        super(al2Var);
        this.f235438i = "Finder.NetSceneFinderGetAllList";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 11934;
        j11 j11Var = new j11();
        j11Var.set(1, i4.f235504a.b(11934, al2Var));
        j11Var.set(3, gVar);
        this.f235441o = gVar;
        j11Var.set(2, Integer.valueOf(i16));
        j11Var.set(6, Integer.valueOf(i17));
        lVar.f66574a = j11Var;
        lVar.f66577d = 11934;
        lVar.f66575b = new k11();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetinteractionedfeedlist";
        this.f235436g = lVar.a();
        this.f235442p = i17;
        this.f235443q = i16;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderGetAllList", "NetSceneFinderGetAllList, tabFlag: " + i16 + ", itemFlag:" + i17 + ", lastBuffer: " + gVar, null);
    }

    @Override // qp2.w, qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        al2 al2Var;
        al2 al2Var2;
        super.N(i16, i17, i18, str, v0Var, bArr);
        StringBuilder sb6 = new StringBuilder("errType ");
        sb6.append(i17);
        sb6.append(", errCode ");
        sb6.append(i18);
        sb6.append(", errMsg ");
        sb6.append(str);
        sb6.append(",tabFlag:");
        int i19 = this.f235443q;
        sb6.append(i19);
        sb6.append(", item_flag:");
        int i26 = this.f235442p;
        sb6.append(i26);
        String string = sb6.toString();
        String str2 = this.f235438i;
        com.tencent.mm.sdk.platformtools.m2.j(str2, string, null);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.modelbase.o oVar = this.f235436g;
            com.tencent.mm.protobuf.f fVar = oVar.f66620a.f66594a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetInteractionedFeedListRequest");
            j11 j11Var = (j11) fVar;
            com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetInteractionedFeedListResponse");
            k11 k11Var = (k11) fVar2;
            int i27 = FinderMixAllFeedLoader.f101664m;
            int i28 = i19 != 1 ? i19 != 2 ? i19 != 4 ? ErrorCode.YT_SDK_PARAM_ERROR : i26 == 2 ? TPMediaCodecProfileLevel.HEVCMainTierLevel62 : 8388608 : 256 : 4;
            int integer = j11Var.getInteger(6);
            com.tencent.mm.protobuf.g gVar = this.f235441o;
            al2 al2Var3 = this.f338769d;
            if (integer > 0) {
                LinkedList linkedList = new LinkedList();
                LinkedList list = k11Var.getList(4);
                kotlin.jvm.internal.o.f(list, "getItem(...)");
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    q61 q61Var = (q61) it.next();
                    Iterator it5 = it;
                    if (q61Var.getInteger(0) == 0) {
                        FinderObject finderObject = (FinderObject) q61Var.getCustom(1);
                        if (finderObject != null && j42.i0.x(finderObject)) {
                            FinderItem finderItemA = FinderItem.Companion.a(finderObject, i28);
                            finderItemA.setCommentScene(al2Var3 != null ? al2Var3.getInteger(5) : 0);
                            linkedList.addLast(dl2.t.f214868a.p(finderItemA));
                        }
                        al2Var2 = al2Var3;
                    } else {
                        al2Var2 = al2Var3;
                        if (q61Var.getInteger(0) == 1) {
                            linkedList.addLast(new sf2.a0(q61Var));
                        }
                    }
                    it = it5;
                    al2Var3 = al2Var2;
                }
                al2 al2Var4 = al2Var3;
                this.f235440n = linkedList;
                StringBuilder sb7 = new StringBuilder("onGYNetEnd tabFlag:");
                sb7.append(i19);
                sb7.append(" itemFlag:");
                sb7.append(j11Var.getInteger(6));
                sb7.append("(set itemFlag");
                sb7.append(i26);
                sb7.append(") sourceType:");
                sb7.append(i28);
                sb7.append(" interactionList:");
                LinkedList linkedList2 = this.f235440n;
                sb7.append(linkedList2 != null ? Integer.valueOf(linkedList2.size()) : null);
                sb7.append(", continueFlag:");
                sb7.append(k11Var.getInteger(2));
                com.tencent.mm.sdk.platformtools.m2.j(str2, sb7.toString(), null);
                if (gVar == null) {
                    LinkedList linkedList3 = new LinkedList();
                    LinkedList<sf2.j5> linkedList4 = this.f235440n;
                    if (linkedList4 != null) {
                        for (sf2.j5 j5Var : linkedList4) {
                            if (j5Var instanceof sf2.a0) {
                                linkedList3.add(new cl2.j0(i28, (sf2.a0) j5Var));
                            } else {
                                if (j5Var instanceof BaseFinderFeed) {
                                    long itemId = j5Var.getItemId();
                                    BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                                    FinderObject feedObject = baseFinderFeed.getFeedObject().getFeedObject();
                                    boolean isUnReadCacheFeed = baseFinderFeed.getIsUnReadCacheFeed();
                                    al2Var = al2Var4;
                                    linkedList3.add(new cl2.k0(0, itemId, feedObject, i28, isUnReadCacheFeed));
                                }
                                al2Var4 = al2Var;
                            }
                            al2Var = al2Var4;
                            al2Var4 = al2Var;
                        }
                    }
                    String strF = np2.c.f(al2Var4);
                    int iA = j42.y.a(i28);
                    if ((strF.length() > 0) && !kotlin.jvm.internal.o.b(strF, k12.b.f285577e.m0()) && iA == 1) {
                        iA = 3;
                    }
                    cl2.e0.f24667a.a(iA, strF, linkedList3);
                }
            } else {
                LinkedList list2 = k11Var.getList(1);
                kotlin.jvm.internal.o.f(list2, "getObject(...)");
                if (list2.size() > 0) {
                    Object obj = list2.get(0);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    com.tencent.mm.sdk.platformtools.m2.j(str2, "onGYNetEnd list:" + list2.size() + " firstItem:" + ah0.b0.g((FinderObject) obj), null);
                }
                StringBuilder sb8 = new StringBuilder("onGYNetEnd list:");
                sb8.append(list2.size());
                sb8.append(", continueFlag:");
                sb8.append(k11Var.getInteger(2));
                sb8.append(", maxId:");
                FinderObject finderObject2 = (FinderObject) ph5.n0.i0(list2);
                sb8.append(finderObject2 != null ? Long.valueOf(finderObject2.getDisplayId()) : null);
                sb8.append(' ');
                com.tencent.mm.sdk.platformtools.m2.j(str2, sb8.toString(), null);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list2) {
                    if (j42.i0.x((FinderObject) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                dl2.s sVar = dl2.t.f214868a;
                List listJ = sVar.j(arrayList, i28, al2Var3);
                this.f235439m = listJ;
                if (gVar == null) {
                    ArrayList arrayList2 = new ArrayList(ph5.d0.q(listJ, 10));
                    Iterator it6 = listJ.iterator();
                    while (it6.hasNext()) {
                        arrayList2.add(dl2.t.f214868a.p((FinderItem) it6.next()));
                    }
                    sVar.m(arrayList2, i28, "", true);
                }
            }
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235437h;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // qp2.w
    public List O(com.tencent.mm.network.v0 v0Var) {
        com.tencent.mm.protobuf.f fVar = this.f235436g.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetInteractionedFeedListResponse");
        LinkedList list = ((k11) fVar).getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(o30.b(FinderItem.Companion, (FinderObject) it.next(), 0, 2, null));
        }
        return arrayList;
    }

    @Override // qp2.w
    public long P() {
        com.tencent.mm.protobuf.f fVar = this.f235436g.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetInteractionedFeedListRequest");
        rq0 rq0Var = (rq0) ((j11) fVar).getCustom(1);
        if (rq0Var != null) {
            return rq0Var.getLong(5);
        }
        return 0L;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235437h = u0Var;
        return dispatch(sVar, this.f235436g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 11934;
    }
}
