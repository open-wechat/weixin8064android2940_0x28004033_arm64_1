package nm1;

import android.content.Context;
import android.database.Cursor;
import android.os.Looper;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.y2;
import gm1.t0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import nt0.x1;
import om1.j;
import om1.k;
import om1.n;
import om1.p;
import p53.u0;
import rg0.j1;
import um1.i0;

/* loaded from: classes13.dex */
public class f {

    /* renamed from: b */
    public static boolean f312733b;

    /* renamed from: c */
    public static boolean f312734c;

    /* renamed from: a */
    public final Context f312735a;

    public f(Context context) {
        this.f312735a = context;
        f312734c = false;
    }

    public static boolean a(int i16) {
        ArrayList arrayList;
        Integer num = (Integer) t0.ga().a("key_share_card_show_type");
        if (num == null || num.intValue() == 0) {
            return false;
        }
        if (i16 != 0) {
            return (i16 != 10 || (arrayList = (ArrayList) t0.ga().a("key_share_card_local_city_ids")) == null || arrayList.size() == 0) ? false : true;
        }
        ArrayList arrayList2 = (ArrayList) t0.ga().a("key_share_card_other_city_ids");
        return (arrayList2 == null || arrayList2.size() == 0) ? false : true;
    }

    public static boolean b() {
        ArrayList arrayList = (ArrayList) t0.ga().a("key_share_card_local_city_ids");
        return arrayList != null && arrayList.size() > 0;
    }

    public static boolean c() {
        ArrayList arrayList = (ArrayList) t0.ga().a("key_share_card_other_city_ids");
        return arrayList != null && arrayList.size() > 0;
    }

    public static int d(String str) {
        Integer num;
        Map map = (Map) t0.ga().a("key_share_card_count_map");
        if (map == null || (num = (Integer) map.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    public static ArrayList e(int i16) {
        if (i16 == 1) {
            ArrayList arrayList = (ArrayList) t0.ga().a("key_share_card_local_city_ids");
            if (arrayList != null && arrayList.size() != 0) {
                return arrayList;
            }
            m2.e("MicroMsg.ShareCardDataMgr", "getCardIds() ids == null || ids.size() == 0 for showType == " + i16, null);
            return f(i16);
        }
        if (i16 != 2) {
            return null;
        }
        ArrayList arrayList2 = (ArrayList) t0.ga().a("key_share_card_other_city_ids");
        if (arrayList2 != null && arrayList2.size() != 0) {
            return arrayList2;
        }
        m2.e("MicroMsg.ShareCardDataMgr", "getCardIds() ids == null || ids.size() == 0 for showType == " + i16, null);
        return f(i16);
    }

    public static ArrayList f(int i16) {
        j jVar = (j) t0.ga().a("key_share_card_layout_data");
        if (jVar == null) {
            m2.e("MicroMsg.ShareCardDataMgr", "getCardIdsByType() data == null for showType = " + i16, null);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i17 = 0;
        if (i16 == 1) {
            LinkedList linkedList = jVar.f320874a;
            if (linkedList != null && linkedList.size() > 0) {
                while (i17 < jVar.f320874a.size()) {
                    k kVar = (k) jVar.f320874a.get(i17);
                    if (!arrayList2.contains(kVar.f320884b)) {
                        String strR0 = t0.Sa().R0(kVar.f320884b);
                        if (!TextUtils.isEmpty(strR0) && !arrayList.contains(strR0)) {
                            arrayList.add(strR0);
                        } else if (!arrayList.contains(kVar.f320883a)) {
                            arrayList.add(kVar.f320883a);
                        }
                        arrayList2.add(kVar.f320884b);
                    }
                    i17++;
                }
                t0.ga().b("key_share_card_local_city_ids", arrayList);
            }
            return arrayList;
        }
        if (i16 != 2) {
            return null;
        }
        LinkedList linkedList2 = jVar.f320875b;
        if (linkedList2 != null && linkedList2.size() > 0) {
            while (i17 < jVar.f320875b.size()) {
                k kVar2 = (k) jVar.f320875b.get(i17);
                if (!arrayList2.contains(kVar2.f320884b)) {
                    String strR02 = t0.Sa().R0(kVar2.f320884b);
                    if (!TextUtils.isEmpty(strR02) && !arrayList.contains(strR02)) {
                        arrayList.add(strR02);
                    } else if (!arrayList.contains(kVar2.f320883a)) {
                        arrayList.add(kVar2.f320883a);
                    }
                    arrayList2.add(kVar2.f320884b);
                }
                i17++;
            }
            t0.ga().b("key_share_card_other_city_ids", arrayList);
        }
        return arrayList;
    }

    public static ArrayList h(String str) {
        Map map = (Map) t0.ga().a("key_share_user_info_map");
        if (map == null) {
            map = new HashMap();
        }
        ArrayList arrayList = (ArrayList) map.get(str);
        return arrayList == null ? new ArrayList() : arrayList;
    }

    public static String i(Context context, ArrayList arrayList, int i16) {
        if (arrayList == null || arrayList.size() == 0) {
            m2.e("MicroMsg.ShareCardDataMgr", "getShareUserName\uff0c username_list == null || username_list.size() == 0", null);
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        for (int i17 = 0; i17 < arrayList.size() && i17 < 2; i17++) {
            if (i17 != 0) {
                sb6.append("\u3001");
            }
            u0 u0Var = (u0) n0.c(u0.class);
            String str = (String) arrayList.get(i17);
            ((o53.a) u0Var).getClass();
            String strE = x1.e(str);
            u0 u0Var2 = (u0) n0.c(u0.class);
            String str2 = (String) arrayList.get(i17);
            ((o53.a) u0Var2).getClass();
            String strC = x1.c(str2);
            if (TextUtils.isEmpty(strE)) {
                sb6.append(strC);
            } else {
                sb6.append(strE);
            }
        }
        if (context != null) {
            return (arrayList.size() == 1 || arrayList.size() == 2) ? context.getString(R.string.avf, sb6.toString()) : context.getString(R.string.auz, sb6.toString(), Integer.valueOf(arrayList.size()));
        }
        m2.e("MicroMsg.ShareCardDataMgr", "context == null", null);
        return "";
    }

    public static boolean m(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        ArrayList arrayList = (ArrayList) t0.ga().a("key_share_card_other_city_top_info_list");
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            n nVar = (n) it.next();
            if (nVar != null && str.equals(nVar.f320890a) && nVar.f320891b == 1) {
                return true;
            }
        }
        return false;
    }

    public static void p(Context context, cm1.j jVar) {
        m2.j("MicroMsg.ShareCardDataMgr", "updateShareCardData()", null);
        m2.j("MicroMsg.ShareCardDataMgr", "card id:" + jVar.g() + " cardtpid:" + jVar.f(), null);
        String strG = jVar.g();
        String strF = jVar.f();
        if (f312733b) {
            m2.j("MicroMsg.ShareCardDataMgr", "is isUpdating data, don't do updateCardIdsListByCardId", null);
        } else {
            m2.j("MicroMsg.ShareCardDataMgr", "do updateCardIdsListByCardId", null);
            f312733b = true;
            ArrayList arrayListE = e(1);
            if (arrayListE != null && arrayListE.contains(strG)) {
                arrayListE.remove(strG);
                String strD1 = t0.Sa().d1(strG, strF);
                if (!TextUtils.isEmpty(strD1)) {
                    arrayListE.add(strD1);
                }
                t0.ga().b("key_share_card_local_city_ids", arrayListE);
            }
            ArrayList arrayListE2 = e(2);
            if (arrayListE2 != null && arrayListE2.contains(strG)) {
                arrayListE2.remove(strG);
                String strD12 = t0.Sa().d1(strG, strF);
                if (!TextUtils.isEmpty(strD12)) {
                    arrayListE2.add(strD12);
                }
                t0.ga().b("key_share_card_other_city_ids", arrayListE2);
            }
            f312733b = false;
        }
        if (context != null) {
            String strF2 = jVar.f();
            m2.j("MicroMsg.ShareCardDataMgr", "updateCardCountbyCardTpId() card_tp_id:" + strF2, null);
            Map map = (Map) t0.ga().a("key_share_card_count_map");
            if (map == null) {
                map = new HashMap();
            }
            Map map2 = (Map) t0.ga().a("key_share_card_username_map");
            if (map2 == null) {
                map2 = new HashMap();
            }
            int iO0 = t0.Sa().O0(strF2);
            map.put(strF2, Integer.valueOf(iO0));
            map2.put(strF2, i(context, t0.Sa().S0(strF2, 99), iO0));
            t0.ga().b("key_share_card_count_map", map);
            t0.ga().b("key_share_card_username_map", map2);
        }
        String strG2 = jVar.g();
        String strF3 = jVar.f();
        String strA = jVar.a();
        Map map3 = (Map) t0.ga().a("key_share_user_info_map");
        if (map3 == null) {
            map3 = new HashMap();
        }
        ArrayList arrayList = (ArrayList) map3.get(strF3);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            p pVar = (p) arrayList.get(i16);
            if (strA != null && strA.equals(pVar.f320894a)) {
                pVar.f320898e = false;
                pVar.f320896c--;
                pVar.f320897d.remove(strG2);
                arrayList.set(i16, pVar);
            }
        }
        map3.put(strF3, arrayList);
        t0.ga().b("key_share_user_info_map", map3);
        r(jVar.f());
    }

    public static void r(String str) {
        m2.j("MicroMsg.ShareCardDataMgr", "updateShareUserInfo()", null);
        if (TextUtils.isEmpty(str)) {
            m2.e("MicroMsg.ShareCardDataMgr", "updateShareUserInfo(), card_tp_id is empty", null);
        } else {
            ot4.d.b(new d(str, new q3(Looper.getMainLooper())), "updateShareUserInfo_thread");
        }
    }

    public int g() {
        Cursor cursorA = t0.Ka().f254398d.a("select count(*) from UserCardInfo where (status=0 OR status=5) AND card_type=10", null, 2);
        if (cursorA != null) {
            i = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
            cursorA.close();
        }
        return i;
    }

    public void j() {
        if (((j) t0.ga().a("key_share_card_layout_data")) != null) {
            m2.j("MicroMsg.ShareCardDataMgr", "the share card layout cache is valid!", null);
            return;
        }
        m2.e("MicroMsg.ShareCardDataMgr", "initShareCardLayoutData, data cache is empty!, load data from db!", null);
        String str = (String) j1.u().d().m(y2.USERINFO_CARD_SHARECARD_LAYOUT_JSON_STRING_SYNC, "");
        if (TextUtils.isEmpty(str)) {
            m2.e("MicroMsg.ShareCardDataMgr", "initShareCardLayoutData, json is empty", null);
            return;
        }
        j jVarB = i0.b(str);
        if (jVarB == null) {
            m2.e("MicroMsg.ShareCardDataMgr", "load share card layout data fail!", null);
            return;
        }
        m2.j("MicroMsg.ShareCardDataMgr", "load share card layout data success!", null);
        t0.ga().b("key_share_card_layout_data", jVarB);
        n(jVarB, true);
    }

    public boolean k() {
        j jVar = (j) t0.ga().a("key_share_card_layout_data");
        if (jVar == null) {
            return true;
        }
        return jVar.f320877d;
    }

    public boolean l() {
        j jVar = (j) t0.ga().a("key_share_card_layout_data");
        if (jVar == null) {
            return true;
        }
        return jVar.f320878e;
    }

    public final void n(j jVar, boolean z16) {
        String str;
        if (jVar == null) {
            m2.e("MicroMsg.ShareCardDataMgr", "don't parserShareCardListData, data is null", null);
            return;
        }
        m2.j("MicroMsg.ShareCardDataMgr", "parserShareCardListData()", null);
        String str2 = "key_share_card_annoucement_map";
        Map map = (Map) t0.ga().a("key_share_card_annoucement_map");
        if (map == null) {
            map = new HashMap();
        }
        String str3 = "key_share_card_count_map";
        Map map2 = (Map) t0.ga().a("key_share_card_count_map");
        if (map2 == null) {
            map2 = new HashMap();
        }
        String str4 = "key_share_card_username_map";
        Map map3 = (Map) t0.ga().a("key_share_card_username_map");
        if (map3 == null) {
            map3 = new HashMap();
        }
        String str5 = "key_share_card_local_city_ids";
        ArrayList arrayList = (ArrayList) t0.ga().a("key_share_card_local_city_ids");
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        String str6 = "key_share_card_other_city_ids";
        ArrayList arrayList2 = (ArrayList) t0.ga().a("key_share_card_other_city_ids");
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
        }
        ArrayList arrayList3 = (ArrayList) t0.ga().a("key_share_card_other_city_top_info_list");
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
        }
        if (z16) {
            arrayList.clear();
            arrayList2.clear();
            arrayList3.clear();
        }
        ArrayList arrayList4 = new ArrayList();
        LinkedList linkedList = jVar.f320874a;
        Context context = this.f312735a;
        if (linkedList != null && linkedList.size() > 0) {
            int i16 = 0;
            while (i16 < jVar.f320874a.size()) {
                k kVar = (k) jVar.f320874a.get(i16);
                String str7 = str6;
                if (TextUtils.isEmpty(kVar.f320885c)) {
                    str = str5;
                } else {
                    str = str5;
                    map.put(kVar.f320884b, kVar.f320885c);
                }
                int iO0 = t0.Sa().O0(kVar.f320884b);
                String str8 = str4;
                map2.put(kVar.f320884b, Integer.valueOf(iO0));
                String str9 = str3;
                String str10 = str2;
                map3.put(kVar.f320884b, i(context, t0.Sa().S0(kVar.f320884b, 99), iO0));
                if (!arrayList4.contains(kVar.f320884b)) {
                    String strR0 = t0.Sa().R0(kVar.f320884b);
                    if (!TextUtils.isEmpty(strR0) && !arrayList.contains(strR0)) {
                        arrayList.add(strR0);
                    } else if (!arrayList.contains(kVar.f320883a)) {
                        arrayList.add(kVar.f320883a);
                    }
                    arrayList4.add(kVar.f320884b);
                    n nVar = new n();
                    nVar.f320890a = kVar.f320884b;
                    nVar.f320891b = kVar.f320886d;
                    arrayList3.add(nVar);
                }
                i16++;
                str6 = str7;
                str5 = str;
                str4 = str8;
                str3 = str9;
                str2 = str10;
            }
        }
        String str11 = str2;
        String str12 = str3;
        String str13 = str4;
        String str14 = str5;
        String str15 = str6;
        arrayList4.clear();
        LinkedList linkedList2 = jVar.f320875b;
        if (linkedList2 != null && linkedList2.size() > 0) {
            for (int i17 = 0; i17 < jVar.f320875b.size(); i17++) {
                k kVar2 = (k) jVar.f320875b.get(i17);
                if (!TextUtils.isEmpty(kVar2.f320885c)) {
                    map.put(kVar2.f320884b, kVar2.f320885c);
                }
                int iO02 = t0.Sa().O0(kVar2.f320884b);
                map2.put(kVar2.f320884b, Integer.valueOf(iO02));
                map3.put(kVar2.f320884b, i(context, t0.Sa().S0(kVar2.f320884b, 99), iO02));
                if (!arrayList4.contains(kVar2.f320884b)) {
                    String strR02 = t0.Sa().R0(kVar2.f320884b);
                    if (!TextUtils.isEmpty(strR02) && !arrayList2.contains(strR02)) {
                        arrayList2.add(strR02);
                    } else if (!arrayList2.contains(kVar2.f320883a)) {
                        arrayList2.add(kVar2.f320883a);
                    }
                    arrayList4.add(kVar2.f320884b);
                    n nVar2 = new n();
                    nVar2.f320890a = kVar2.f320884b;
                    nVar2.f320891b = kVar2.f320886d;
                    arrayList3.add(nVar2);
                }
            }
        }
        t0.ga().b(str11, map);
        t0.ga().b(str12, map2);
        t0.ga().b(str13, map3);
        t0.ga().b("key_share_card_local_city", jVar.f320876c);
        t0.ga().b(str14, arrayList);
        t0.ga().b(str15, arrayList2);
        t0.ga().b("key_share_card_other_city_top_info_list", arrayList3);
    }

    public final void o(j jVar, j jVar2, boolean z16) {
        int size;
        int size2;
        LinkedList linkedList;
        LinkedList linkedList2;
        LinkedList linkedList3;
        LinkedList linkedList4;
        LinkedList linkedList5;
        LinkedList linkedList6;
        LinkedList linkedList7;
        LinkedList linkedList8;
        if (jVar == null && jVar2 == null) {
            m2.e("MicroMsg.ShareCardDataMgr", "don't updateCategoryType(), newData == null && oldData == null", null);
            return;
        }
        if (jVar != null && jVar.f320875b == null && jVar.f320874a == null && jVar2 != null && jVar2.f320875b == null && jVar2.f320874a == null) {
            m2.e("MicroMsg.ShareCardDataMgr", "don't updateCategoryType(), newData.local_city_list == null && oldData.local_city_list == null", null);
            return;
        }
        m2.j("MicroMsg.ShareCardDataMgr", "updateCategoryType()", null);
        ArrayList arrayList = (ArrayList) t0.ga().a("key_share_card_local_city_category_info_list");
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        ArrayList arrayList2 = (ArrayList) t0.ga().a("key_share_card_other_city_category_info_list");
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
        }
        if (z16) {
            t0.Sa().e1(null, 10);
            arrayList.clear();
            t0.Sa().e1(null, 0);
            arrayList2.clear();
            size = 0;
            size2 = 0;
        } else {
            size = (jVar2 == null || (linkedList2 = jVar2.f320874a) == null || linkedList2.size() < 0) ? 0 : jVar2.f320874a.size();
            size2 = (jVar2 == null || (linkedList = jVar2.f320875b) == null || linkedList.size() < 0) ? 0 : jVar2.f320875b.size();
        }
        System.currentTimeMillis();
        long jB = j1.u().f345459f.b(Thread.currentThread().getId());
        if (jVar != null && (linkedList7 = jVar.f320874a) != null && linkedList7.size() > 0) {
            for (int i16 = 0; i16 < jVar.f320874a.size(); i16++) {
                k kVar = (k) jVar.f320874a.get(i16);
                int i17 = i16 + size;
                t0.Sa().g1(kVar.f320884b, 10, i17);
                om1.f fVar = new om1.f();
                fVar.f320866a = kVar.f320884b;
                fVar.f320867b = i17;
                arrayList.add(fVar);
            }
            if (!z16 && jVar2 != null && (linkedList8 = jVar2.f320874a) != null) {
                jVar.f320874a.addAll(linkedList8);
            }
        } else if (jVar != null && !z16 && jVar2 != null && (linkedList3 = jVar2.f320874a) != null) {
            jVar.f320874a = linkedList3;
        }
        t0.ga().b("key_share_card_local_city_category_info_list", arrayList);
        if (jVar != null && (linkedList5 = jVar.f320875b) != null && linkedList5.size() > 0) {
            for (int i18 = 0; i18 < jVar.f320875b.size(); i18++) {
                k kVar2 = (k) jVar.f320875b.get(i18);
                int i19 = i18 + size2;
                t0.Sa().g1(kVar2.f320884b, 0, i19);
                om1.f fVar2 = new om1.f();
                fVar2.f320866a = kVar2.f320884b;
                fVar2.f320867b = i19;
                arrayList2.add(fVar2);
            }
            if (!z16 && jVar2 != null && (linkedList6 = jVar2.f320875b) != null) {
                jVar.f320875b.addAll(linkedList6);
            }
        } else if (jVar != null && !z16 && jVar2 != null && (linkedList4 = jVar2.f320875b) != null) {
            jVar.f320875b = linkedList4;
        }
        t0.ga().b("key_share_card_other_city_category_info_list", arrayList2);
        j1.u().f345459f.h(jB);
        System.currentTimeMillis();
    }

    public void q(String str, boolean z16) {
        if (TextUtils.isEmpty(str)) {
            m2.e("MicroMsg.ShareCardDataMgr", "updateGetShareLayoutData json is empty", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        j jVarB = i0.b(str);
        j jVar = (j) t0.ga().a("key_share_card_layout_data");
        if (jVarB == null) {
            m2.e("MicroMsg.ShareCardDataMgr", "updateGetShareLayoutData data == null", null);
            o(jVarB, jVar, z16);
            t0.ga().b("key_share_card_layout_data", jVarB);
            return;
        }
        if (z16) {
            j1.u().d().x(y2.USERINFO_CARD_SHARECARD_LAYOUT_JSON_STRING_SYNC, str);
        }
        n(jVarB, z16);
        o(jVarB, jVar, z16);
        t0.ga().b("key_share_card_layout_data", jVarB);
        LinkedList linkedList = jVarB.f320874a;
        int size = (linkedList == null || linkedList.size() <= 0) ? 0 : jVarB.f320874a.size();
        LinkedList linkedList2 = jVarB.f320875b;
        if (linkedList2 != null && linkedList2.size() > 0) {
            size += jVarB.f320875b.size();
        }
        if (size > 0) {
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
            ArrayList arrayList = new ArrayList();
            IDKey iDKey = new IDKey();
            iDKey.SetID(281);
            iDKey.SetKey(10);
            iDKey.SetValue(1L);
            IDKey iDKey2 = new IDKey();
            iDKey2.SetID(281);
            iDKey2.SetKey(11);
            iDKey2.SetValue(iCurrentTimeMillis);
            IDKey iDKey3 = new IDKey();
            iDKey3.SetID(281);
            iDKey3.SetKey(12);
            iDKey3.SetValue(size);
            IDKey iDKey4 = new IDKey();
            iDKey4.SetID(281);
            iDKey4.SetKey(14);
            iDKey4.SetValue(iCurrentTimeMillis / size);
            arrayList.add(iDKey);
            arrayList.add(iDKey2);
            arrayList.add(iDKey3);
            arrayList.add(iDKey4);
            g0.INSTANCE.j(arrayList, true, false);
        }
    }
}
