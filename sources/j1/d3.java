package j1;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class d3 {

    /* renamed from: a */
    public final List f275587a;

    public d3(List list, int i16, kotlin.jvm.internal.i iVar) {
        list = (i16 & 1) != 0 ? new ArrayList() : list;
        kotlin.jvm.internal.o.g(list, "list");
        this.f275587a = list;
    }

    public final void a(int i16) {
        List list = this.f275587a;
        if ((!list.isEmpty()) && (((Number) list.get(0)).intValue() == i16 || ((Number) list.get(list.size() - 1)).intValue() == i16)) {
            return;
        }
        int size = list.size();
        list.add(Integer.valueOf(i16));
        while (size > 0) {
            int i17 = ((size + 1) >>> 1) - 1;
            int iIntValue = ((Number) list.get(i17)).intValue();
            if (i16 <= iIntValue) {
                break;
            }
            list.set(size, Integer.valueOf(iIntValue));
            size = i17;
        }
        list.set(size, Integer.valueOf(i16));
    }

    public final int b() {
        int iIntValue;
        List list = this.f275587a;
        if (!(list.size() > 0)) {
            e1.c("Set is empty".toString());
            throw null;
        }
        int iIntValue2 = ((Number) list.get(0)).intValue();
        while ((!list.isEmpty()) && ((Number) list.get(0)).intValue() == iIntValue2) {
            list.set(0, ph5.n0.g0(list));
            list.remove(list.size() - 1);
            int size = list.size();
            int size2 = list.size() >>> 1;
            int i16 = 0;
            while (i16 < size2) {
                int iIntValue3 = ((Number) list.get(i16)).intValue();
                int i17 = (i16 + 1) * 2;
                int i18 = i17 - 1;
                int iIntValue4 = ((Number) list.get(i18)).intValue();
                if (i17 >= size || (iIntValue = ((Number) list.get(i17)).intValue()) <= iIntValue4) {
                    if (iIntValue4 > iIntValue3) {
                        list.set(i16, Integer.valueOf(iIntValue4));
                        list.set(i18, Integer.valueOf(iIntValue3));
                        i16 = i18;
                    }
                } else if (iIntValue > iIntValue3) {
                    list.set(i16, Integer.valueOf(iIntValue));
                    list.set(i17, Integer.valueOf(iIntValue3));
                    i16 = i17;
                }
            }
        }
        return iIntValue2;
    }
}
