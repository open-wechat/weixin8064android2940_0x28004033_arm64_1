package urgen.ur_0025;

import b94.h0;
import b94.i0;
import b94.j0;
import b94.v0;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0013\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0087 J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0007J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H\u0007J\"\u0010\u0010\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0007\u00a8\u0006\u0013"}, d2 = {"Lurgen/ur_0025/UR_68E4;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "instance", "Loh5/f0;", "UR_2E66", "UR_AFBA", "obj", "", "attached", "URB_8473", "URB_7705", "", "timeout", "callback", "URB_DCEE", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_68E4 {
    public static final UR_68E4 INSTANCE = new UR_68E4();

    private UR_68E4() {
    }

    public static final boolean URB_7705(BaseObjectDef obj) {
        o.g(obj, "obj");
        return ((h0) obj).Q0();
    }

    public static final void URB_8473(BaseObjectDef obj, boolean z16) {
        o.g(obj, "obj");
        ((h0) obj).O(z16);
    }

    public static final void URB_DCEE(BaseObjectDef obj, long j16, BaseObjectDef baseObjectDef) {
        o.g(obj, "obj");
        ((h0) obj).K0(j16, v0.f13516r.b((j0) baseObjectDef));
    }

    public static final native void UR_2E66(BaseObjectDef baseObjectDef);

    public static final native BaseObjectDef UR_AFBA();

    public static final BaseObjectDef UR_C() {
        return new i0();
    }
}
