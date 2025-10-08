package urgen.ur_54A4;

import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;
import n53.t1;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\t\u0010\u0004\u001a\u00020\u0002H\u0087 J\u0011\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 J\u0019\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0087 J\u0011\u0010\f\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 J\u001b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0087 \u00a8\u0006\u0010"}, d2 = {"Lurgen/ur_54A4/UR_5769;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "UR_1332", "", "ptr", "UR_A625", "", "sessionId", "Loh5/f0;", "UR_A93F", "UR_5F11", "UR_0C6B", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class UR_5769 {
    public static final UR_5769 INSTANCE = new UR_5769();

    private UR_5769() {
    }

    public static final native BaseObjectDef UR_0C6B(long ptr, String sessionId);

    public static final native BaseObjectDef UR_1332();

    public static final native void UR_5F11(long j16);

    public static final native BaseObjectDef UR_A625(long ptr);

    public static final native void UR_A93F(long j16, String str);

    public static final BaseObjectDef UR_C() {
        return new t1();
    }
}
