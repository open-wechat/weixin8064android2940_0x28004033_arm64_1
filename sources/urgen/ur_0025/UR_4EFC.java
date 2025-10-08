package urgen.ur_0025;

import b94.g0;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u001b\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010\f\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0004H\u0087 J.\u0010\u0013\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0087 \u00a2\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u000eH\u0087 \u00a8\u0006\u001a"}, d2 = {"Lurgen/ur_0025/UR_4EFC;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "UR_741F", "", "ptr", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "UR_ABD8", "UR_C36B", "taskId", "", "UR_7DC0", "", "", "listenIds", "UR_ADB0", "(JI[Ljava/lang/String;)V", "listenId", "isCancel", "UR_5DA6", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_4EFC {
    public static final UR_4EFC INSTANCE = new UR_4EFC();

    private UR_4EFC() {
    }

    public static final native void UR_5DA6(long j16, int i16, int i17, String str, boolean z16);

    public static final native BaseObjectDef UR_741F(int scene);

    public static final native boolean UR_7DC0(long ptr, int taskId);

    public static final native void UR_ABD8(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_ADB0(long ptr, int taskId, String[] listenIds);

    public static final BaseObjectDef UR_C() {
        return new g0();
    }

    public static final native void UR_C36B(long j16, BaseObjectDef baseObjectDef);
}
