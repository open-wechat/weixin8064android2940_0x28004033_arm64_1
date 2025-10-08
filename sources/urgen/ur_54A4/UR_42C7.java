package urgen.ur_54A4;

import com.tencent.unit_rc.BaseObjectDef;
import gl.d4;
import kotlin.Metadata;
import n53.e0;
import oa.b;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0011\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 J6\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0087 \u00a2\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\tH\u0087 J!\u0010\u0016\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0007H\u0087 \u00a8\u0006\u0019"}, d2 = {"Lurgen/ur_54A4/UR_42C7;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "UR_AFBA", "", d4.COL_FINDEROBJECT, "", "UR_75AB", "", "ptr", "", "finderObjects", "", "commentScene", "downloadType", "Loh5/f0;", "UR_E604", "(J[[BII)V", "UR_9F7B", "feedId", b.SUCCESS, "UR_62C3", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class UR_42C7 {
    public static final UR_42C7 INSTANCE = new UR_42C7();

    private UR_42C7() {
    }

    public static final native void UR_62C3(long j16, long j17, boolean z16);

    public static final native boolean UR_75AB(byte[] finderObject);

    public static final native void UR_9F7B(long j16);

    public static final native BaseObjectDef UR_AFBA();

    public static final BaseObjectDef UR_C() {
        return new e0();
    }

    public static final native void UR_E604(long ptr, byte[][] finderObjects, int commentScene, int downloadType);
}
