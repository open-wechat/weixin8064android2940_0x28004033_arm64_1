package urgen.ur_C563;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.unit_rc.BaseObjectDef;
import com.tencent.unit_rc.LibraryLoader;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import u01.p0;
import u01.q0;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\f\u0010\rJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0019\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087 J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0007\u00a8\u0006\u000e"}, d2 = {"Lurgen/ur_C563/UR_D54C;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "ptr", "", ConstantsKinda.INTENT_LITEAPP_PATH, "Loh5/f0;", "UR_0A45", "obj", "URB_0A45", "<init>", "()V", "urgen_iam_common_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_D54C {
    public static final UR_D54C INSTANCE = new UR_D54C();

    static {
        LibraryLoader.INSTANCE.load("aff_biz");
    }

    private UR_D54C() {
    }

    public static final void URB_0A45(BaseObjectDef obj, String path) {
        o.g(obj, "obj");
        o.g(path, "path");
        UR_0A45(((q0) ((p0) obj)).getCppPointer(), path);
    }

    public static final native void UR_0A45(long j16, String str);

    public static final BaseObjectDef UR_C() {
        return new q0();
    }
}
