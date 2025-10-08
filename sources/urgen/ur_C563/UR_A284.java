package urgen.ur_C563;

import com.tencent.unit_rc.BaseObjectDef;
import com.tencent.unit_rc.LibraryLoader;
import gf5.uu;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import u01.g0;
import u01.h0;
import u01.l;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0011\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0019\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\bH\u0087 J\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0002H\u0007J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0002H\u0007J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0002H\u0007J\u0018\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\bH\u0007\u00a8\u0006\u0015"}, d2 = {"Lurgen/ur_C563/UR_A284;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "ptr", "", "UR_907B", "", "UR_F3EE", "UR_727F", "openParams", "Loh5/f0;", "UR_B8F6", "obj", "URB_907B", "URB_F3EE", "URB_727F", "URB_B8F6", "<init>", "()V", "urgen_iam_common_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_A284 {
    public static final UR_A284 INSTANCE = new UR_A284();

    static {
        LibraryLoader.INSTANCE.load("aff_biz");
    }

    private UR_A284() {
    }

    public static final byte[] URB_727F(BaseObjectDef obj) {
        o.g(obj, "obj");
        byte[] byteArray = ((g0) obj).B0().toByteArray();
        o.d(byteArray);
        return byteArray;
    }

    public static final String URB_907B(BaseObjectDef obj) {
        o.g(obj, "obj");
        return ((g0) obj).i();
    }

    public static final void URB_B8F6(BaseObjectDef obj, byte[] openParams) {
        o.g(obj, "obj");
        o.g(openParams, "openParams");
        ((g0) obj).u0((uu) l.b(openParams, new uu()));
    }

    public static final byte[] URB_F3EE(BaseObjectDef obj) {
        o.g(obj, "obj");
        byte[] byteArray = ((g0) obj).D0().toByteArray();
        o.d(byteArray);
        return byteArray;
    }

    public static final native byte[] UR_727F(long ptr);

    public static final native String UR_907B(long ptr);

    public static final native void UR_B8F6(long j16, byte[] bArr);

    public static final BaseObjectDef UR_C() {
        return new h0();
    }

    public static final native byte[] UR_F3EE(long ptr);
}
