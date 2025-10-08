package im0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ph5.c0;
import ph5.n0;

/* loaded from: classes3.dex */
public final class r implements d {
    @Override // im0.d
    public void a(long j16, List frames, int i16, int i17, Map parents, Map outPts) {
        String str;
        long j17;
        int i18;
        String str2;
        long j18;
        kotlin.jvm.internal.o.g(frames, "frames");
        kotlin.jvm.internal.o.g(parents, "parents");
        kotlin.jvm.internal.o.g(outPts, "outPts");
        String str3 = "DecodeStrategy";
        m2.j("DecodeStrategy", "use vfr decode strategy", null);
        Iterator it = frames.iterator();
        int i19 = 0;
        while (it.hasNext()) {
            int i26 = i19 + 1;
            if (((Number) it.next()).longValue() >= j16) {
                int size = frames.size() - i19;
                int i27 = (size * i17) / i16;
                List listJ0 = n0.J0(frames, size);
                long jCurrentTimeMillis = System.currentTimeMillis();
                e eVar = e.f270853a;
                int size2 = listJ0.size();
                ArrayList arrayList = new ArrayList(size2);
                for (int i28 = 0; i28 < size2; i28++) {
                    arrayList.add(Boolean.FALSE);
                }
                int i29 = i27 + 1;
                ArrayList arrayList2 = new ArrayList(i29);
                for (int i36 = 0; i36 < i29; i36++) {
                    ArrayList arrayList3 = new ArrayList(size2);
                    for (int i37 = 0; i37 < size2; i37++) {
                        arrayList3.add(2305843009213693952L);
                    }
                    arrayList2.add(arrayList3);
                }
                ArrayList arrayList4 = new ArrayList(i29);
                int i38 = 0;
                while (i38 < i29) {
                    ArrayList arrayList5 = new ArrayList(size2);
                    int i39 = i29;
                    for (int i46 = 0; i46 < size2; i46++) {
                        arrayList5.add(-1);
                    }
                    arrayList4.add(arrayList5);
                    i38++;
                    i29 = i39;
                }
                int i47 = 1;
                ((List) arrayList2.get(1)).set(0, 0L);
                ((List) arrayList4.get(1)).set(0, 0);
                ArrayList arrayList6 = new ArrayList();
                int i48 = 2;
                if (2 <= i27) {
                    while (true) {
                        arrayList6.clear();
                        arrayList6.add(Integer.valueOf(i48 - 2));
                        int i49 = i48 - 1;
                        int i56 = i49;
                        while (i56 < size2) {
                            while (true) {
                                if (arrayList6.size() <= i47) {
                                    str2 = str3;
                                    j18 = jCurrentTimeMillis;
                                    break;
                                }
                                str2 = str3;
                                j18 = jCurrentTimeMillis;
                                if (eVar.b(((Number) arrayList6.get(i47)).intValue(), ((Number) arrayList6.get(0)).intValue(), (List) arrayList2.get(i49), listJ0) >= ((Number) listJ0.get(i56)).doubleValue() * eVar.a(((Number) arrayList6.get(1)).intValue(), ((Number) arrayList6.get(0)).intValue(), listJ0)) {
                                    break;
                                }
                                arrayList6.remove(0);
                                jCurrentTimeMillis = j18;
                                str3 = str2;
                                i47 = 1;
                            }
                            int iIntValue = ((Number) n0.V(arrayList6)).intValue();
                            ((List) arrayList2.get(i48)).set(i56, Long.valueOf(((Number) ((List) arrayList2.get(i49)).get(iIntValue)).longValue() + ((((Number) listJ0.get(i56)).longValue() - ((Number) listJ0.get(iIntValue)).longValue()) * (((Number) listJ0.get(i56)).longValue() - ((Number) listJ0.get(iIntValue)).longValue()))));
                            ((List) arrayList4.get(i48)).set(i56, Integer.valueOf(iIntValue));
                            while (arrayList6.size() > 1 && eVar.b(i56, ((Number) arrayList6.get(c0.h(arrayList6))).intValue(), (List) arrayList2.get(i49), listJ0) * eVar.a(((Number) arrayList6.get(c0.h(arrayList6))).intValue(), ((Number) arrayList6.get(c0.h(arrayList6) - 1)).intValue(), listJ0) < eVar.b(((Number) arrayList6.get(c0.h(arrayList6))).intValue(), ((Number) arrayList6.get(c0.h(arrayList6) - 1)).intValue(), (List) arrayList2.get(i49), listJ0) * eVar.a(i56, ((Number) arrayList6.get(c0.h(arrayList6))).intValue(), listJ0)) {
                                arrayList6.remove(c0.h(arrayList6));
                            }
                            arrayList6.add(Integer.valueOf(i56));
                            i56++;
                            jCurrentTimeMillis = j18;
                            str3 = str2;
                            i47 = 1;
                        }
                        str = str3;
                        j17 = jCurrentTimeMillis;
                        if (i48 == i27) {
                            break;
                        }
                        i48++;
                        jCurrentTimeMillis = j17;
                        str3 = str;
                        i47 = 1;
                    }
                    i18 = 1;
                } else {
                    str = "DecodeStrategy";
                    j17 = jCurrentTimeMillis;
                    i18 = 1;
                }
                int iIntValue2 = size2 - i18;
                for (int i57 = i27; i57 > 0; i57--) {
                    arrayList.set(iIntValue2, Boolean.TRUE);
                    iIntValue2 = ((Number) ((List) arrayList4.get(i57)).get(iIntValue2)).intValue();
                }
                m2.j(str, "DropFrame, total frames = " + listJ0.size() + ", remain frames = " + i27 + ", cost " + (System.currentTimeMillis() - j17) + "ms", null);
                Iterator it5 = ((ArrayList) n0.X0(arrayList, listJ0)).iterator();
                long j19 = -1;
                while (it5.hasNext()) {
                    oh5.l lVar = (oh5.l) it5.next();
                    boolean zBooleanValue = ((Boolean) lVar.f319907d).booleanValue();
                    long jLongValue = ((Number) lVar.f319908e).longValue();
                    if (zBooleanValue) {
                        parents.put(Long.valueOf(jLongValue), Long.valueOf(j19));
                        outPts.put(Long.valueOf(jLongValue), c0.k(Long.valueOf(jLongValue)));
                        j19 = jLongValue;
                    }
                }
                return;
            }
            i19 = i26;
        }
    }
}
