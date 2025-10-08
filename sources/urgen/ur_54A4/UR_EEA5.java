package urgen.ur_54A4;

import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import n53.g0;
import n53.h0;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\f\u0010\rJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0019\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087 J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0007\u00a8\u0006\u000e"}, d2 = {"Lurgen/ur_54A4/UR_EEA5;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "ptr", "", "isActive", "Loh5/f0;", "UR_6433", "obj", "URB_6433", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class UR_EEA5 {
    public static final UR_EEA5 INSTANCE = new UR_EEA5();

    private UR_EEA5() {
    }

    public static final void URB_6433(BaseObjectDef obj, boolean z16) {
        o.g(obj, "obj");
        UR_6433(((h0) ((g0) obj)).getCppPointer(), z16);
    }

    public static final native void UR_6433(long j16, boolean z16);

    public static final BaseObjectDef UR_C() {
        return new h0();
    }
}
