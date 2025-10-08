package b1;

import java.util.List;

/* loaded from: classes12.dex */
public abstract class f1 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f10660a = 2500;

    /* renamed from: b, reason: collision with root package name */
    public static final float f10661b = 1500;

    public static final int a(List list, boolean z16) {
        b1 b1Var = new b1(z16, list);
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (i16 < list.size()) {
            int iIntValue = ((Number) b1Var.invoke(Integer.valueOf(i16))).intValue();
            if (iIntValue == -1) {
                i16++;
            } else {
                int iMax = 0;
                while (i16 < list.size() && ((Number) b1Var.invoke(Integer.valueOf(i16))).intValue() == iIntValue) {
                    iMax = Math.max(iMax, z16 ? i3.q.b(((q0) ((k) list.get(i16))).f10778g) : (int) (((q0) ((k) list.get(i16))).f10778g >> 32));
                    i16++;
                }
                i17 += iMax;
                i18++;
            }
        }
        return i17 / i18;
    }

    public static final k b(r1 r1Var, int i16) {
        Object obj;
        List listB = r1Var.f().b();
        int size = listB.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size) {
                obj = null;
                break;
            }
            obj = listB.get(i17);
            if (((q0) ((k) obj)).f10774c == i16) {
                break;
            }
            i17++;
        }
        return (k) obj;
    }
}
