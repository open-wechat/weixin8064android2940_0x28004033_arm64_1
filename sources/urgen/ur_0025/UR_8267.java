package urgen.ur_0025;

import b94.q3;
import b94.r3;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0087 J \u0010\f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007\u00a8\u0006\u000f"}, d2 = {"Lurgen/ur_0025/UR_8267;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "ptr", "", "state", "event", "Loh5/f0;", "UR_A155", "obj", "URB_A155", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public final class UR_8267 {
    public static final UR_8267 INSTANCE = new UR_8267();

    private UR_8267() {
    }

    public static final void URB_A155(BaseObjectDef obj, int i16, int i17) {
        o.g(obj, "obj");
        UR_A155(((r3) ((q3) obj)).getCppPointer(), i16, i17);
    }

    public static final native void UR_A155(long j16, int i16, int i17);

    public static final BaseObjectDef UR_C() {
        return new r3();
    }
}
