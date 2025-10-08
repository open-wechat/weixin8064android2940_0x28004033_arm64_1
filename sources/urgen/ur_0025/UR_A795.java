package urgen.ur_0025;

import b94.a5;
import b94.l1;
import com.tencent.unit_rc.BaseObjectDef;
import gf5.gc0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007\u00a8\u0006\n"}, d2 = {"Lurgen/ur_0025/UR_A795;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "obj", "", "playingInfo", "Loh5/f0;", "URB_2274", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_A795 {
    public static final UR_A795 INSTANCE = new UR_A795();

    private UR_A795() {
    }

    public static final void URB_2274(BaseObjectDef obj, byte[] playingInfo) {
        o.g(obj, "obj");
        o.g(playingInfo, "playingInfo");
        ((l1) obj).n((gc0) a5.d(playingInfo, new gc0()));
    }
}
