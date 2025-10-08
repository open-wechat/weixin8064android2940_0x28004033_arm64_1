package urgen.ur_E2DE;

import com.tencent.unit_rc.BaseObjectDef;
import et1.k;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0087 J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0087 J\b\u0010\f\u001a\u00020\u0004H\u0007\u00a8\u0006\r"}, d2 = {"Lurgen/ur_E2DE/UR_B83C;", "", "()V", "UR_21C5", "Lcom/tencent/unit_rc/BaseObjectDef;", "thresholdMs", "", "UR_B590", "", "ptr", "key", "", "UR_C", "urgen_iam_feat_ecs_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class UR_B83C {
    public static final UR_B83C INSTANCE = new UR_B83C();

    private UR_B83C() {
    }

    public static final native BaseObjectDef UR_21C5(long thresholdMs);

    public static final native boolean UR_B590(long ptr, String key);

    public static final BaseObjectDef UR_C() {
        return new k();
    }
}
