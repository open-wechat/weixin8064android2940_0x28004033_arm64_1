package urgen.ur_2BA9;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.unit_rc.BaseObjectDef;
import do5.l;
import kotlin.Metadata;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0011\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 J6\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0007H\u0087 \u00a2\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0007H\u0087 \u00a8\u0006\u0016"}, d2 = {"Lurgen/ur_2BA9/UR_81EF;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "UR_1332", "", "ptr", "", "UR_42F4", "", "", "tingItemList", "", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "checkSpam", "Loh5/f0;", "UR_ED55", "(J[[BIZ)V", "tingItem", "UR_F80D", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class UR_81EF {
    public static final UR_81EF INSTANCE = new UR_81EF();

    private UR_81EF() {
    }

    public static final native BaseObjectDef UR_1332();

    public static final native boolean UR_42F4(long ptr);

    public static final BaseObjectDef UR_C() {
        return new l();
    }

    public static final native void UR_ED55(long ptr, byte[][] tingItemList, int scene, boolean checkSpam);

    public static final native void UR_F80D(long j16, byte[] bArr, int i16, boolean z16);
}
