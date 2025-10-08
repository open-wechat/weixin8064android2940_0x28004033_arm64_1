package i72;

import android.os.Bundle;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import md2.j4;
import qb2.dd;
import qb2.e4;
import qb2.h4;
import qb2.nc;
import wq4.g21;
import wq4.na4;
import wq4.th1;
import wq4.v61;
import wq4.xa1;
import wq4.za1;
import zd2.d4;

/* loaded from: classes3.dex */
public final class h extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public Integer f267759m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public final void N3(LinkedList linkedList) {
        Object next;
        String str = ((zd2.x0) business(zd2.x0.class)).f444316p.f411178n;
        if (str == null) {
            str = "";
        }
        int i16 = 0;
        for (Object obj : linkedList) {
            int i17 = i16 + 1;
            Object obj2 = null;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            l92.a aVar = (l92.a) obj;
            ArrayList arrayList = ki0.v.f289678a.f289679a;
            kotlin.jvm.internal.o.f(arrayList, "getRemoteUserConfigList(...)");
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(((ki0.t) next).f289670d, aVar.b())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ki0.t tVar = (ki0.t) next;
            if (tVar != null) {
                tVar.f289677n = aVar.f296807b.f296835e;
            }
            List list = ((d4) business(d4.class)).f443714w;
            kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
            synchronized (list) {
                Iterator it5 = list.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    Object next2 = it5.next();
                    if (kotlin.jvm.internal.o.b(((xd2.p) next2).f422719a, aVar.b())) {
                        obj2 = next2;
                        break;
                    }
                }
            }
            xd2.p pVar = (xd2.p) obj2;
            if (pVar != null) {
                pVar.f422741w = aVar.f296807b.f296835e;
            }
            if (kotlin.jvm.internal.o.b(aVar.b(), str)) {
                ki0.w wVar = ki0.v.f289678a;
                int i18 = aVar.f296807b.f296835e;
                int size = wVar.f289679a.size();
                wVar.f289680b = i18;
                wVar.f289681c = size;
            }
            i16 = i17;
        }
    }

    public final void O3(String focusUserId) {
        LinkedList linkedList;
        Object obj;
        Object next;
        kotlin.jvm.internal.o.g(focusUserId, "focusUserId");
        l92.c cVar = (l92.c) ((d4) business(d4.class)).B.getValue();
        if (cVar == null || (linkedList = cVar.f296817a) == null) {
            return;
        }
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            linkedList2.add(((l92.a) it.next()).a());
        }
        Iterator it5 = linkedList2.iterator();
        while (true) {
            obj = null;
            if (!it5.hasNext()) {
                next = null;
                break;
            } else {
                next = it5.next();
                if (kotlin.jvm.internal.o.b(((l92.a) next).b(), focusUserId)) {
                    break;
                }
            }
        }
        l92.a aVar = (l92.a) next;
        Iterator it6 = linkedList2.iterator();
        while (true) {
            if (!it6.hasNext()) {
                break;
            }
            Object next2 = it6.next();
            boolean z16 = true;
            if (((l92.a) next2).f296807b.f296835e != 1) {
                z16 = false;
            }
            if (z16) {
                obj = next2;
                break;
            }
        }
        l92.a aVar2 = (l92.a) obj;
        if (aVar2 != null && aVar != null) {
            l92.h hVarA = aVar.f296807b.a();
            l92.h hVar = aVar2.f296807b;
            kotlin.jvm.internal.o.g(hVar, "<set-?>");
            aVar.f296807b = hVar;
            aVar2.f296807b = hVarA;
        }
        N3(linkedList2);
    }

    public final void P3(String micId) {
        xd2.p pVar;
        Object next;
        kotlin.jvm.internal.o.g(micId, "micId");
        List list = ((d4) business(d4.class)).A;
        if (list != null) {
            synchronized (list) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (x8.D0(((xd2.p) next).f422724f, micId)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
            }
            pVar = (xd2.p) next;
        } else {
            pVar = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("AnchorMicCloudController", "anchor start accept link mic micId: " + micId + " curLinkUser: " + pVar + " size: " + ((d4) business(d4.class)).A.size(), null);
        if (pVar != null) {
            th1 th1Var = new th1();
            FinderContact finderContact = new FinderContact();
            finderContact.setUsername(pVar.f422721c);
            finderContact.setNickname(pVar.f422722d);
            finderContact.setHeadUrl(pVar.f422720b);
            th1Var.set(0, finderContact);
            zb2.h hVar = zb2.h.f443354a;
            String str = pVar.f422724f;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LinkMicTimeoutTimer", "startAcceptMicTimer micId:" + str + " delay:10000", null);
            if (str != null) {
                zb2.e eVar = new zb2.e();
                eVar.f443351d = str;
                zb2.h.f443358e.put(str, eVar);
                com.tencent.mm.sdk.platformtools.x3.i(eVar, 10000L);
            }
            h4 h4Var = ((d4) business(d4.class)).Y;
            if (h4Var != null && h4Var.g()) {
                int i16 = ki0.v.f289678a.f289680b;
                List list2 = ((d4) business(d4.class)).A;
                kotlin.jvm.internal.o.f(list2, "<get-linkMicUserInfoList>(...)");
                ArrayList arrayList = new ArrayList();
                for (Object obj : list2) {
                    xd2.p pVar2 = (xd2.p) obj;
                    if ((kotlin.jvm.internal.o.b(pVar2.f422738t, Boolean.TRUE) || pVar2.f422726h) ? false : true) {
                        arrayList.add(obj);
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("AnchorMicCloudController", "adjustCrossRoomUserPosValid curList = " + arrayList, null);
                ArrayList arrayList2 = new ArrayList();
                HashMap map = new HashMap();
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    xd2.p pVar3 = (xd2.p) it5.next();
                    int i17 = pVar3.f422741w;
                    if (i17 <= 0 || i17 > 5 || i17 == i16) {
                        arrayList2.add(pVar3);
                    } else if (map.containsKey(Integer.valueOf(i17))) {
                        arrayList2.add(pVar3);
                    } else {
                        map.put(Integer.valueOf(pVar3.f422741w), pVar3);
                    }
                }
                int i18 = 0;
                for (int i19 = 1; i19 < 6; i19++) {
                    if (!map.containsKey(Integer.valueOf(i19)) && i19 != i16) {
                        int i26 = i18 + 1;
                        xd2.p pVar4 = (xd2.p) ph5.n0.Y(arrayList2, i18);
                        if (pVar4 != null) {
                            pVar4.f422741w = i19;
                        }
                        i18 = i26;
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("AnchorMicCloudController", "adjustCrossRoomUserPosValid result curList = " + arrayList, null);
            } else {
                int i27 = ki0.v.f289678a.f289680b;
                List<xd2.p> list3 = ((d4) business(d4.class)).A;
                com.tencent.mm.sdk.platformtools.m2.j("AnchorMicCloudController", "adjustUserPosValid curList = " + list3, null);
                ArrayList arrayList3 = new ArrayList();
                HashMap map2 = new HashMap();
                kotlin.jvm.internal.o.d(list3);
                for (xd2.p pVar5 : list3) {
                    int i28 = pVar5.f422741w;
                    if (i28 <= 0 || i28 > 9 || i28 == i27) {
                        arrayList3.add(pVar5);
                    } else if (map2.containsKey(Integer.valueOf(i28))) {
                        arrayList3.add(pVar5);
                    } else {
                        map2.put(Integer.valueOf(pVar5.f422741w), pVar5);
                    }
                }
                int i29 = 0;
                for (int i36 = 1; i36 < 10; i36++) {
                    if (!map2.containsKey(Integer.valueOf(i36)) && i36 != i27) {
                        int i37 = i29 + 1;
                        xd2.p pVar6 = (xd2.p) ph5.n0.Y(arrayList3, i29);
                        if (pVar6 != null) {
                            pVar6.f422741w = i36;
                        }
                        i29 = i37;
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("AnchorMicCloudController", "adjustUserPosValid result curList = " + list3, null);
            }
            dd ddVarK = nc.f334681a.k(getStore().getLiveRoomData());
            if (ddVarK != null) {
                long j16 = ((zd2.x0) business(zd2.x0.class)).f444317q.getLong(0);
                long j17 = ((zd2.x0) business(zd2.x0.class)).f444313m;
                String str2 = ((zd2.x0) business(zd2.x0.class)).f444321u;
                byte[] bArr = ((zd2.x0) business(zd2.x0.class)).f444314n;
                int i38 = pVar.f422723e;
                String str3 = pVar.f422719a;
                String str4 = pVar.f422724f;
                if (str4 == null) {
                    str4 = "";
                }
                int i39 = pVar.f422741w;
                e eVar2 = new e(pVar, this, th1Var, micId);
                e4 e4Var = (e4) ddVarK;
                StringBuilder sb6 = new StringBuilder("acceptAudienceLinkMic nickName: ");
                FinderContact finderContact2 = (FinderContact) th1Var.getCustom(0);
                sb6.append(finderContact2 != null ? finderContact2.getNickname() : null);
                sb6.append(" liveId:");
                sb6.append(j16);
                sb6.append(", objectId:");
                sb6.append(j17);
                sb6.append(", nonceId:");
                sb6.append(str2);
                sb6.append(", scene:1, micType:");
                sb6.append(i38);
                sb6.append(", userId:");
                sb6.append(str3);
                sb6.append(", sessionId:");
                sb6.append(str4);
                com.tencent.mm.sdk.platformtools.m2.j(e4Var.f334293d, sb6.toString(), null);
                xa1 xa1Var = new xa1();
                xa1Var.set(7, str4);
                xa1Var.set(0, th1Var);
                za1 za1Var = new za1();
                za1Var.set(1, Integer.valueOf(i38));
                za1Var.set(0, str3);
                za1Var.set(2, Integer.valueOf(i39));
                xa1Var.set(4, com.tencent.mm.protobuf.g.b(za1Var.toByteArray()));
                xa1Var.set(1, 20004);
                xa1Var.set(2, j4.f304079a.m());
                new rb2.b(j16, j17, str2, bArr, 1, xa1Var, eVar2).j();
            }
        }
    }

    public final void Q3(Bundle bundle, th0.q qVar) {
        String string;
        if (bundle == null || (string = bundle.getString("PARAM_FINDER_LIVE_FORCE_USER_ID")) == null) {
            string = "";
        }
        int i16 = bundle != null ? bundle.getInt("PARAM_FINDER_LIVE_MIC_MODE") : 0;
        if (bundle != null) {
            bundle.getInt("PARAM_FINDER_LIVE_MIC_ANCHOR_POSITION");
        }
        N3(((zd2.p2) business(zd2.p2.class)).f443982i);
        if (qVar != null) {
            qVar.f0(i16, string);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveMsg(g21 g21Var) {
        na4 na4Var;
        super.onLiveMsg(g21Var);
        if (this.f267759m != null || (na4Var = ((d4) business(d4.class)).T) == null) {
            return;
        }
        int i16 = (int) na4Var.f405535d;
        int i17 = ah0.v.y(i16, 32) ? 3 : ah0.v.y(i16, 64) ? 4 : 1;
        this.f267759m = Integer.valueOf(i17);
        com.tencent.mm.sdk.platformtools.m2.j("AnchorMicCloudController", "onLiveMsg first onMicModeChange currentMicMode: " + i17, null);
        th0.q qVarE = nc.f334681a.e();
        String str = ((zd2.x0) business(zd2.x0.class)).f444316p.f411178n;
        if (str == null) {
            str = "";
        }
        if (qVarE != null) {
            qVarE.f0(i17, str);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        ld2.u.d(this, null, null, new g(this, null), 3, null);
    }
}
