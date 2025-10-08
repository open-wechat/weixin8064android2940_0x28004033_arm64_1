package urgen.ur_E2DE;

import com.tencent.unit_rc.BaseObjectDef;
import et1.q;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0013\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u001b\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0011\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u0019\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\rH\u0087 J\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u001b\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a8\u0006\u0016"}, d2 = {"Lurgen/ur_E2DE/UR_3301;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "from", "UR_21C5", "", "ptr", "UR_FBA4", "baseInfo", "Loh5/f0;", "UR_F2E1", "", "UR_D9E1", "data", "UR_4DDC", "UR_8F38", "eventAction", "UR_F932", "<init>", "()V", "urgen_iam_feat_ecs_core_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class UR_3301 {
    public static final UR_3301 INSTANCE = new UR_3301();

    private UR_3301() {
    }

    public static final native BaseObjectDef UR_21C5(int from);

    public static final native void UR_4DDC(long j16, byte[] bArr);

    public static final native BaseObjectDef UR_8F38(long ptr);

    public static final BaseObjectDef UR_C() {
        return new q();
    }

    public static final native byte[] UR_D9E1(long ptr);

    public static final native void UR_F2E1(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_F932(long j16, BaseObjectDef baseObjectDef);

    public static final native BaseObjectDef UR_FBA4(long ptr);
}
