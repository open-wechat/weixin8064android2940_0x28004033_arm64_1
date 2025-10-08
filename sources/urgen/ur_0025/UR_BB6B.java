package urgen.ur_0025;

import b94.a5;
import b94.n2;
import b94.q2;
import com.tencent.unit_rc.BaseObjectDef;
import gf5.hc0;
import gf5.jc0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0007J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0007J4\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0007\u00a8\u0006\u0012"}, d2 = {"Lurgen/ur_0025/UR_BB6B;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "obj", "service", "Loh5/f0;", "URB_EC19", "", "item", "URB_295F", "context", "", "state", "event", "eventContext", "URB_4EA7", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_BB6B {
    public static final UR_BB6B INSTANCE = new UR_BB6B();

    private UR_BB6B() {
    }

    public static final void URB_295F(BaseObjectDef obj, byte[] item) {
        o.g(obj, "obj");
        o.g(item, "item");
        ((q2) obj).q0(item);
    }

    public static final void URB_4EA7(BaseObjectDef obj, byte[] bArr, int i16, int i17, byte[] bArr2) {
        o.g(obj, "obj");
        ((q2) obj).y0(bArr != null ? (hc0) a5.b(bArr, new hc0()) : null, i16, i17, bArr2 != null ? (jc0) a5.b(bArr2, new jc0()) : null);
    }

    public static final void URB_EC19(BaseObjectDef obj, BaseObjectDef baseObjectDef) {
        o.g(obj, "obj");
        ((q2) obj).Z((n2) baseObjectDef);
    }
}
