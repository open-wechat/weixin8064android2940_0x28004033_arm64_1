package s72;

import android.content.Intent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import qb2.fd;
import qb2.vc;
import wq4.a04;
import wq4.an0;
import wq4.g21;
import wq4.jp1;
import wq4.ku1;
import wq4.p36;
import wq4.th1;
import wq4.v61;
import wq4.xa1;
import wq4.zg0;

/* loaded from: classes3.dex */
public final class u extends u42.c implements u42.h {

    /* renamed from: e */
    public final String f353351e;

    /* renamed from: f */
    public int f353352f;

    /* renamed from: g */
    public int f353353g;

    /* renamed from: h */
    public final List f353354h;

    /* renamed from: i */
    public final List f353355i;

    /* renamed from: m */
    public boolean f353356m;

    /* renamed from: n */
    public boolean f353357n;

    /* renamed from: o */
    public r62.i f353358o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f353351e = "Finder.LiveConvertCommentDataController";
        this.f353352f = 200;
        this.f353353g = 5;
        this.f353354h = Collections.synchronizedList(new LinkedList());
        this.f353355i = Collections.synchronizedList(new LinkedList());
    }

    @Override // u42.c
    public void C3() {
        FinderItem feedObject;
        BaseFinderFeed baseFinderFeed = this.f369882d.f369889h;
        FinderObject finderObject = (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null) ? null : feedObject.getFinderObject();
        an0 an0VarD = finderObject != null ? FinderItem.Companion.d(finderObject) : null;
        boolean z16 = (an0VarD != null ? (p36) an0VarD.getCustom(3) : null) != null;
        this.f353356m = z16;
        if (z16) {
            r62.i iVar = new r62.i();
            iVar.g(new s(finderObject, this));
            this.f353358o = iVar;
        } else {
            a aVar = a.f352760a;
            a.f352762c.clear();
            a.f352761b = 0L;
        }
    }

    @Override // u42.c
    public void D3() {
        jp1 liveInfo;
        p36 p36Var;
        p36 p36Var2;
        FinderItem feedObject;
        BaseFinderFeed baseFinderFeed = this.f369882d.f369889h;
        FinderObject finderObject = (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null) ? null : feedObject.getFinderObject();
        an0 an0VarD = finderObject != null ? FinderItem.Companion.d(finderObject) : null;
        b2 b2Var = (b2) A3(b2.class);
        boolean z16 = b2Var != null && b2Var.f352809i;
        this.f353356m = z16;
        long j16 = 0;
        if (!z16) {
            a aVar = a.f352760a;
            a.f352762c.clear();
            a.f352761b = 0L;
            return;
        }
        int integer = 5;
        int integer2 = 200;
        if (b2Var != null && b2Var.f352809i) {
            if (an0VarD != null && (p36Var2 = (p36) an0VarD.getCustom(3)) != null) {
                integer2 = p36Var2.getInteger(1);
            }
            this.f353352f = integer2;
            if (an0VarD != null && (p36Var = (p36) an0VarD.getCustom(3)) != null) {
                integer = p36Var.getInteger(0);
            }
            this.f353353g = integer;
        } else {
            this.f353352f = 200;
            this.f353353g = 5;
        }
        List list = this.f353355i;
        list.clear();
        a aVar2 = a.f352760a;
        if (finderObject != null && (liveInfo = finderObject.getLiveInfo()) != null) {
            j16 = liveInfo.getLong(0);
        }
        List listA = aVar2.a(j16);
        ArrayList arrayList = (ArrayList) listA;
        if (arrayList.size() > this.f353353g) {
            list.addAll(arrayList.subList(arrayList.size() - this.f353353g, arrayList.size()));
        } else {
            list.addAll(listA);
        }
        M3(list);
    }

    @Override // u42.c
    public void I3() {
        this.f353354h.clear();
    }

    @Override // u42.c
    public void L3() {
        r62.i iVar = this.f353358o;
        if (iVar != null) {
            iVar.h();
        }
        this.f353358o = null;
    }

    public final void M3(List list) {
        int i16;
        StringBuilder sb6 = new StringBuilder("dealWithMsgList msgDataBarrier:");
        sb6.append(this.f353357n);
        sb6.append(", msgList size:");
        sb6.append(list.size());
        sb6.append(", dataList size:");
        List list2 = this.f353354h;
        sb6.append(list2.size());
        sb6.append(", CacheCommentSize:");
        sb6.append(this.f353352f);
        sb6.append(", OutSideViewLimit:");
        sb6.append(this.f353353g);
        com.tencent.mm.sdk.platformtools.m2.j(this.f353351e, sb6.toString(), null);
        if (this.f353357n) {
            return;
        }
        list2.addAll(list);
        while (true) {
            int size = list2.size();
            int i17 = this.f353352f;
            if (size <= i17 || i17 < (i16 = this.f353353g)) {
                return;
            } else {
                list2.remove(i16);
            }
        }
    }

    public final boolean N3(fd fdVar) {
        if (fdVar.getType() == 20036) {
            String strJ = fdVar.j();
            if (strJ == null || strJ.length() == 0) {
                return false;
            }
        }
        return true;
    }

    @Override // u42.h
    public void c2(g21 resp) {
        ArrayList<xa1> arrayList;
        ArrayList<ku1> arrayList2;
        int i16;
        int[] iArrF;
        fd fdVarB;
        int[] iArrF2;
        kotlin.jvm.internal.o.g(resp, "resp");
        if (this.f353356m) {
            LinkedList linkedList = new LinkedList();
            LinkedList list = resp.getList(14);
            if (list != null) {
                arrayList = new ArrayList();
                for (Object obj : list) {
                    xa1 xa1Var = (xa1) obj;
                    r62.i iVar = this.f353358o;
                    if (iVar == null || (iArrF2 = iVar.f()) == null) {
                        iArrF2 = new int[0];
                    }
                    if (ph5.z.D(iArrF2, xa1Var.getInteger(1))) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
            if (!(arrayList != null && (arrayList.isEmpty() ^ true))) {
                arrayList = null;
            }
            if (arrayList != null) {
                for (xa1 xa1Var2 : arrayList) {
                    md2.k4 k4Var = md2.k4.f304092a;
                    k4Var.M2(this.f353351e, "LiveCommentMsgInterceptor before extraFilter msg_type:" + xa1Var2.getInteger(1));
                    if (xa1Var2.getInteger(1) == 20035) {
                        com.tencent.mm.sdk.platformtools.m2.j(this.f353351e, "[MMFinder_LiveAppMsg_Type_Location] msg = " + ah0.b0.g(xa1Var2), null);
                    }
                    r62.i iVar2 = this.f353358o;
                    if (iVar2 != null && (fdVarB = iVar2.b(xa1Var2)) != null) {
                        if (!N3(fdVarB)) {
                            fdVarB = null;
                        }
                        if (fdVarB != null) {
                            k4Var.M2(this.f353351e, "LiveCommentMsgInterceptor after extraFilter msg_type:" + fdVarB.getType());
                            linkedList.add(fdVarB);
                        }
                    }
                }
            }
            LinkedList list2 = resp.getList(14);
            if (list2 != null) {
                kotlin.jvm.internal.m0.a(list2).removeAll(linkedList);
            }
            LinkedList linkedList2 = new LinkedList();
            LinkedList list3 = resp.getList(2);
            if (list3 != null) {
                arrayList2 = new ArrayList();
                for (Object obj2 : list3) {
                    ku1 ku1Var = (ku1) obj2;
                    r62.i iVar3 = this.f353358o;
                    if (iVar3 == null || (iArrF = iVar3.f()) == null) {
                        iArrF = new int[0];
                    }
                    if (ph5.z.D(iArrF, ku1Var.getInteger(3))) {
                        arrayList2.add(obj2);
                    }
                }
            } else {
                arrayList2 = null;
            }
            if (!(arrayList2 != null && (arrayList2.isEmpty() ^ true))) {
                arrayList2 = null;
            }
            if (arrayList2 != null) {
                for (ku1 ku1Var2 : arrayList2) {
                    r62.i iVar4 = this.f353358o;
                    if (iVar4 != null) {
                        kotlin.jvm.internal.o.d(ku1Var2);
                        fd fdVarC = iVar4.c(ku1Var2);
                        if (fdVarC != null) {
                            if (!N3(fdVarC)) {
                                fdVarC = null;
                            }
                            if (fdVarC != null) {
                                linkedList2.add(fdVarC);
                            }
                        }
                    }
                }
            }
            LinkedList list4 = resp.getList(2);
            if (list4 != null) {
                kotlin.jvm.internal.m0.a(list4).removeAll(linkedList2);
            }
            linkedList.addAll(linkedList2);
            ph5.g0.t(linkedList, new t());
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : linkedList) {
                long jL = ((fd) obj3).l();
                List cacheDataList = this.f353355i;
                kotlin.jvm.internal.o.f(cacheDataList, "cacheDataList");
                synchronized (cacheDataList) {
                    Iterator it = cacheDataList.iterator();
                    i16 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i16 = -1;
                            break;
                        } else if (((fd) it.next()).l() == jL) {
                            break;
                        } else {
                            i16++;
                        }
                    }
                }
                if (i16 == -1) {
                    arrayList3.add(obj3);
                }
            }
            M3(arrayList3);
        }
    }

    @Override // u42.h
    public void e2(Intent intent, zg0 enterLiveParams) {
        FinderItem feedObject;
        jp1 liveInfo;
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(enterLiveParams, "enterLiveParams");
        super.e2(intent, enterLiveParams);
        if (this.f353356m) {
            BaseFinderFeed baseFinderFeed = this.f369882d.f369889h;
            long j16 = (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null) ? 0L : liveInfo.getLong(0);
            a aVar = a.f352760a;
            List list = this.f353354h;
            kotlin.jvm.internal.o.d(list);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.CommentDataTransfer", "passToLive liveId:" + ah0.v.t(j16) + ", cache size:" + list.size(), null);
            List list2 = a.f352762c;
            list2.clear();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((fd) obj).getType() != 100000) {
                    arrayList.add(obj);
                }
            }
            list2.addAll(arrayList);
            a.f352761b = j16;
            a04 a04Var = (a04) enterLiveParams.getCustom(7);
            if (a04Var == null) {
                a04Var = new a04();
            }
            a04Var.set(19, Boolean.TRUE);
            enterLiveParams.set(7, a04Var);
        }
    }

    @Override // u42.h
    public void onLiveEnd() {
        this.f353354h.clear();
    }

    @Override // u42.h
    public void x3(v61 resp) {
        BaseFinderFeed baseFinderFeed;
        FinderItem feedObject;
        String description;
        BaseFinderFeed baseFinderFeed2;
        FinderItem feedObject2;
        FinderObject finderObject;
        String username;
        String nickname;
        String headUrl;
        kotlin.jvm.internal.o.g(resp, "resp");
        List list = this.f353354h;
        if (list.isEmpty()) {
            String string = resp.getString(38);
            boolean z16 = string == null || string.length() == 0;
            u42.g gVar = this.f369882d;
            String str = "";
            if (z16 ? (baseFinderFeed = gVar.f369889h) == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (description = feedObject.getDescription()) == null : (description = resp.getString(38)) == null) {
                description = "";
            }
            if (!(description.length() > 0) || (baseFinderFeed2 = gVar.f369889h) == null || (feedObject2 = baseFinderFeed2.getFeedObject()) == null || (finderObject = feedObject2.getFinderObject()) == null) {
                return;
            }
            ku1 ku1Var = new ku1();
            th1 th1Var = new th1();
            FinderContact finderContact = new FinderContact();
            FinderContact contact = finderObject.getContact();
            if (contact == null || (username = contact.getUsername()) == null) {
                username = "";
            }
            finderContact.setUsername(username);
            FinderContact contact2 = finderObject.getContact();
            if (contact2 == null || (nickname = contact2.getNickname()) == null) {
                nickname = "";
            }
            finderContact.setNickname(nickname);
            FinderContact contact3 = finderObject.getContact();
            if (contact3 != null && (headUrl = contact3.getHeadUrl()) != null) {
                str = headUrl;
            }
            finderContact.setHeadUrl(str);
            th1Var.set(0, finderContact);
            ku1Var.set(8, th1Var);
            ku1Var.set(2, description);
            ku1Var.set(3, 100000);
            vc vcVar = new vc(ku1Var);
            list.add(vcVar);
            com.tencent.mm.sdk.platformtools.m2.j(this.f353351e, "appendWelcomeTip:" + vcVar.f335030a.getString(2), null);
        }
    }
}
