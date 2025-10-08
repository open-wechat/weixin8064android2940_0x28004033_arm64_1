package xb;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.n0;

/* loaded from: classes10.dex */
public final class c {

    /* renamed from: a */
    public static final c f422021a = new c();

    public final List a(List list, int i16, int i17, int i18, boolean z16) {
        int i19 = i18 / i17;
        ArrayList arrayList = new ArrayList();
        for (List<a> list2 : n0.L(list, i17)) {
            int size = (!z16 || list2.size() == i17) ? 0 : (i18 - (list2.size() * i19)) / 2;
            for (a aVar : list2) {
                int i26 = size + i19;
                Rect rect = new Rect(size, i16, i26, i16 + i19);
                if (!(!o.b(rect, aVar.f422020c))) {
                    rect = null;
                }
                if (rect != null) {
                    aVar.f422020c = rect;
                    arrayList.add(aVar);
                }
                size = i26;
            }
            i16 += i19;
        }
        return arrayList;
    }

    public final List b(List layoutList, int i16, int i17, int i18) {
        int i19;
        o.g(layoutList, "layoutList");
        layoutList.size();
        List listD0 = n0.D0(layoutList, new b());
        int i26 = 0;
        boolean z16 = true;
        if (i16 < 0) {
            return a(listD0, (listD0.size() > 2 || i18 == 0) ? 0 : (i18 - (i17 / 2)) / 2, listD0.size() <= 4 ? 2 : 3, i17, listD0.size() < 4);
        }
        if (listD0.size() <= 4) {
            ArrayList arrayList = new ArrayList();
            a aVar = (a) n0.Y(listD0, i16);
            if (aVar != null) {
                Rect rect = new Rect(0, 0, i17, i17);
                a aVar2 = o.b(aVar.f422020c, rect) ^ true ? aVar : null;
                if (aVar2 != null) {
                    aVar2.f422020c = rect;
                    arrayList.add(aVar2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listD0) {
                if (((a) obj).f422018a != i16) {
                    arrayList2.add(obj);
                }
            }
            arrayList.addAll(a(arrayList2, i17, 3, i17, false));
            return arrayList;
        }
        ArrayList arrayList3 = new ArrayList();
        int i27 = i16 / 3;
        if (i16 >= 3) {
            arrayList3.addAll(a(listD0.subList(0, i16 - (i16 % 3)), 0, 3, i17, false));
        }
        int i28 = i17 / 3;
        int i29 = (i27 * i28) + 0;
        int i36 = i27 * 3;
        int i37 = (i27 + 1) * 3;
        List listSubList = listD0.subList(i36, Math.min(i37, listD0.size()));
        int i38 = i16 % 3;
        ArrayList arrayList4 = new ArrayList();
        boolean z17 = false;
        int i39 = 0;
        int i46 = 0;
        int i47 = 0;
        for (Object obj2 : listSubList) {
            int i48 = i26 + 1;
            if (i26 < 0) {
                c0.p();
                throw null;
            }
            a aVar3 = (a) obj2;
            if (i26 == i38) {
                if (i39 == 0) {
                    i46 = i28 * 2;
                }
                int i49 = i28 * 2;
                Rect rect2 = new Rect(i39, i29, i39 + i49, i49 + i29);
                if (!(o.b(aVar3.f422020c, rect2) ^ z16)) {
                    aVar3 = null;
                }
                if (aVar3 != null) {
                    aVar3.f422020c = rect2;
                    arrayList4.add(aVar3);
                }
                i19 = i38;
                z17 = z16;
            } else {
                if (!z17) {
                    i39 = i28;
                }
                int i56 = i29 + i47;
                i19 = i38;
                Rect rect3 = new Rect(i46, i56, i46 + i28, i56 + i28);
                z16 = true;
                if (!(!o.b(aVar3.f422020c, rect3))) {
                    aVar3 = null;
                }
                if (aVar3 != null) {
                    aVar3.f422020c = rect3;
                    arrayList4.add(aVar3);
                }
                i47 += i28;
            }
            i38 = i19;
            i26 = i48;
        }
        arrayList3.addAll(arrayList4);
        int i57 = (i28 * 2) + i29;
        if (i37 < listD0.size()) {
            arrayList3.addAll(a(listD0.subList(i37, listD0.size()), i57, 3, i17, false));
        }
        return arrayList3;
    }
}
