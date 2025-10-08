package urgen.ur_E2DE;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.unit_rc.BaseObjectDef;
import et1.v;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0087 J#\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0019\u0010\f\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0087 J5\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0087 J-\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0087 J-\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a8\u0006\u0018"}, d2 = {"Lurgen/ur_E2DE/UR_4D54;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "UR_1332", "", "ptr", "", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "handler", "Loh5/f0;", "UR_2841", "UR_2936", "", "jumpInfo", "context", "preloadConfig", "callback", "UR_E604", "UR_6E69", "json", "UR_D912", "<init>", "()V", "urgen_iam_feat_ecs_core_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_4D54 {
    public static final UR_4D54 INSTANCE = new UR_4D54();

    private UR_4D54() {
    }

    public static final native BaseObjectDef UR_1332();

    public static final native void UR_2841(long j16, String str, BaseObjectDef baseObjectDef);

    public static final native void UR_2936(long j16, String str);

    public static final native void UR_6E69(long j16, byte[] bArr, BaseObjectDef baseObjectDef, BaseObjectDef baseObjectDef2);

    public static final BaseObjectDef UR_C() {
        return new v();
    }

    public static final native void UR_D912(long j16, String str, BaseObjectDef baseObjectDef, BaseObjectDef baseObjectDef2);

    public static final native void UR_E604(long j16, byte[] bArr, BaseObjectDef baseObjectDef, byte[] bArr2, BaseObjectDef baseObjectDef2);
}
