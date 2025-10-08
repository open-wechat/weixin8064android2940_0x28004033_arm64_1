package androidx.compose.ui.platform;

import android.os.Binder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;

/* loaded from: classes12.dex */
public abstract class u2 {

    /* renamed from: a, reason: collision with root package name */
    public static final Class[] f6429a = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    public static final boolean a(Object obj) {
        if (!(obj instanceof t1.e0)) {
            Class[] clsArr = f6429a;
            for (int i16 = 0; i16 < 7; i16++) {
                if (clsArr[i16].isInstance(obj)) {
                    return true;
                }
            }
            return false;
        }
        j1.p4 p4Var = (j1.p4) ((t1.e0) obj);
        j1.q4 q4Var = p4Var.f275765d;
        if (q4Var != j1.v2.f275822a && q4Var != j1.g5.f275617a && q4Var != j1.b4.f275564a) {
            return false;
        }
        Object value = p4Var.getValue();
        if (value == null) {
            return true;
        }
        return a(value);
    }
}
