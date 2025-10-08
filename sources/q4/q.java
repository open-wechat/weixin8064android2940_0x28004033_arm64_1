package q4;

import android.util.Printer;
import androidx.gridlayout.widget.GridLayout;
import java.lang.reflect.Array;
import java.util.HashMap;

/* loaded from: classes12.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final int[] f332923a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f332924b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f332925c;

    public q(Object[] objArr, Object[] objArr2) {
        int length = objArr.length;
        int[] iArr = new int[length];
        HashMap map = new HashMap();
        for (int i16 = 0; i16 < length; i16++) {
            Object obj = objArr[i16];
            Integer numValueOf = (Integer) map.get(obj);
            if (numValueOf == null) {
                numValueOf = Integer.valueOf(map.size());
                map.put(obj, numValueOf);
            }
            iArr[i16] = numValueOf.intValue();
        }
        this.f332923a = iArr;
        this.f332924b = a(objArr, iArr);
        this.f332925c = a(objArr2, iArr);
    }

    public static Object[] a(Object[] objArr, int[] iArr) {
        int length = objArr.length;
        Class<?> componentType = objArr.getClass().getComponentType();
        Printer printer = GridLayout.f7205o;
        int iMax = -1;
        for (int i16 : iArr) {
            iMax = Math.max(iMax, i16);
        }
        Object[] objArr2 = (Object[]) Array.newInstance(componentType, iMax + 1);
        for (int i17 = 0; i17 < length; i17++) {
            objArr2[iArr[i17]] = objArr[i17];
        }
        return objArr2;
    }
}
