package urgen.ur_0025;

import b94.i3;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010\n\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0087 J!\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0087 J\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 J\u0011\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 J\u0019\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u000bH\u0087 J\u001b\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\rH\u0087 J!\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rH\u0087 \u00a8\u0006\u001a"}, d2 = {"Lurgen/ur_0025/UR_E533;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "UR_1332", "", "ptr", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "UR_ABD8", "UR_C36B", "", "syncBuffer", "", ProviderConstants.API_COLNAME_FEATURE_VERSION, "UR_D729", "UR_937E", "UR_DD55", "params", "UR_EAD2", "type", "UR_B512", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "UR_15F9", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_E533 {
    public static final UR_E533 INSTANCE = new UR_E533();

    private UR_E533() {
    }

    public static final native BaseObjectDef UR_1332();

    public static final native void UR_15F9(long j16, int i16, int i17);

    public static final native byte[] UR_937E(long ptr);

    public static final native void UR_ABD8(long j16, BaseObjectDef baseObjectDef);

    public static final native byte[] UR_B512(long ptr, int type);

    public static final BaseObjectDef UR_C() {
        return new i3();
    }

    public static final native void UR_C36B(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_D729(long j16, byte[] bArr, int i16);

    public static final native void UR_DD55(long j16);

    public static final native void UR_EAD2(long j16, byte[] bArr);
}
