package gl4;

import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;
import dl4.q;
import dl4.x;
import dl4.y;
import dl4.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f254279d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f254280e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f254281f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k f254282g;

    public j(k kVar, List list, List list2, List list3) {
        this.f254282g = kVar;
        this.f254279d = list;
        this.f254280e = list2;
        this.f254281f = list3;
    }

    @Override // java.lang.Runnable
    public void run() {
        List list;
        List list2;
        int i16;
        int i17;
        List list3;
        this.f254282g.getClass();
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        LinkedList linkedList = new LinkedList();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        List<o> list4 = this.f254280e;
        if (list4 != null && !list4.isEmpty()) {
            for (o oVar : list4) {
                int i18 = oVar.f254293b;
                if (i18 == 1) {
                    hashSet.add(oVar.f254292a);
                } else if (i18 == 2) {
                    hashSet2.add(oVar.f254292a);
                }
            }
        }
        int i19 = 3;
        List<Integer> list5 = this.f254281f;
        if (list5 == null || list5.isEmpty()) {
            list = list5;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Integer num : list5) {
                jl4.a aVar = new jl4.a();
                aVar.field_expId = num.toString();
                q.f214902c.c().get(aVar, "expId");
                if (TextUtils.isEmpty(aVar.field_LabsAppId)) {
                    list3 = list5;
                } else {
                    aVar.field_Switch = i19;
                    list3 = list5;
                    aVar.field_endtime = x8.i1() - 1;
                    arrayList.add(aVar);
                    m2.j("MicroMsg.XExptForWelabBridge", "welab app[%s] stop now", aVar);
                    String str = aVar.field_LabsAppId;
                    String str2 = aVar.field_expId;
                    x xVar = new x();
                    xVar.f214913a = str;
                    xVar.f214915c = 9;
                    xVar.f214916d = System.currentTimeMillis();
                    xVar.f214914b = str2;
                    xVar.f214917e = false;
                    y.a(xVar);
                }
                list5 = list3;
                i19 = 3;
            }
            list = list5;
            if (!arrayList.isEmpty()) {
                q.f214902c.c().G0(arrayList);
            }
        }
        List list6 = this.f254279d;
        if (list6 == null || list6.isEmpty()) {
            list2 = list6;
        } else {
            HashMap map = new HashMap();
            Iterator it = list6.iterator();
            while (it.hasNext()) {
                n nVar = (n) it.next();
                jl4.a aVar2 = new jl4.a();
                aVar2.field_expId = String.valueOf(nVar.f254287a);
                List list7 = list6;
                aVar2.field_sequence = nVar.f254288b;
                long jCurrentTimeMillis = nVar.f254289c;
                if (jCurrentTimeMillis <= 0) {
                    jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                }
                aVar2.field_starttime = jCurrentTimeMillis;
                long j16 = nVar.f254290d;
                if (j16 <= 0) {
                    j16 = Database.DictDefaultMatchValue;
                }
                aVar2.field_endtime = j16;
                String str3 = "xlab_" + nVar.f254287a;
                HashMap map2 = nVar.f254291e;
                aVar2.field_AllVer = x8.D1((String) map2.get(z.b(str3, "AllVer")), 0);
                aVar2.field_BizType = x8.D1((String) map2.get(z.b(str3, "BizType")), 0);
                aVar2.field_Desc_cn = (String) map2.get(z.b(str3, "Desc_cn"));
                aVar2.field_Desc_en = (String) map2.get(z.b(str3, "Desc_en"));
                aVar2.field_Desc_hk = (String) map2.get(z.b(str3, "Desc_hk"));
                aVar2.field_Desc_tw = (String) map2.get(z.b(str3, "Desc_tw"));
                aVar2.field_DetailURL = (String) map2.get(z.b(str3, "DetailURL"));
                aVar2.field_Introduce_cn = (String) map2.get(z.b(str3, "Introduce_cn"));
                aVar2.field_Introduce_en = (String) map2.get(z.b(str3, "Introduce_en"));
                aVar2.field_Introduce_hk = (String) map2.get(z.b(str3, "Introduce_hk"));
                aVar2.field_Introduce_tw = (String) map2.get(z.b(str3, "Introduce_tw"));
                aVar2.field_Pos = x8.D1((String) map2.get(z.b(str3, "Pos")), 0);
                aVar2.field_Type = x8.D1((String) map2.get(z.b(str3, "Type")), 0);
                aVar2.field_Switch = x8.D1((String) map2.get(z.b(str3, "Switch")), 0);
                aVar2.field_WeAppPath = (String) map2.get(z.b(str3, "WeAppPath"));
                aVar2.field_WeAppUser = (String) map2.get(z.b(str3, "WeAppUser"));
                aVar2.field_LabsAppId = (String) map2.get(z.b(str3, "LabsAppId"));
                aVar2.field_TitleKey_android = (String) map2.get(z.b(str3, "TitleKey_android"));
                aVar2.field_Title_cn = (String) map2.get(z.b(str3, "Title_cn"));
                aVar2.field_Title_en = (String) map2.get(z.b(str3, "Title_en"));
                aVar2.field_Title_hk = (String) map2.get(z.b(str3, "Title_hk"));
                aVar2.field_Title_tw = (String) map2.get(z.b(str3, "Title_tw"));
                aVar2.field_ThumbUrl_cn = (String) map2.get(z.b(str3, "ThumbUrl_cn"));
                aVar2.field_ThumbUrl_en = (String) map2.get(z.b(str3, "ThumbUrl_en"));
                aVar2.field_ThumbUrl_hk = (String) map2.get(z.b(str3, "ThumbUrl_hk"));
                aVar2.field_ThumbUrl_tw = (String) map2.get(z.b(str3, "ThumbUrl_tw"));
                Iterator it5 = it;
                aVar2.field_ImgUrl_android_cn = z.a(map2, z.b(str3, "ImgUrl_android_cn")).replace(',', ';');
                aVar2.field_ImgUrl_android_tw = z.a(map2, z.b(str3, "ImgUrl_android_tw")).replace(',', ';');
                aVar2.field_ImgUrl_android_en = z.a(map2, z.b(str3, "ImgUrl_android_en")).replace(',', ';');
                aVar2.field_ImgUrl_android_hk = z.a(map2, z.b(str3, "ImgUrl_android_hk")).replace(',', ';');
                if (TextUtils.isEmpty(aVar2.field_ImgUrl_android_cn)) {
                    aVar2.field_ImgUrl_android_cn = (String) map2.get(z.b(str3, "ImgUrl_cn"));
                }
                if (TextUtils.isEmpty(aVar2.field_ImgUrl_android_en)) {
                    aVar2.field_ImgUrl_android_en = (String) map2.get(z.b(str3, "ImgUrl_en"));
                }
                if (TextUtils.isEmpty(aVar2.field_ImgUrl_android_hk)) {
                    aVar2.field_ImgUrl_android_hk = (String) map2.get(z.b(str3, "ImgUrl_hk"));
                }
                if (TextUtils.isEmpty(aVar2.field_ImgUrl_android_tw)) {
                    aVar2.field_ImgUrl_android_tw = (String) map2.get(z.b(str3, "ImgUrl_tw"));
                }
                aVar2.field_RedPoint = x8.D1((String) map2.get(z.b(str3, "RedPoint")), 0);
                aVar2.field_WeAppDebugMode = x8.D1((String) map2.get(z.b(str3, "WeAppDebugMode")), 0);
                aVar2.field_TitleKey_android = (String) map2.get(z.b(str3, "TitleKey_android"));
                aVar2.field_Icon = (String) map2.get(z.b(str3, "Icon"));
                aVar2.field_bItemFromXExpt = 1;
                aVar2.field_status = x8.D1((String) map2.get(z.b(str3, "status")), 0);
                aVar2.field_idkey = x8.D1((String) map2.get(z.b(str3, "idkey")), 0);
                aVar2.field_idkeyValue = x8.D1((String) map2.get(z.b(str3, "idkeyValue")), 0);
                if (aVar2.isValid()) {
                    if (!map.containsKey(aVar2.field_LabsAppId) || x8.O(((jl4.a) map.get(aVar2.field_LabsAppId)).field_expId, 0) < x8.O(aVar2.field_expId, 0)) {
                        map.put(aVar2.field_LabsAppId, aVar2);
                    }
                    int i26 = aVar2.field_idkey;
                    if (i26 > 0 && (i17 = aVar2.field_idkeyValue) >= 0) {
                        g0.INSTANCE.idkeyStat(i26, i17, 1L, false);
                    }
                }
                list6 = list7;
                it = it5;
            }
            list2 = list6;
            ArrayList arrayList2 = new ArrayList();
            for (jl4.a aVar3 : map.values()) {
                q qVar = q.f214902c;
                jl4.a aVarB = qVar.b(aVar3.field_LabsAppId);
                if ((aVarB.field_bItemFromXExpt == 1) && x8.O(aVarB.field_expId, 0) > x8.O(aVar3.field_expId, 0)) {
                    m2.s("MicroMsg.XExptForWelabBridge", "it had local welab item, don't update.local[%s] new[%s]", aVarB, aVar3);
                } else if (aVar3.field_status == 1) {
                    qVar.c().delete(aVar3, "expId");
                } else {
                    arrayList2.add(aVar3);
                    linkedList.add(aVar3);
                    ll4.h hVar = ll4.h.f298711c;
                    hVar.c(aVar3);
                    String str4 = aVar3.field_LabsAppId;
                    String str5 = aVar3.field_expId;
                    boolean zA = hVar.a(aVar3);
                    x xVar2 = new x();
                    xVar2.f214913a = str4;
                    xVar2.f214915c = 8;
                    xVar2.f214916d = System.currentTimeMillis();
                    xVar2.f214914b = str5;
                    xVar2.f214917e = zA;
                    y.a(xVar2);
                }
            }
            if (!arrayList2.isEmpty()) {
                q.f214902c.c().G0(arrayList2);
            }
            g0.INSTANCE.y(g51.l.CTRL_INDEX, 20);
        }
        if (!hashSet.isEmpty() || !hashSet2.isEmpty()) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it6 = ((ArrayList) q.f214902c.c().x0()).iterator();
            while (it6.hasNext()) {
                jl4.a aVar4 = (jl4.a) it6.next();
                if (aVar4 != null && aVar4.isValid()) {
                    if (aVar4.field_bItemFromXExpt == 1) {
                        if (hashSet.contains(aVar4.field_LabsAppId) && aVar4.field_Switch == 1) {
                            i16 = 2;
                            aVar4.field_Switch = 2;
                            arrayList3.add(aVar4);
                        } else {
                            i16 = 2;
                        }
                        if (hashSet2.contains(aVar4.field_LabsAppId) && aVar4.field_Switch == i16) {
                            aVar4.field_Switch = 1;
                            arrayList3.add(aVar4);
                        }
                    }
                }
            }
            if (!arrayList3.isEmpty()) {
                q.f214902c.c().G0(arrayList3);
            }
        }
        q.f214902c.f(linkedList);
        Object[] objArr = new Object[5];
        objArr[0] = Integer.valueOf(list2 != null ? list2.size() : 0);
        objArr[1] = Integer.valueOf(list != null ? list.size() : 0);
        objArr[2] = Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
        objArr[3] = hashSet;
        objArr[4] = hashSet2;
        m2.j("MicroMsg.XExptForWelabBridge", "itemList [%d] delList[%d] cost[%d] openAppId[%s] closeAppId[%s]", objArr);
    }
}
