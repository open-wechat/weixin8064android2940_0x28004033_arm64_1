package g32;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.eh2;
import wq4.fe2;
import wq4.fq2;
import wq4.gq2;
import wq4.ih0;
import wq4.jd2;
import wq4.kr2;
import wq4.lk2;
import wq4.ma5;
import wq4.ra5;
import wq4.rp2;
import wq4.rq0;
import wq4.u14;
import wq4.wr0;

/* loaded from: classes9.dex */
public final class m6 extends qp2.u {

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f235569g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f235570h;

    /* renamed from: i, reason: collision with root package name */
    public final int f235571i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f235572m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f235573n;

    /* renamed from: o, reason: collision with root package name */
    public sp2.f f235574o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x08b4  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x09a5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0ad0  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0b19  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0b80  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x0ba8 A[LOOP:3: B:467:0x0ba2->B:469:0x0ba8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:472:0x0bd5  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0c14  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0c1d  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x0c38  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0c44  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0c4f  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x0c5f  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x0ca3  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x0cac  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x0ce0  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x0cf8  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x0d03  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0d14  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0d1e  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0d2f  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x0d39  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0d4a  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x0db5  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x0de6 A[LOOP:5: B:520:0x0de0->B:522:0x0de6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public m6(java.lang.String r38, java.util.List r39, byte[] r40, int r41, int r42, b32.m1 r43) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 3589
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g32.m6.<init>(java.lang.String, java.util.List, byte[], int, int, b32.m1):void");
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        LinkedList list;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderSync", "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        kotlin.jvm.internal.o.e(v0Var, "null cannot be cast to non-null type com.tencent.mm.modelbase.CommReqResp");
        com.tencent.mm.modelbase.o oVar = (com.tencent.mm.modelbase.o) v0Var;
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderSyncResponse");
        gq2 gq2Var = (gq2) fVar;
        if (i17 >= 4) {
            this.f235574o = sp2.f.f357890d;
        }
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.protobuf.g byteString = gq2Var.getByteString(10);
            if (byteString != null) {
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_SYNC_LAST_BUFF_STRING_SYNC, x8.l(byteString.f181696a));
            } else {
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_SYNC_LAST_BUFF_STRING_SYNC, "");
            }
            ql3.f.INSTANCE.idkeyStat(1279L, 11L, 1L, false);
            wr0 wr0Var = (wr0) gq2Var.getCustom(8);
            int i19 = 0;
            if (wr0Var != null) {
                StringBuilder sb6 = new StringBuilder("[onGYNetEnd] check_expire_info=");
                sb6.append("check_expire_interval_sec=" + wr0Var.getInteger(1) + ", check_expire_max_count=" + wr0Var.getInteger(2) + ", check_expire_valid=" + wr0Var.getInteger(0));
                com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderSync", sb6.toString(), null);
                if (wr0Var.getInteger(0) == 1) {
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_RED_DOT_EXPIRED_INFO_STRING_SYNC, x8.l(wr0Var.toByteArray()));
                }
            }
            jd2 jd2Var = (jd2) gq2Var.getCustom(11);
            if (jd2Var != null && (list = jd2Var.getList(0)) != null) {
                ArrayList<FinderObject> arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    FinderObject finderObject = (FinderObject) ((fe2) it.next()).getCustom(0);
                    if (finderObject != null) {
                        arrayList.add(finderObject);
                    }
                }
                for (FinderObject finderObject2 : arrayList) {
                    cl2.k kVar = cl2.k.f24702a;
                    o30 o30Var = FinderItem.Companion;
                    kotlin.jvm.internal.o.d(finderObject2);
                    FinderItem finderItemA = o30Var.a(finderObject2, i19);
                    com.tencent.mm.protobuf.f fVar2 = oVar.f66620a.f66594a;
                    kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderSyncRequest");
                    rq0 rq0Var = (rq0) ((fq2) fVar2).getCustom(6);
                    kVar.n(finderItemA, new cl2.i(3565, rq0Var != null ? rq0Var.getLong(5) : 0L));
                    i19 = 0;
                }
            }
            LinkedList<ma5> list2 = gq2Var.getList(13);
            if (list2 != null) {
                StringBuilder sb7 = new StringBuilder("discardReddotInFindMoreTab config=");
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(list2, 10));
                for (ma5 ma5Var : list2) {
                    arrayList2.add(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE + ma5Var.getInteger(1) + ",accumulate_expose_interval=" + ma5Var.getInteger(2) + ",last_expose_interval=" + ma5Var.getInteger(3) + ",path=" + x8.c1(ma5Var.getList(0), ","));
                }
                sb7.append(arrayList2);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderSync", sb7.toString(), null);
                com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
                com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_SYNC_RED_DOT_DISCARD_CONFIG_STRING_SYNC;
                u14 u14Var = new u14();
                u14Var.set(0, list2);
                r2VarD.x(y2Var, x8.l(u14Var.toByteArray()));
            }
            LinkedList list3 = gq2Var.getList(12);
            if (list3 != null) {
                com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
                com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_FINDER_SYNC_RED_DOT_FREQ_CTRL_CONFIG_STRING_SYNC;
                ra5 ra5Var = new ra5();
                ra5Var.set(0, list3);
                r2VarD2.x(y2Var2, x8.l(ra5Var.toByteArray()));
            }
            eh2 eh2Var = (eh2) gq2Var.getCustom(14);
            if (eh2Var != null) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderSync", "popup_client_freq_config expose_quota=" + eh2Var.getInteger(0) + ",expose_interval=" + eh2Var.getInteger(1), null);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_SYNC_POPUP_CLIENT_FREQ_CONFIG_STRING_SYNC, x8.l(eh2Var.toByteArray()));
            }
        } else {
            ql3.f.INSTANCE.idkeyStat(1279L, 12L, 1L, false);
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235570h;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    public final void O(rp2 rp2Var) {
        String strV = rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_FINDER_REDDOT_MENTION_ENTRANCE_LAST_EXPOSE_INFO_STRING_SYNC, "");
        if (strV == null || strV.length() == 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(strV);
            rp2Var.set(2, Long.valueOf(jSONObject.optInt("LATEST_FINDER_MENTION_EXPOSE_NUM", 0)));
            rp2Var.set(1, Long.valueOf(jSONObject.optInt("LATEST_FINDER_MENTION_EXPOSE_TIME", 0)));
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.NetSceneFinderSync", e16, "buildFinderMentionExposeClientStatus", new Object[0]);
        }
    }

    public final int P() {
        com.tencent.mm.protobuf.f fVar = this.f235569g.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderSyncResponse");
        return ((gq2) fVar).getInteger(2);
    }

    public final ih0 Q() {
        com.tencent.mm.protobuf.f fVar = this.f235569g.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderSyncResponse");
        return (ih0) ((gq2) fVar).getCustom(9);
    }

    public final Map R() {
        return (Map) this.f235573n.getValue();
    }

    public final void S(LinkedList linkedList) {
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            lk2 lk2Var = (lk2) it.next();
            com.tencent.mm.protobuf.g gVar = lk2Var.f404149v;
            if (gVar != null) {
                lk2 lk2Var2 = new lk2();
                lk2Var2.f404149v = gVar;
                LinkedList<kr2> show_infos = lk2Var.f404137g;
                kotlin.jvm.internal.o.f(show_infos, "show_infos");
                for (kr2 kr2Var : show_infos) {
                    LinkedList linkedList3 = lk2Var2.f404137g;
                    kr2 kr2Var2 = new kr2();
                    kr2Var2.f403377i = kr2Var.f403377i;
                    linkedList3.add(kr2Var2);
                }
                linkedList2.add(lk2Var2);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderSync", "[optCtrlInfoReport] " + j42.n0.e(lk2Var2), null);
            } else {
                linkedList2.add(lk2Var);
            }
        }
        linkedList.clear();
        linkedList.addAll(linkedList2);
    }

    public final String T(LinkedList linkedList) {
        try {
            ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                lk2 lk2Var = (lk2) it.next();
                StringBuilder sb6 = new StringBuilder();
                sb6.append(lk2Var.f404138h);
                sb6.append(" path=");
                LinkedList show_infos = lk2Var.f404137g;
                kotlin.jvm.internal.o.f(show_infos, "show_infos");
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(show_infos, 10));
                Iterator it5 = show_infos.iterator();
                while (it5.hasNext()) {
                    arrayList2.add(((kr2) it5.next()).f403377i);
                }
                sb6.append(arrayList2);
                arrayList.add(sb6.toString());
            }
            return String.valueOf(arrayList);
        } catch (Exception e16) {
            String message = e16.getMessage();
            return message == null ? "exception" : message;
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235570h = u0Var;
        return dispatch(sVar, this.f235569g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3565;
    }

    @Override // qp2.u, sp2.j
    public sp2.f x() {
        return this.f235574o;
    }
}
