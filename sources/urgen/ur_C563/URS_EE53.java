package urgen.ur_C563;

import com.tencent.mm.plugin.zero.a;
import com.tencent.mm.sdk.platformtools.m2;
import eo4.e;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.x;
import rg0.j1;
import wk5.h0;
import wk5.q0;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0018\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\tH\u0007\u00a8\u0006\f"}, d2 = {"Lurgen/ur_C563/URS_EE53;", "", "()V", "UR_00FB", "", "key", "", "defValue", "UR_48DE", "", "UR_EB40", "UR_F127", "plugin-ilink_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class URS_EE53 {
    public static final URS_EE53 INSTANCE = new URS_EE53();

    private URS_EE53() {
    }

    public static final boolean UR_00FB(String key, boolean defValue) {
        o.g(key, "key");
        return ((a) ((e) j1.s(e.class))).b().b(key, defValue ? 1 : 0) != 0;
    }

    public static final int UR_48DE(String key) {
        o.g(key, "key");
        String strD = ((a) ((e) j1.s(e.class))).b().d(key);
        if (strD == null) {
            return 0;
        }
        try {
            x xVarD = q0.d(strD, 16);
            if (xVarD != null) {
                return (int) xVarD.f319926d;
            }
            h0.f(strD);
            throw null;
        } catch (Throwable unused) {
            m2.s("DynamicConfigJavaStatic", "failed to parse hexValue for key : ".concat(key), null);
            return 0;
        }
    }

    public static final String UR_EB40(String key) {
        o.g(key, "key");
        String strD = ((a) ((e) j1.s(e.class))).b().d(key);
        return strD == null ? "" : strD;
    }

    public static final int UR_F127(String key, int defValue) {
        o.g(key, "key");
        return ((a) ((e) j1.s(e.class))).b().b(key, defValue);
    }
}
