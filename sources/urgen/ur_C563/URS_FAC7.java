package urgen.ur_C563;

import bv4.n0;
import iw1.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oy1.e;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\bH\u0007J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\nH\u0007\u00a8\u0006\u000b"}, d2 = {"Lurgen/ur_C563/URS_FAC7;", "", "()V", "UR_0A6A", "", "key", "defValue", "UR_23DB", "", "UR_6F2C", "", "plugin-ilink_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
public final class URS_FAC7 {
    public static final URS_FAC7 INSTANCE = new URS_FAC7();

    private URS_FAC7() {
    }

    public static final String UR_0A6A(String key, String defValue) {
        o.g(key, "key");
        o.g(defValue, "defValue");
        String strIa = ((e) ((e0) n0.c(e0.class))).Ia(key, defValue);
        return strIa == null ? defValue : strIa;
    }

    public static final boolean UR_23DB(String key, boolean defValue) {
        o.g(key, "key");
        String strIa = ((e) ((e0) n0.c(e0.class))).Ia(key, null);
        if (strIa == null) {
            return defValue;
        }
        return Integer.parseInt(strIa) != 0;
    }

    public static final int UR_6F2C(String key, int defValue) {
        o.g(key, "key");
        String strIa = ((e) ((e0) n0.c(e0.class))).Ia(key, null);
        return strIa == null ? defValue : Integer.parseInt(strIa);
    }
}
