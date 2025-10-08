package tw4;

import android.util.SparseArray;
import android.view.View;

/* loaded from: classes10.dex */
public class z8 {

    /* renamed from: a, reason: collision with root package name */
    public final View[] f367890a = new View[0];

    /* renamed from: b, reason: collision with root package name */
    public final int[] f367891b = new int[0];

    /* renamed from: c, reason: collision with root package name */
    public SparseArray[] f367892c;

    /* renamed from: d, reason: collision with root package name */
    public int f367893d;

    /* renamed from: e, reason: collision with root package name */
    public SparseArray f367894e;

    public static View a(SparseArray sparseArray, int i16) {
        int size = sparseArray.size();
        if (size <= 0) {
            return null;
        }
        for (int i17 = 0; i17 < size; i17++) {
            int iKeyAt = sparseArray.keyAt(i17);
            View view = (View) sparseArray.get(iKeyAt);
            if (iKeyAt == i16) {
                sparseArray.remove(iKeyAt);
                return view;
            }
        }
        int i18 = size - 1;
        View view2 = (View) sparseArray.valueAt(i18);
        sparseArray.remove(sparseArray.keyAt(i18));
        return view2;
    }
}
