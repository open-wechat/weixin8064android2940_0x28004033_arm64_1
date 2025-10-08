package gh;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.d0;
import ph5.n0;

/* loaded from: classes8.dex */
public abstract class c {
    public static final boolean a(boolean[] zArr) {
        int iAvailableProcessors;
        boolean z16;
        if (zArr == null) {
            return false;
        }
        if (zArr.length == 0) {
            return false;
        }
        int length = zArr.length;
        try {
            File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(b.f247100a);
            o.d(fileArrListFiles);
            iAvailableProcessors = fileArrListFiles.length;
        } catch (Exception unused) {
            iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        }
        if (length != iAvailableProcessors) {
            return false;
        }
        int length2 = zArr.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length2) {
                z16 = false;
                break;
            }
            if (zArr[i16]) {
                z16 = true;
                break;
            }
            i16++;
        }
        return z16;
    }

    public static final String b(boolean[] zArr) {
        if (zArr == null) {
            return "null";
        }
        ArrayList arrayList = new ArrayList(zArr.length);
        int length = zArr.length;
        int i16 = 0;
        int i17 = 0;
        while (i16 < length) {
            int i18 = i17 + 1;
            arrayList.add(zArr[i16] ? Integer.valueOf(i17) : null);
            i16++;
            i17 = i18;
        }
        return n0.e0(n0.T(arrayList), "", null, null, 0, null, a.f247099d, 30, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ca A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.List c() {
        /*
            Method dump skipped, instructions count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gh.c.c():java.util.List");
    }

    public static final boolean[] d() {
        boolean z16;
        Integer num;
        List listC = c();
        if (listC.isEmpty()) {
            z16 = true;
        } else {
            Iterator it = listC.iterator();
            while (it.hasNext()) {
                if (!(((Number) it.next()).intValue() > 0)) {
                    z16 = false;
                    break;
                }
            }
            z16 = true;
        }
        if (!z16 || (num = (Integer) n0.m0(listC)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(d0.q(listC, 10));
        Iterator it5 = listC.iterator();
        while (it5.hasNext()) {
            arrayList.add(Boolean.valueOf(((Number) it5.next()).intValue() == num.intValue()));
        }
        return n0.K0(arrayList);
    }

    public static final boolean[] e() {
        boolean z16;
        boolean[] zArrD = d();
        if (!a(zArrD)) {
            return null;
        }
        o.d(zArrD);
        ArrayList arrayList = new ArrayList();
        for (boolean z17 : zArrD) {
            if (z17) {
                arrayList.add(Boolean.valueOf(z17));
            }
        }
        int size = arrayList.size();
        if (size <= 1) {
            return null;
        }
        int i16 = (size + 1) / 2;
        ArrayList arrayList2 = new ArrayList(zArrD.length);
        int i17 = 0;
        for (boolean z18 : zArrD) {
            if (!z18 || i17 >= i16) {
                z16 = false;
            } else {
                i17++;
                z16 = true;
            }
            arrayList2.add(Boolean.valueOf(z16));
        }
        return n0.K0(arrayList2);
    }

    public static final boolean[] f() {
        boolean z16;
        Integer num;
        boolean z17;
        List listC = c();
        if (listC.isEmpty()) {
            z16 = true;
        } else {
            Iterator it = listC.iterator();
            while (it.hasNext()) {
                if (!(((Number) it.next()).intValue() > 0)) {
                    z16 = false;
                    break;
                }
            }
            z16 = true;
        }
        if (!z16 || (num = (Integer) n0.m0(listC)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(d0.q(listC, 10));
        Iterator it5 = listC.iterator();
        boolean z18 = false;
        while (it5.hasNext()) {
            int iIntValue = ((Number) it5.next()).intValue();
            if (z18 || iIntValue != num.intValue()) {
                z17 = false;
            } else {
                z18 = true;
                z17 = true;
            }
            arrayList.add(Boolean.valueOf(z17));
        }
        return n0.K0(arrayList);
    }
}
