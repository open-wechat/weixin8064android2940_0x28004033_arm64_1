package urgen.ur_0025;

import b94.c2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;
import oa.b;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0087 J6\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0087 \u00a2\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\u0087 J#\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0087 \u00a8\u0006\u0017"}, d2 = {"Lurgen/ur_0025/UR_81EF;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "UR_1332", "", "ptr", "", "", "tingItemList", "", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "", "checkSpam", "Loh5/f0;", "UR_3B14", "(J[[BIZ)V", "tingItem", b.INDEX, "UR_92DF", "UR_CF1B", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class UR_81EF {
    public static final UR_81EF INSTANCE = new UR_81EF();

    private UR_81EF() {
    }

    public static final native BaseObjectDef UR_1332();

    public static final native void UR_3B14(long ptr, byte[][] tingItemList, int scene, boolean checkSpam);

    public static final native void UR_92DF(long j16, byte[] bArr, int i16, int i17);

    public static final BaseObjectDef UR_C() {
        return new c2();
    }

    public static final native void UR_CF1B(long j16, byte[] bArr, int i16);
}
