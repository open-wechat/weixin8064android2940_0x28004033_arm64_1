package rb2;

import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import g32.i4;
import gl.d4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import nt0.kc;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.g6;
import qb2.nc;
import qb2.w6;
import wq4.a15;
import wq4.jo1;
import wq4.kd;
import wq4.of5;
import wq4.oh5;
import wq4.q56;
import wq4.qo1;
import wq4.r21;
import wq4.s21;
import wq4.tk0;
import wq4.xo1;
import wq4.zr4;
import x52.nl;

/* loaded from: classes3.dex */
public final class r extends y {

    /* renamed from: y, reason: collision with root package name */
    public static final p f344038y = new p(null);

    /* renamed from: u, reason: collision with root package name */
    public final String f344039u;

    /* renamed from: v, reason: collision with root package name */
    public final JSONObject f344040v;

    /* renamed from: w, reason: collision with root package name */
    public final JSONObject f344041w;

    /* renamed from: x, reason: collision with root package name */
    public final r21 f344042x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(long j16, long j17, String objectNonceId, String str, int i16, byte[] bArr, int i17, int i18) throws JSONException {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        this.f344039u = "Finder.CgiFinderGetLiveGiftList";
        this.f344040v = new JSONObject();
        JSONObject jSONObject = new JSONObject();
        this.f344041w = jSONObject;
        r21 r21Var = new r21();
        this.f344042x = r21Var;
        r21Var.set(1, i4.f235504a.a(4053));
        r21Var.set(2, Long.valueOf(j16));
        r21Var.set(3, Long.valueOf(j17));
        r21Var.set(4, objectNonceId);
        r21Var.set(5, str);
        nc ncVar = nc.f334681a;
        r21Var.set(6, nc.f334680J);
        r21Var.set(7, Integer.valueOf(i16));
        r21Var.set(8, bArr != null ? com.tencent.mm.protobuf.g.b(bArr) : null);
        r21Var.set(9, np2.c.f(this.f338750n));
        r21Var.set(10, Integer.valueOf(i17));
        r21Var.set(11, Integer.valueOf(i18));
        jSONObject.put("liveId", j16);
        jSONObject.put("objectId", j17);
        jSONObject.put(d4.COL_USERNAME, str);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetLiveGiftList", "liveId:" + j16 + " pull_scene:" + i18 + " objectId:" + j17 + " objectNonceId:" + objectNonceId + " username:" + str + ",scene:" + r21Var.getInteger(7), null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = r21Var;
        s21 s21Var = new s21();
        s21Var.set(0, new kd());
        kd kdVar = (kd) s21Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = s21Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetliverewardgiftlist";
        lVar.f66577d = 4053;
        k(lVar.a());
    }

    public final String A(gl.i4 i4Var) {
        return "localGift : [id:" + i4Var.field_rewardProductId + ", businessType:" + i4Var.field_businessType + ", thumbnailFileUrl:" + i4Var.field_thumbnailFileUrl + ", previewUrl:" + i4Var.field_previewPagUrl + ", animationUrl:" + i4Var.field_animationPagUrl + ", thumbnailMd5:" + i4Var.field_thumbnailMd5 + ", previewMd5:" + i4Var.field_previewPagMd5 + ", animationMd5:" + i4Var.field_animationPagMd5 + ", type:" + i4Var.field_giftType + ", name:" + i4Var.field_name + ", price:" + i4Var.field_price + "\uff0cflag:" + i4Var.field_flag + ", state:" + i4Var.field_state + ", landscapeUrl" + i4Var.field_landscapePagUrl + ", landscapeMd5" + i4Var.field_landscapePagMd5 + ']';
    }

    public final void B(List list, zr4 zr4Var) {
        Object next;
        Object next2;
        LinkedList list2;
        Object next3;
        dd2.g gVarWc = ((v4) bv4.n0.c(v4.class)).Wc();
        List<z52.h> listX0 = gVarWc.x0();
        String str = this.f344039u;
        StringBuilder sb6 = new StringBuilder("[updateLocalGift] remoteGift = ");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((jo1) it.next()).getString(8));
        }
        sb6.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        w6 w6Var = w6.f335063a;
        w6.f335081s.clear();
        LinkedList linkedList = new LinkedList(list);
        int i16 = 0;
        if (zr4Var != null && (list2 = zr4Var.getList(0)) != null) {
            Iterator it5 = list2.iterator();
            while (it5.hasNext()) {
                jo1 jo1Var = (jo1) ((of5) it5.next()).getCustom(0);
                if (jo1Var != null) {
                    Iterator it6 = linkedList.iterator();
                    while (true) {
                        if (!it6.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it6.next();
                        String string = ((jo1) next3).getString(0);
                        String string2 = jo1Var.getString(0);
                        if (string2 == null) {
                            string2 = "";
                        }
                        if (kotlin.jvm.internal.o.b(string, string2)) {
                            break;
                        }
                    }
                    if (next3 == null) {
                        linkedList.add(jo1Var);
                    }
                }
            }
        }
        if (listX0.isEmpty()) {
            for (Object obj : linkedList) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                jo1 jo1Var2 = (jo1) obj;
                z52.h hVarB = z52.h.J1.b(jo1Var2);
                hVarB.field_giftIndex = i16;
                w6 w6Var2 = w6.f335063a;
                Map map = w6.f335081s;
                kotlin.jvm.internal.o.f(map, "<get-giftSortMap>(...)");
                map.put(hVarB.field_rewardProductId, Integer.valueOf(i16));
                ((v4) bv4.n0.c(v4.class)).Wc().O0(hVarB);
                com.tencent.mm.sdk.platformtools.m2.j(this.f344039u, f344038y.a(jo1Var2), null);
                i16 = i17;
            }
        } else {
            ArrayList<z52.h> arrayList2 = new ArrayList();
            HashMap map2 = new HashMap();
            for (z52.h hVar : listX0) {
                Iterator it7 = linkedList.iterator();
                while (true) {
                    if (it7.hasNext()) {
                        next = it7.next();
                        if (x8.D0(((jo1) next).getString(0), hVar.field_rewardProductId)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                boolean z16 = next == null;
                Iterator it8 = linkedList.iterator();
                while (true) {
                    if (!it8.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it8.next();
                    jo1 jo1Var3 = (jo1) next2;
                    if (x8.D0(jo1Var3.getString(0), hVar.field_rewardProductId) && !(x8.D0(jo1Var3.getString(2), hVar.field_thumbnailFileUrl) && x8.D0(jo1Var3.getString(3), hVar.field_previewPagUrl) && x8.D0(jo1Var3.getString(4), hVar.field_animationPagUrl) && x8.D0(jo1Var3.getString(13), hVar.field_landscapePagUrl))) {
                        break;
                    }
                }
                boolean z17 = next2 != null;
                String field_rewardProductId = hVar.field_rewardProductId;
                kotlin.jvm.internal.o.f(field_rewardProductId, "field_rewardProductId");
                map2.put(field_rewardProductId, Integer.valueOf(hVar.field_state));
                if (z16 || z17) {
                    arrayList2.add(hVar);
                    String field_rewardProductId2 = hVar.field_rewardProductId;
                    kotlin.jvm.internal.o.f(field_rewardProductId2, "field_rewardProductId");
                    map2.put(field_rewardProductId2, 0);
                }
                com.tencent.mm.sdk.platformtools.m2.j(this.f344039u, "localGiftDeprecated:" + z16 + ", localGiftUrlDeprecated:" + z17 + ' ' + A(hVar), null);
            }
            for (z52.h hVar2 : arrayList2) {
                int iDelete = gVarWc.f210251e.delete("FinderLiveGiftInfo", "rewardProductId=?", new String[]{"" + hVar2.field_rewardProductId});
                com.tencent.mm.sdk.platformtools.m2.j(this.f344039u, "remove " + iDelete + ' ' + A(hVar2), null);
            }
            int i18 = 0;
            for (Object obj2 : linkedList) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                jo1 jo1Var4 = (jo1) obj2;
                z52.h hVarB2 = z52.h.J1.b(jo1Var4);
                Integer num = (Integer) map2.get(jo1Var4.getString(0));
                hVarB2.field_state = num != null ? num.intValue() : 0;
                hVarB2.field_giftIndex = i18;
                w6 w6Var3 = w6.f335063a;
                Map map3 = w6.f335081s;
                kotlin.jvm.internal.o.f(map3, "<get-giftSortMap>(...)");
                map3.put(hVarB2.field_rewardProductId, Integer.valueOf(i18));
                ((v4) bv4.n0.c(v4.class)).Wc().O0(hVarB2);
                com.tencent.mm.sdk.platformtools.m2.j(this.f344039u, f344038y.a(jo1Var4), null);
                i18 = i19;
            }
        }
        w6 w6Var4 = w6.f335063a;
        w6.f335066d.clear();
        ArrayList arrayList3 = (ArrayList) ((v4) bv4.n0.c(v4.class)).Wc().x0();
        if (arrayList3.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderLiveGiftLoader", "skip fetch gift, giftList from db is nullOrNil", null);
        }
        Map map4 = w6.f335067e;
        kotlin.jvm.internal.o.d(map4);
        synchronized (map4) {
            for (Map.Entry entry : map4.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    Map map5 = w6.f335066d;
                    kotlin.jvm.internal.o.d(map5);
                    map5.put(entry.getKey(), entry.getValue());
                }
            }
        }
        Iterator it9 = arrayList3.iterator();
        while (it9.hasNext()) {
            z52.h hVar3 = (z52.h) it9.next();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftLoader", "[trySyncGift] giftFromDb: " + hVar3, null);
            Map map6 = w6.f335066d;
            kotlin.jvm.internal.o.d(map6);
            map6.put(hVar3.field_rewardProductId, hVar3);
        }
        w6.f335065c.clear();
        LinkedHashMap linkedHashMapG0 = ((v4) bv4.n0.c(v4.class)).Wc().G0();
        if (linkedHashMapG0 != null) {
            w6.f335065c = Collections.synchronizedMap(linkedHashMapG0);
        }
        StringBuilder sb7 = new StringBuilder("cur gift cache:");
        Map map7 = w6.f335066d;
        sb7.append(map7);
        sb7.append(", giftTabInfoList:");
        sb7.append(w6.f335065c);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftLoader", sb7.toString(), null);
        kotlin.jvm.internal.o.d(map7);
        synchronized (map7) {
            for (Map.Entry entry2 : map7.entrySet()) {
                String str2 = (String) entry2.getKey();
                z52.h hVar4 = (z52.h) entry2.getValue();
                w6 w6Var5 = w6.f335063a;
                kotlin.jvm.internal.o.d(hVar4);
                w6Var5.l(hVar4, str2);
            }
        }
    }

    @Override // qp2.j, sp2.j
    public JSONObject C() {
        return this.f344040v;
    }

    public final void D(LinkedList linkedList) throws JSONException {
        ((v4) bv4.n0.c(v4.class)).Wc().getClass();
        oh5.f0 f0Var = null;
        if (linkedList != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    qo1 qo1Var = (qo1) it.next();
                    String string = qo1Var.getString(0);
                    JSONArray jSONArray = new JSONArray();
                    LinkedList list = qo1Var.getList(1);
                    if (list != null) {
                        Iterator it5 = list.iterator();
                        while (it5.hasNext()) {
                            jSONArray.put(((jo1) it5.next()).getString(0));
                        }
                    }
                    jSONObject.put(string, jSONArray);
                }
                rg0.j1.u().d().x(y2.USERINFO_FINDER_LIVE_GIFT_TAB_INFO_STRING_SYNC, jSONObject.toString());
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftStorage", "[saveLiveGiftTabInfo] e:" + e16.getMessage(), null);
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            rg0.j1.u().d().x(y2.USERINFO_FINDER_LIVE_GIFT_TAB_INFO_STRING_SYNC, "");
        }
    }

    @Override // qp2.j
    public List p() {
        r21 r21Var = this.f344042x;
        return ph5.c0.i(new oh5.l("pull_scene", String.valueOf(r21Var.getInteger(11))), new oh5.l(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, String.valueOf(r21Var.getInteger(7))));
    }

    @Override // qp2.j, sp2.j
    public sp2.f x() {
        return sp2.f.f357891e;
    }

    @Override // qp2.j, sp2.j
    public JSONObject y() {
        return this.f344041w;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) throws JSONException {
        Object next;
        String string;
        s21 resp = (s21) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        String str2 = "[onCgiBack] scene:" + this.f344042x.getInteger(7) + ",errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread();
        String str3 = this.f344039u;
        String str4 = null;
        com.tencent.mm.sdk.platformtools.m2.j(str3, str2, null);
        if (i16 != 0 || i17 != 0) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str3, "resp = " + ah0.b0.g(resp), null);
        nc ncVar = nc.f334681a;
        h62.t tVar = (h62.t) ncVar.i(h62.t.class);
        if (tVar != null) {
            tVar.f259303h = true;
        }
        LinkedList list = resp.getList(1);
        kotlin.jvm.internal.o.f(list, "getGift_list(...)");
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (ah0.v.y(((jo1) next).getInteger(12), 4)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        jo1 jo1Var = (jo1) next;
        if (jo1Var != null) {
            zd2.f2 f2Var = (zd2.f2) nc.f334681a.i(zd2.f2.class);
            if (f2Var != null) {
                f2Var.D3(z52.h.J1.b(jo1Var));
            }
            com.tencent.mm.sdk.platformtools.m2.j(str3, "join fans club Gift : [id:" + jo1Var.getString(0) + ", type:" + jo1Var.getInteger(10) + ", name:" + jo1Var.getString(8) + ", price:" + jo1Var.getFloat(9) + "\uff0cflag:" + jo1Var.getInteger(12) + ']', null);
        }
        w6 w6Var = w6.f335063a;
        w6.f335078p = (xo1) resp.getCustom(5);
        w6.f335079q = (tk0) resp.getCustom(8);
        w6.f335080r = (q56) resp.getCustom(9);
        int i18 = 6;
        if (x8.L0(resp.getList(6))) {
            if (x8.L0(resp.getList(1))) {
                com.tencent.mm.sdk.platformtools.m2.s(str3, "resp.gift_list is nullOrNil", null);
                return;
            }
            D(null);
            List list2 = resp.getList(1);
            kotlin.jvm.internal.o.f(list2, "getGift_list(...)");
            B(list2, null);
            return;
        }
        LinkedList linkedList = new LinkedList();
        LinkedList list3 = resp.getList(6);
        if (list3 != null) {
            Iterator it5 = list3.iterator();
            while (it5.hasNext()) {
                linkedList.addAll(((qo1) it5.next()).getList(1));
            }
        }
        if (((Boolean) nl.f420472i5.p()).booleanValue()) {
            ah0.v.c0(linkedList, q.f344029d);
        }
        D(resp.getList(6));
        B(linkedList, (zr4) resp.getCustom(7));
        zr4 zr4Var = (zr4) resp.getCustom(7);
        if (zr4Var == null) {
            return;
        }
        w6 w6Var2 = w6.f335063a;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftLoader", "[savePkgGiftInfo] pkgResInfo:" + ah0.b0.g(zr4Var), null);
        w6Var2.f().clear();
        Map map = w6.f335073k;
        map.clear();
        w6.f335074l = zr4Var.getInteger(1);
        LinkedList list4 = zr4Var.getList(0);
        kotlin.jvm.internal.o.f(list4, "getResource_list(...)");
        Iterator it6 = list4.iterator();
        while (true) {
            boolean zHasNext = it6.hasNext();
            w6 w6Var3 = w6.f335063a;
            if (!zHasNext) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftLoader", "[updateGiftPage] pkgGiftList = " + map.keySet() + ", batchInfoList = " + w6Var3.f().keySet(), null);
                return;
            }
            of5 of5Var = (of5) it6.next();
            jo1 jo1Var2 = (jo1) of5Var.getCustom(0);
            if (jo1Var2 != null && (string = jo1Var2.getString(0)) != null) {
                if (!(string.length() > 0)) {
                    string = str4;
                }
                if (string != null) {
                    LinkedList list5 = of5Var.getList(1);
                    kotlin.jvm.internal.o.f(list5, "getBatch_list(...)");
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list5) {
                        w6 w6Var4 = w6Var3;
                        if (((a15) obj).getLong(i18) > ((long) kc.e())) {
                            arrayList.add(obj);
                        }
                        w6Var3 = w6Var4;
                        i18 = 6;
                    }
                    w6 w6Var5 = w6Var3;
                    if (!(!arrayList.isEmpty())) {
                        arrayList = null;
                    }
                    if (arrayList != null) {
                        if (w6Var5.f().containsKey(string)) {
                            LinkedList linkedList2 = (LinkedList) w6Var5.f().get(string);
                            if (linkedList2 != null) {
                                linkedList2.addAll(arrayList);
                            }
                        } else {
                            Map mapF = w6Var5.f();
                            kotlin.jvm.internal.o.f(mapF, "<get-giftPkgGiftBatchCache>(...)");
                            mapF.put(string, new LinkedList(arrayList));
                        }
                    }
                    LinkedList linkedList3 = (LinkedList) w6Var5.f().get(string);
                    if (linkedList3 != null) {
                        ph5.g0.t(linkedList3, g6.f334387d);
                    }
                    jo1 jo1Var3 = (jo1) of5Var.getCustom(0);
                    if (jo1Var3 != null) {
                        Collection collection = (Collection) w6Var5.f().get(string);
                        if (!(collection == null || collection.isEmpty())) {
                            map.put(string, z52.h.J1.b(jo1Var3));
                        }
                    }
                    w6Var5.j(string);
                }
            }
            i18 = 6;
            str4 = null;
        }
    }
}
