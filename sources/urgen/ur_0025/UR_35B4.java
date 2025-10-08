package urgen.ur_0025;

import b94.g3;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0011\u0010\n\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 J\u0011\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 J\u0019\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0087 J!\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0087 \u00a8\u0006\u0016"}, d2 = {"Lurgen/ur_0025/UR_35B4;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "UR_1332", "", "ptr", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "UR_ABD8", "UR_E769", "Loh5/f0;", "UR_5DB1", "", "tapeInfo", "UR_8744", "", "playType", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "UR_F71D", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_35B4 {
    public static final UR_35B4 INSTANCE = new UR_35B4();

    private UR_35B4() {
    }

    public static final native BaseObjectDef UR_1332();

    public static final native void UR_5DB1(long j16);

    public static final native void UR_8744(long j16, byte[] bArr);

    public static final native boolean UR_ABD8(long ptr, BaseObjectDef listener);

    public static final BaseObjectDef UR_C() {
        return new g3();
    }

    public static final native boolean UR_E769(long ptr);

    public static final native void UR_F71D(long j16, int i16, int i17);
}
