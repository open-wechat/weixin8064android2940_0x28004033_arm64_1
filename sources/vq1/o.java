package vq1;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.m0;
import wq4.he5;
import wq4.w14;
import wq4.x14;
import wq4.y14;
import xq1.b0;

/* loaded from: classes12.dex */
public final class o implements n3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f385467d;

    public o(s sVar) {
        this.f385467d = sVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) throws Throwable {
        String[] strArrB;
        int i16;
        String[] strArr;
        LinkedList linkedList;
        kotlin.jvm.internal.o.g(it, "it");
        int i17 = it.what;
        int i18 = 0;
        s sVar = this.f385467d;
        switch (i17) {
            case 1000:
                try {
                    Object obj = it.obj;
                    h65.b bVar = obj instanceof h65.b ? (h65.b) obj : null;
                    if (bVar != null) {
                        Object objA = bVar.a(0);
                        kotlin.jvm.internal.o.f(objA, "$1(...)");
                        Object objA2 = bVar.a(1);
                        kotlin.jvm.internal.o.f(objA2, "$2(...)");
                        s.b(sVar, (String) objA, (y14) objA2);
                    }
                } catch (Exception e16) {
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                    m2.e(sVar.f385475b, " ADD MSG throw Exception " + e16.getMessage(), null);
                }
                return true;
            case 1001:
                try {
                    Object obj2 = it.obj;
                    String str2 = obj2 instanceof String ? (String) obj2 : null;
                    if (str2 != null) {
                        Map map = sVar.f385478e;
                        Integer num = (Integer) ((LinkedHashMap) map).get(str2);
                        if (num != null) {
                            int iIntValue = num.intValue();
                            a aVar = a.f385429a;
                            Set set = sVar.f385479f;
                            if (iIntValue > 10) {
                                if (!set.contains(str2)) {
                                    set.add(str2);
                                }
                            } else if (set.contains(str2)) {
                                set.remove(str2);
                            }
                        }
                    }
                } catch (Exception e17) {
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    m2.e(sVar.f385475b, "CHECK_BLACK_LIST throw Exception " + e17.getMessage(), null);
                }
                return true;
            case 1002:
                try {
                    Object obj3 = it.obj;
                    h65.d dVar = obj3 instanceof h65.d ? (h65.d) obj3 : null;
                    if (dVar != null) {
                        Object objA3 = dVar.a(0);
                        kotlin.jvm.internal.o.f(objA3, "$1(...)");
                        Object objA4 = dVar.a(1);
                        kotlin.jvm.internal.o.f(objA4, "$2(...)");
                        boolean zBooleanValue = ((Boolean) objA4).booleanValue();
                        Object objA5 = dVar.a(2);
                        kotlin.jvm.internal.o.f(objA5, "$3(...)");
                        boolean zBooleanValue2 = ((Boolean) objA5).booleanValue();
                        Object objA6 = dVar.a(3);
                        kotlin.jvm.internal.o.f(objA6, "$4(...)");
                        s.d(sVar, (com.tencent.mm.plugin.datareport.cgi.q) objA3, zBooleanValue, zBooleanValue2, ((Boolean) objA6).booleanValue());
                    }
                } catch (Exception e18) {
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    m2.e(sVar.f385475b, "NET_SCENE_END throw Exception " + e18.getMessage(), null);
                }
                return true;
            case 1003:
                wq1.b bVar2 = sVar.f385481h;
                if (!sVar.f385484k) {
                    sVar.f385484k = true;
                    String str5 = sVar.f385475b;
                    m2.j(str5, "start doHistory msg", null);
                    b0 b0Var = sVar.f385482i;
                    b0Var.getClass();
                    xq1.c cVar = xq1.c.f426899a;
                    if (xq1.c.f426902d == null) {
                        cVar.c();
                    }
                    xq1.d dVar2 = xq1.c.f426902d;
                    if (dVar2 != null) {
                        boolean z16 = x8.f182599a;
                        try {
                            dVar2.f426905d.i("CgiReportLocalItemDataCache", "delete from CgiReportLocalItemDataCache where businessId = " + b0Var.f426884a + " AND reportTime <= " + (System.currentTimeMillis() - 777600000));
                        } catch (Exception e19) {
                            m2.e("MicroMsg.CgiLocalDataStorage", "delete HistoryDbItem err " + e19, null);
                        }
                    }
                    a aVar2 = a.f385429a;
                    Integer num2 = a.f385430b;
                    boolean z17 = (num2 != null ? num2.intValue() : 1) == 1;
                    try {
                        r4 r4VarG = xq1.g.f426907a.g("SDKCgiWaitToReqMap", null);
                        if (r4VarG != null && (strArrB = r4VarG.b()) != null) {
                            int length = strArrB.length;
                            while (i18 < length) {
                                String str6 = strArrB[i18];
                                byte[] bArrJ = r4VarG.j(str6);
                                if (bArrJ != null) {
                                    x14 x14Var = new x14();
                                    x14Var.parseFrom(bArrJ);
                                    LinkedList<w14> linkedList2 = x14Var.f413916d;
                                    if (linkedList2 != null) {
                                        for (w14 w14Var : linkedList2) {
                                            int i19 = w14Var.f413068d;
                                            int i26 = sVar.f385474a;
                                            if (i19 == i26) {
                                                strArr = strArrB;
                                                if (System.currentTimeMillis() - w14Var.f413071g > 0) {
                                                    if (System.currentTimeMillis() - w14Var.f413071g < 259200000 && (linkedList = w14Var.f413070f) != null) {
                                                        Iterator it5 = linkedList.iterator();
                                                        while (it5.hasNext()) {
                                                            he5 he5Var = (he5) it5.next();
                                                            xq1.g gVar = xq1.g.f426907a;
                                                            r4 r4Var = r4VarG;
                                                            int i27 = i18;
                                                            long j16 = gVar.j();
                                                            y14 y14Var = new y14();
                                                            y14Var.f414829e = he5Var;
                                                            Iterator it6 = it5;
                                                            y14Var.f414831g = System.currentTimeMillis();
                                                            y14Var.f414830f = "history";
                                                            y14Var.f414832h = j16;
                                                            he5 he5Var2 = y14Var.f414829e;
                                                            String strD = gVar.d(i26, y14Var);
                                                            if (strD == null) {
                                                                strD = "";
                                                            }
                                                            he5Var2.f400754h = gVar.f(strD, j16);
                                                            m2.j(str5, "checkAndDoHistoryMsg " + w14Var.f413069e + ' ' + y14Var.f414829e.f400754h + " add!", null);
                                                            if (z17) {
                                                                sVar.e(y14Var);
                                                                bVar2.b(null, wq1.c.f394291w, null);
                                                            } else {
                                                                b0Var.f("SDKCgiReportHistoryMap", y14Var);
                                                            }
                                                            r4VarG = r4Var;
                                                            r4VarG.remove(str6);
                                                            i18 = i27;
                                                            it5 = it6;
                                                        }
                                                    }
                                                }
                                                i16 = i18;
                                            } else {
                                                i16 = i18;
                                                strArr = strArrB;
                                            }
                                            strArrB = strArr;
                                            i18 = i16;
                                        }
                                    }
                                }
                                i18++;
                                strArrB = strArrB;
                            }
                        }
                    } catch (Exception unused) {
                    }
                    sVar.g("SDKCgiWaitReportMap", z17);
                    sVar.g("SDKCgiAbnormalReportMap", z17);
                    if (z17) {
                        bVar2.b(null, wq1.c.f394290v, null);
                    }
                }
                return true;
            case 1004:
                sVar.o("Time_out");
                sVar.f385481h.b(null, wq1.c.f394283o, null);
                return true;
            case 1005:
                Object obj4 = it.obj;
                Long l16 = obj4 instanceof Long ? (Long) obj4 : null;
                if (l16 != null) {
                    long jLongValue = l16.longValue();
                    sVar.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
                    m2.j(sVar.f385475b, "delayed appOut event [" + jCurrentTimeMillis + "] end", null);
                    if (jCurrentTimeMillis >= 15000) {
                        sVar.f385481h.b(null, wq1.c.f394289u, Long.valueOf(jCurrentTimeMillis));
                    }
                }
                return true;
            case 1006:
                sVar.h();
                return true;
            case 1007:
                sVar.h();
                return true;
            case 1008:
                try {
                    Object obj5 = it.obj;
                    List list = m0.g(obj5) ? (List) obj5 : null;
                    if (list != null) {
                        s.c(sVar, list);
                    }
                } catch (Exception e26) {
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    m2.e(sVar.f385475b, " CUSTOM ADD MSG throw Exception " + e26.getMessage(), null);
                }
                return true;
            default:
                Object obj6 = it.obj;
                String str8 = obj6 instanceof String ? (String) obj6 : null;
                if (str8 != null) {
                    m2.j(sVar.f385475b, "mHandler call back " + it.what + " key = " + str8, null);
                    b0 b0Var2 = sVar.f385482i;
                    com.tencent.mm.plugin.datareport.cgi.q qVarC = b0Var2.c(str8);
                    if (qVarC != null) {
                        sVar.m(qVarC, "Time_out");
                        sVar.f385481h.b(null, wq1.c.f394280i, null);
                    }
                    b0Var2.d().remove(str8);
                }
                return true;
        }
    }
}
