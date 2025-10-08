package b45;

import android.text.TextUtils;
import android.util.SparseIntArray;

/* loaded from: classes7.dex */
public abstract class c1 {

    /* renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f11997a = new SparseIntArray();

    public static nt0.i2 a(String str) {
        boolean z16;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iHashCode = str.hashCode();
        SparseIntArray sparseIntArray = f11997a;
        synchronized (sparseIntArray) {
            int i16 = sparseIntArray.get(iHashCode, 0) - 1;
            if (i16 <= 0) {
                sparseIntArray.delete(iHashCode);
                z16 = true;
            } else {
                sparseIntArray.put(iHashCode, i16);
                z16 = false;
            }
        }
        return z16 ? nt0.k2.d().e(str) : nt0.k2.d().c(str, false);
    }
}
