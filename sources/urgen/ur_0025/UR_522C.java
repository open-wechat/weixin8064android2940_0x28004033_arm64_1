package urgen.ur_0025;

import b94.a5;
import b94.g1;
import com.tencent.unit_rc.BaseObjectDef;
import gf5.gc0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0007\u00a8\u0006\f"}, d2 = {"Lurgen/ur_0025/UR_522C;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "obj", "Loh5/f0;", "URB_57FF", "URB_A990", "", "playingInfo", "URB_2274", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_522C {
    public static final UR_522C INSTANCE = new UR_522C();

    private UR_522C() {
    }

    public static final void URB_2274(BaseObjectDef obj, byte[] playingInfo) {
        o.g(obj, "obj");
        o.g(playingInfo, "playingInfo");
        ((g1) obj).n((gc0) a5.d(playingInfo, new gc0()));
    }

    public static final void URB_57FF(BaseObjectDef obj) {
        o.g(obj, "obj");
        ((g1) obj).p();
    }

    public static final void URB_A990(BaseObjectDef obj) {
        o.g(obj, "obj");
        ((g1) obj).n1();
    }
}
