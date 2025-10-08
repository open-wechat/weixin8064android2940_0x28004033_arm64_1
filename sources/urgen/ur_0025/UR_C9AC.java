package urgen.ur_0025;

import b94.f0;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0087 J\b\u0010\u0007\u001a\u00020\u0004H\u0007\u00a8\u0006\b"}, d2 = {"Lurgen/ur_0025/UR_C9AC;", "", "()V", "UR_21C5", "Lcom/tencent/unit_rc/BaseObjectDef;", "taskId", "", "UR_C", "aff_biz_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
public final class UR_C9AC {
    public static final UR_C9AC INSTANCE = new UR_C9AC();

    private UR_C9AC() {
    }

    public static final native BaseObjectDef UR_21C5(String taskId);

    public static final BaseObjectDef UR_C() {
        return new f0();
    }
}
