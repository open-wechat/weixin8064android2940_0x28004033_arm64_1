package ix4;

import com.tencent.mm.autogen.mmdata.rpt.ErrorMsgInfoStruct;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ph5.b1;
import ph5.e1;
import ph5.n0;

/* loaded from: classes14.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f275015d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HashMap f275016e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashMap f275017f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ HashMap f275018g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ArrayList f275019h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i f275020i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c f275021m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ c f275022n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ e f275023o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f275024p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ u f275025q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(HashMap map, HashMap map2, HashMap map3, HashMap map4, ArrayList arrayList, i iVar, c cVar, c cVar2, e eVar, String str, u uVar) {
        super(0);
        this.f275015d = map;
        this.f275016e = map2;
        this.f275017f = map3;
        this.f275018g = map4;
        this.f275019h = arrayList;
        this.f275020i = iVar;
        this.f275021m = cVar;
        this.f275022n = cVar2;
        this.f275023o = eVar;
        this.f275024p = str;
        this.f275025q = uVar;
    }

    @Override // di5.a
    public Object invoke() {
        List list;
        List list2;
        List list3;
        List list4;
        List list5;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        HashMap map = this.f275015d;
        Set<Map.Entry> setEntrySet = map.entrySet();
        kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
        int i16 = 10;
        ArrayList arrayList = new ArrayList(ph5.d0.q(setEntrySet, 10));
        for (Map.Entry entry : setEntrySet) {
            Integer num = (Integer) entry.getKey();
            Object value = entry.getValue();
            kotlin.jvm.internal.o.f(value, "<get-value>(...)");
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : (Iterable) value) {
                if (((d) obj).f274994d) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(Long.valueOf(((d) it.next()).f274992b));
            }
            kotlin.jvm.internal.o.d(num);
            int iIntValue = num.intValue();
            long jK = (long) n0.K(arrayList3);
            Object value2 = entry.getValue();
            kotlin.jvm.internal.o.f(value2, "<get-value>(...)");
            d dVar = (d) n0.Y((List) value2, 0);
            arrayList.add(new d(iIntValue, jK, (dVar == null || (str6 = dVar.f274993c) == null) ? "" : str6, true, arrayList3.size()));
        }
        List listD0 = n0.D0(arrayList, new l());
        Set<Map.Entry> setEntrySet2 = map.entrySet();
        kotlin.jvm.internal.o.f(setEntrySet2, "<get-entries>(...)");
        ArrayList arrayList4 = new ArrayList(ph5.d0.q(setEntrySet2, 10));
        for (Map.Entry entry2 : setEntrySet2) {
            Integer num2 = (Integer) entry2.getKey();
            Object value3 = entry2.getValue();
            kotlin.jvm.internal.o.f(value3, "<get-value>(...)");
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : (Iterable) value3) {
                if (!((d) obj2).f274994d) {
                    arrayList5.add(obj2);
                }
            }
            ArrayList arrayList6 = new ArrayList(ph5.d0.q(arrayList5, 10));
            Iterator it5 = arrayList5.iterator();
            while (it5.hasNext()) {
                arrayList6.add(Long.valueOf(((d) it5.next()).f274992b));
            }
            kotlin.jvm.internal.o.d(num2);
            int iIntValue2 = num2.intValue();
            long jK2 = (long) n0.K(arrayList6);
            Object value4 = entry2.getValue();
            kotlin.jvm.internal.o.f(value4, "<get-value>(...)");
            d dVar2 = (d) n0.Y((List) value4, 0);
            arrayList4.add(new d(iIntValue2, jK2, (dVar2 == null || (str5 = dVar2.f274993c) == null) ? "" : str5, false, arrayList6.size()));
        }
        List listD02 = n0.D0(arrayList4, new m());
        HashMap map2 = this.f275016e;
        Set<Map.Entry> setEntrySet3 = map2.entrySet();
        kotlin.jvm.internal.o.f(setEntrySet3, "<get-entries>(...)");
        ArrayList arrayList7 = new ArrayList(ph5.d0.q(setEntrySet3, 10));
        for (Map.Entry entry3 : setEntrySet3) {
            Integer num3 = (Integer) entry3.getKey();
            Object value5 = entry3.getValue();
            kotlin.jvm.internal.o.f(value5, "<get-value>(...)");
            ArrayList arrayList8 = new ArrayList();
            for (Object obj3 : (Iterable) value5) {
                if (((d) obj3).f274994d) {
                    arrayList8.add(obj3);
                }
            }
            ArrayList arrayList9 = new ArrayList(ph5.d0.q(arrayList8, 10));
            Iterator it6 = arrayList8.iterator();
            while (it6.hasNext()) {
                arrayList9.add(Long.valueOf(((d) it6.next()).f274992b));
            }
            kotlin.jvm.internal.o.d(num3);
            int iIntValue3 = num3.intValue();
            long jK3 = (long) n0.K(arrayList9);
            Object value6 = entry3.getValue();
            kotlin.jvm.internal.o.f(value6, "<get-value>(...)");
            d dVar3 = (d) n0.Y((List) value6, 0);
            arrayList7.add(new d(iIntValue3, jK3, (dVar3 == null || (str4 = dVar3.f274993c) == null) ? "" : str4, true, arrayList9.size()));
        }
        List listD03 = n0.D0(arrayList7, new n());
        Set<Map.Entry> setEntrySet4 = map2.entrySet();
        kotlin.jvm.internal.o.f(setEntrySet4, "<get-entries>(...)");
        ArrayList arrayList10 = new ArrayList(ph5.d0.q(setEntrySet4, 10));
        for (Map.Entry entry4 : setEntrySet4) {
            Integer num4 = (Integer) entry4.getKey();
            Object value7 = entry4.getValue();
            kotlin.jvm.internal.o.f(value7, "<get-value>(...)");
            ArrayList arrayList11 = new ArrayList();
            for (Object obj4 : (Iterable) value7) {
                if (!((d) obj4).f274994d) {
                    arrayList11.add(obj4);
                }
            }
            ArrayList arrayList12 = new ArrayList(ph5.d0.q(arrayList11, 10));
            Iterator it7 = arrayList11.iterator();
            while (it7.hasNext()) {
                arrayList12.add(Long.valueOf(((d) it7.next()).f274992b));
            }
            kotlin.jvm.internal.o.d(num4);
            int iIntValue4 = num4.intValue();
            long jK4 = (long) n0.K(arrayList12);
            Object value8 = entry4.getValue();
            kotlin.jvm.internal.o.f(value8, "<get-value>(...)");
            d dVar4 = (d) n0.Y((List) value8, 0);
            arrayList10.add(new d(iIntValue4, jK4, (dVar4 == null || (str3 = dVar4.f274993c) == null) ? "" : str3, false, arrayList12.size()));
        }
        List listD04 = n0.D0(arrayList10, new o());
        Set<Map.Entry> setEntrySet5 = this.f275017f.entrySet();
        kotlin.jvm.internal.o.f(setEntrySet5, "<get-entries>(...)");
        ArrayList arrayList13 = new ArrayList(ph5.d0.q(setEntrySet5, 10));
        for (Map.Entry entry5 : setEntrySet5) {
            Integer num5 = (Integer) entry5.getKey();
            Object value9 = entry5.getValue();
            kotlin.jvm.internal.o.f(value9, "<get-value>(...)");
            Iterable iterable = (Iterable) value9;
            ArrayList arrayList14 = new ArrayList(ph5.d0.q(iterable, i16));
            Iterator it8 = iterable.iterator();
            while (it8.hasNext()) {
                arrayList14.add(Long.valueOf(((d) it8.next()).f274992b));
                listD03 = listD03;
            }
            List list6 = listD03;
            kotlin.jvm.internal.o.d(num5);
            int iIntValue5 = num5.intValue();
            long jK5 = (long) n0.K(arrayList14);
            Object value10 = entry5.getValue();
            kotlin.jvm.internal.o.f(value10, "<get-value>(...)");
            d dVar5 = (d) n0.Y((List) value10, 0);
            arrayList13.add(new d(iIntValue5, jK5, (dVar5 == null || (str2 = dVar5.f274993c) == null) ? "" : str2, true, arrayList14.size()));
            listD03 = list6;
            i16 = 10;
        }
        List list7 = listD03;
        List listD05 = n0.D0(arrayList13, new p());
        Set<Map.Entry> setEntrySet6 = this.f275018g.entrySet();
        kotlin.jvm.internal.o.f(setEntrySet6, "<get-entries>(...)");
        ArrayList arrayList15 = new ArrayList(ph5.d0.q(setEntrySet6, 10));
        for (Map.Entry entry6 : setEntrySet6) {
            Integer num6 = (Integer) entry6.getKey();
            Object value11 = entry6.getValue();
            kotlin.jvm.internal.o.f(value11, "<get-value>(...)");
            Iterable iterable2 = (Iterable) value11;
            ArrayList arrayList16 = new ArrayList(ph5.d0.q(iterable2, 10));
            Iterator it9 = iterable2.iterator();
            while (it9.hasNext()) {
                arrayList16.add(Long.valueOf(((d) it9.next()).f274992b));
            }
            kotlin.jvm.internal.o.d(num6);
            int iIntValue6 = num6.intValue();
            long jK6 = (long) n0.K(arrayList16);
            Object value12 = entry6.getValue();
            kotlin.jvm.internal.o.f(value12, "<get-value>(...)");
            d dVar6 = (d) n0.Y((List) value12, 0);
            arrayList15.add(new d(iIntValue6, jK6, (dVar6 == null || (str = dVar6.f274993c) == null) ? "" : str, true, arrayList16.size()));
        }
        List listD06 = n0.D0(arrayList15, new q());
        ArrayList arrayList17 = this.f275019h;
        int size = arrayList17.size();
        long jH0 = n0.H0(arrayList17);
        m2.k();
        int i17 = vi.d.e(a3.f181960a).f381907d;
        ((Number) ((oh5.n) u.f275028s).getValue()).intValue();
        c cVar = this.f275021m;
        boolean z16 = cVar.f274988d > 100 && cVar.f274985a > 0.0f;
        u uVar = this.f275025q;
        String str7 = this.f275024p;
        if (z16) {
            ErrorMsgInfoStruct errorMsgInfoStruct = new ErrorMsgInfoStruct();
            errorMsgInfoStruct.f53339e = 2001L;
            errorMsgInfoStruct.f53338d = (long) cVar.f274985a;
            float f16 = cVar.f274986b;
            list = listD06;
            list2 = listD04;
            errorMsgInfoStruct.f53341g = (long) f16;
            errorMsgInfoStruct.f53343i = (long) cVar.f274987c;
            errorMsgInfoStruct.r(String.valueOf(f16));
            errorMsgInfoStruct.s(String.valueOf(cVar.f274985a));
            errorMsgInfoStruct.t(String.valueOf(cVar.f274985a / cVar.f274986b));
            errorMsgInfoStruct.p(String.valueOf(i17));
            errorMsgInfoStruct.q(str7);
            errorMsgInfoStruct.k();
            if (m2.k()) {
                u.a(uVar, errorMsgInfoStruct);
            }
        } else {
            list = listD06;
            list2 = listD04;
        }
        c cVar2 = this.f275022n;
        List list8 = listD05;
        if (cVar2.f274988d > 100 && cVar2.f274985a > 0.0f) {
            ErrorMsgInfoStruct errorMsgInfoStruct2 = new ErrorMsgInfoStruct();
            list3 = list2;
            errorMsgInfoStruct2.f53339e = 2002L;
            errorMsgInfoStruct2.f53338d = (long) cVar2.f274985a;
            errorMsgInfoStruct2.f53341g = (long) cVar2.f274986b;
            errorMsgInfoStruct2.f53343i = (long) cVar2.f274987c;
            errorMsgInfoStruct2.r(String.valueOf(cVar.f274986b));
            errorMsgInfoStruct2.s(String.valueOf(cVar.f274985a));
            errorMsgInfoStruct2.t(String.valueOf(cVar.f274985a / cVar.f274986b));
            errorMsgInfoStruct2.p(String.valueOf(i17));
            errorMsgInfoStruct2.q(str7);
            errorMsgInfoStruct2.k();
            if (m2.k()) {
                u.a(uVar, errorMsgInfoStruct2);
            }
        } else {
            list3 = list2;
        }
        i iVar = this.f275020i;
        boolean zIsNaN = Double.isNaN(((Number) ((oh5.n) iVar.f275007d).getValue()).doubleValue());
        oh5.g gVar = iVar.f275009f;
        oh5.g gVar2 = iVar.f275008e;
        if ((zIsNaN || Double.isNaN(((Number) ((oh5.n) gVar2).getValue()).doubleValue()) || Double.isNaN(((Number) ((oh5.n) gVar).getValue()).doubleValue())) ? false : true) {
            ErrorMsgInfoStruct errorMsgInfoStruct3 = new ErrorMsgInfoStruct();
            list4 = listD02;
            errorMsgInfoStruct3.f53339e = 2003L;
            errorMsgInfoStruct3.f53338d = (long) ((Number) ((oh5.n) iVar.f275007d).getValue()).doubleValue();
            errorMsgInfoStruct3.f53341g = (long) ((Number) ((oh5.n) gVar2).getValue()).doubleValue();
            errorMsgInfoStruct3.f53343i = (long) ((Number) ((oh5.n) gVar).getValue()).doubleValue();
            errorMsgInfoStruct3.p(String.valueOf(i17));
            errorMsgInfoStruct3.q(str7);
            errorMsgInfoStruct3.k();
            if (m2.k()) {
                u.a(uVar, errorMsgInfoStruct3);
            }
        } else {
            list4 = listD02;
        }
        long j16 = 0;
        if (!listD0.isEmpty()) {
            ArrayList arrayList18 = new ArrayList();
            for (Object obj5 : listD0) {
                List list9 = list8;
                if (((d) obj5).f274992b != 0) {
                    arrayList18.add(obj5);
                }
                list8 = list9;
            }
            list5 = list8;
            Iterator it10 = arrayList18.iterator();
            while (it10.hasNext()) {
                d dVar7 = (d) it10.next();
                ErrorMsgInfoStruct errorMsgInfoStruct4 = new ErrorMsgInfoStruct();
                errorMsgInfoStruct4.f53339e = 2004L;
                errorMsgInfoStruct4.f53338d = dVar7.f274992b;
                errorMsgInfoStruct4.f53341g = dVar7.f274991a;
                errorMsgInfoStruct4.f53343i = dVar7.f274995e;
                errorMsgInfoStruct4.p(String.valueOf(i17));
                errorMsgInfoStruct4.q(str7);
                errorMsgInfoStruct4.r(dVar7.f274993c);
                errorMsgInfoStruct4.s(uVar.f275043o);
                errorMsgInfoStruct4.k();
                if (m2.k()) {
                    u.a(uVar, errorMsgInfoStruct4);
                }
            }
        } else {
            list5 = list8;
        }
        if (!list7.isEmpty()) {
            ArrayList arrayList19 = new ArrayList();
            for (Object obj6 : list7) {
                if (((d) obj6).f274992b != 0) {
                    arrayList19.add(obj6);
                }
            }
            Iterator it11 = arrayList19.iterator();
            while (it11.hasNext()) {
                d dVar8 = (d) it11.next();
                ErrorMsgInfoStruct errorMsgInfoStruct5 = new ErrorMsgInfoStruct();
                errorMsgInfoStruct5.f53339e = 2005L;
                errorMsgInfoStruct5.f53338d = dVar8.f274992b;
                errorMsgInfoStruct5.f53341g = dVar8.f274991a;
                errorMsgInfoStruct5.f53343i = dVar8.f274995e;
                errorMsgInfoStruct5.p(String.valueOf(i17));
                errorMsgInfoStruct5.q(str7);
                errorMsgInfoStruct5.r(dVar8.f274993c);
                errorMsgInfoStruct5.s(uVar.f275043o);
                errorMsgInfoStruct5.k();
                if (m2.k()) {
                    u.a(uVar, errorMsgInfoStruct5);
                }
            }
        }
        if (size > 0) {
            ErrorMsgInfoStruct errorMsgInfoStruct6 = new ErrorMsgInfoStruct();
            errorMsgInfoStruct6.f53339e = 2006L;
            errorMsgInfoStruct6.f53338d = jH0;
            errorMsgInfoStruct6.f53341g = size;
            errorMsgInfoStruct6.p(String.valueOf(i17));
            errorMsgInfoStruct6.q(str7);
            errorMsgInfoStruct6.k();
            if (m2.k()) {
                u.a(uVar, errorMsgInfoStruct6);
            }
        }
        if (!list4.isEmpty()) {
            ArrayList arrayList20 = new ArrayList();
            for (Object obj7 : list4) {
                if (((d) obj7).f274992b != 0) {
                    arrayList20.add(obj7);
                }
            }
            Iterator it12 = arrayList20.iterator();
            while (it12.hasNext()) {
                d dVar9 = (d) it12.next();
                ErrorMsgInfoStruct errorMsgInfoStruct7 = new ErrorMsgInfoStruct();
                errorMsgInfoStruct7.f53339e = 2707L;
                errorMsgInfoStruct7.f53338d = dVar9.f274992b;
                errorMsgInfoStruct7.f53341g = dVar9.f274991a;
                errorMsgInfoStruct7.p(String.valueOf(i17));
                errorMsgInfoStruct7.f53343i = dVar9.f274995e;
                errorMsgInfoStruct7.q(str7);
                errorMsgInfoStruct7.r(dVar9.f274993c);
                errorMsgInfoStruct7.s(uVar.f275043o);
                errorMsgInfoStruct7.k();
                if (m2.k()) {
                    u.a(uVar, errorMsgInfoStruct7);
                }
            }
        }
        if (!list3.isEmpty()) {
            ArrayList arrayList21 = new ArrayList();
            for (Object obj8 : list3) {
                if (((d) obj8).f274992b != 0) {
                    arrayList21.add(obj8);
                }
            }
            Iterator it13 = arrayList21.iterator();
            while (it13.hasNext()) {
                d dVar10 = (d) it13.next();
                ErrorMsgInfoStruct errorMsgInfoStruct8 = new ErrorMsgInfoStruct();
                errorMsgInfoStruct8.f53339e = 2708L;
                errorMsgInfoStruct8.f53338d = dVar10.f274992b;
                errorMsgInfoStruct8.f53341g = dVar10.f274991a;
                errorMsgInfoStruct8.p(String.valueOf(i17));
                errorMsgInfoStruct8.f53343i = dVar10.f274995e;
                errorMsgInfoStruct8.q(str7);
                errorMsgInfoStruct8.r(dVar10.f274993c);
                errorMsgInfoStruct8.s(uVar.f275043o);
                errorMsgInfoStruct8.k();
                if (m2.k()) {
                    u.a(uVar, errorMsgInfoStruct8);
                }
            }
        }
        e eVar = this.f275023o;
        if (!eVar.f274996a.isEmpty()) {
            for (Map.Entry entry7 : eVar.f274996a.entrySet()) {
                int iIntValue7 = ((Number) entry7.getKey()).intValue();
                Iterable iterable3 = (Iterable) entry7.getValue();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj9 : iterable3) {
                    Integer numValueOf = Integer.valueOf(((Number) ((oh5.l) obj9).f319907d).intValue());
                    Object arrayList22 = linkedHashMap.get(numValueOf);
                    if (arrayList22 == null) {
                        arrayList22 = new ArrayList();
                        linkedHashMap.put(numValueOf, arrayList22);
                    }
                    ((List) arrayList22).add(obj9);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(b1.c(linkedHashMap.size()));
                for (Map.Entry entry8 : linkedHashMap.entrySet()) {
                    Object key = entry8.getKey();
                    Iterator it14 = ((List) entry8.getValue()).iterator();
                    long jLongValue = j16;
                    while (it14.hasNext()) {
                        jLongValue += ((Number) ((oh5.l) it14.next()).f319908e).longValue();
                    }
                    linkedHashMap2.put(key, Long.valueOf(jLongValue / r8.size()));
                }
                List listD07 = n0.D0(e1.t(linkedHashMap2), new r());
                oh5.l lVar = (oh5.l) n0.Y(listD07, 0);
                Number numberValueOf = lVar != null ? Integer.valueOf(((Number) lVar.f319907d).intValue()) : Long.valueOf(j16);
                oh5.l lVar2 = (oh5.l) n0.Y(listD07, 1);
                Number numberValueOf2 = lVar2 != null ? Integer.valueOf(((Number) lVar2.f319907d).intValue()) : Long.valueOf(j16);
                oh5.l lVar3 = (oh5.l) n0.Y(listD07, 2);
                Number numberValueOf3 = lVar3 != null ? Integer.valueOf(((Number) lVar3.f319907d).intValue()) : Long.valueOf(j16);
                oh5.l lVar4 = (oh5.l) n0.Y(listD07, 0);
                long jLongValue2 = lVar4 != null ? ((Number) lVar4.f319908e).longValue() : j16;
                oh5.l lVar5 = (oh5.l) n0.Y(listD07, 1);
                long jLongValue3 = lVar5 != null ? ((Number) lVar5.f319908e).longValue() : j16;
                oh5.l lVar6 = (oh5.l) n0.Y(listD07, 2);
                long jLongValue4 = lVar6 != null ? ((Number) lVar6.f319908e).longValue() : j16;
                ErrorMsgInfoStruct errorMsgInfoStruct9 = new ErrorMsgInfoStruct();
                errorMsgInfoStruct9.f53341g = iIntValue7;
                errorMsgInfoStruct9.f53339e = 1899L;
                errorMsgInfoStruct9.f53343i = numberValueOf.longValue();
                errorMsgInfoStruct9.f53344j = numberValueOf2.longValue();
                errorMsgInfoStruct9.f53345k = numberValueOf3.longValue();
                errorMsgInfoStruct9.r(String.valueOf(jLongValue2));
                errorMsgInfoStruct9.s(String.valueOf(jLongValue3));
                errorMsgInfoStruct9.t(String.valueOf(jLongValue4));
                errorMsgInfoStruct9.q(str7);
                errorMsgInfoStruct9.k();
                if (m2.k()) {
                    u.a(uVar, errorMsgInfoStruct9);
                }
                j16 = 0;
            }
        }
        if (!list5.isEmpty()) {
            ArrayList arrayList23 = new ArrayList();
            for (Object obj10 : list5) {
                if (((d) obj10).f274992b != 0) {
                    arrayList23.add(obj10);
                }
            }
            Iterator it15 = arrayList23.iterator();
            while (it15.hasNext()) {
                d dVar11 = (d) it15.next();
                ErrorMsgInfoStruct errorMsgInfoStruct10 = new ErrorMsgInfoStruct();
                errorMsgInfoStruct10.f53339e = 2012L;
                errorMsgInfoStruct10.f53338d = dVar11.f274992b;
                errorMsgInfoStruct10.f53341g = dVar11.f274991a;
                errorMsgInfoStruct10.p(String.valueOf(i17));
                errorMsgInfoStruct10.f53343i = dVar11.f274995e;
                errorMsgInfoStruct10.q(str7);
                errorMsgInfoStruct10.r(dVar11.f274993c);
                errorMsgInfoStruct10.s(uVar.f275043o);
                errorMsgInfoStruct10.k();
                if (m2.k()) {
                    u.a(uVar, errorMsgInfoStruct10);
                }
            }
        }
        if (!list.isEmpty()) {
            ArrayList arrayList24 = new ArrayList();
            for (Object obj11 : list) {
                if (((d) obj11).f274992b != 0) {
                    arrayList24.add(obj11);
                }
            }
            Iterator it16 = arrayList24.iterator();
            while (it16.hasNext()) {
                d dVar12 = (d) it16.next();
                ErrorMsgInfoStruct errorMsgInfoStruct11 = new ErrorMsgInfoStruct();
                errorMsgInfoStruct11.f53339e = 2011L;
                errorMsgInfoStruct11.f53338d = dVar12.f274992b;
                errorMsgInfoStruct11.f53341g = dVar12.f274991a;
                errorMsgInfoStruct11.p(String.valueOf(i17));
                errorMsgInfoStruct11.f53343i = dVar12.f274995e;
                errorMsgInfoStruct11.q(str7);
                errorMsgInfoStruct11.r(dVar12.f274993c);
                errorMsgInfoStruct11.s(uVar.f275043o);
                errorMsgInfoStruct11.k();
                if (m2.k()) {
                    u.a(uVar, errorMsgInfoStruct11);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
