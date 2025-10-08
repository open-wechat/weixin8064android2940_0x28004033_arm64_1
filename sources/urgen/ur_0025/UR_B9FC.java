package urgen.ur_0025;

import b94.u;
import b94.v;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0004H\u0007J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\tH\u0007J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0018\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\rH\u0007\u00a8\u0006\u0013"}, d2 = {"Lurgen/ur_0025/UR_B9FC;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "obj", "", "URB_20D5", "bufferId", "Loh5/f0;", "URB_2272", "", "URB_E76B", "peakPower", "URB_D90A", "", "URB_884B", "isFinal", "URB_EFC4", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_B9FC {
    public static final UR_B9FC INSTANCE = new UR_B9FC();

    private UR_B9FC() {
    }

    public static final long URB_20D5(BaseObjectDef obj) {
        o.g(obj, "obj");
        return ((v) ((u) obj)).f13513d;
    }

    public static final void URB_2272(BaseObjectDef obj, long j16) {
        o.g(obj, "obj");
        v vVar = (v) ((u) obj);
        vVar.f13513d = j16;
        vVar.notifyFieldUpdated(0);
    }

    public static final boolean URB_884B(BaseObjectDef obj) {
        o.g(obj, "obj");
        return ((v) ((u) obj)).f13515f;
    }

    public static final void URB_D90A(BaseObjectDef obj, float f16) {
        o.g(obj, "obj");
        v vVar = (v) ((u) obj);
        vVar.f13514e = f16;
        vVar.notifyFieldUpdated(1);
    }

    public static final float URB_E76B(BaseObjectDef obj) {
        o.g(obj, "obj");
        return ((v) ((u) obj)).f13514e;
    }

    public static final void URB_EFC4(BaseObjectDef obj, boolean z16) {
        o.g(obj, "obj");
        v vVar = (v) ((u) obj);
        vVar.f13515f = z16;
        vVar.notifyFieldUpdated(2);
    }
}
