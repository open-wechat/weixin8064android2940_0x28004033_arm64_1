package urgen.ur_0025;

import b94.p;
import com.tencent.tmassistantsdk.storage.table.ClientInfoTable;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0019\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u0019\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\tH\u0087 J\u0019\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0087 J\u0011\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 \u00a8\u0006\u0016"}, d2 = {"Lurgen/ur_0025/UR_42A9;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "UR_1332", "", "ptr", "", ClientInfoTable.Columns.CLIENTID, "", "UR_487E", "", "UR_A7F9", "quality", "Loh5/f0;", "UR_8D77", "", "enable", "UR_2FE9", "UR_8B30", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_42A9 {
    public static final UR_42A9 INSTANCE = new UR_42A9();

    private UR_42A9() {
    }

    public static final native BaseObjectDef UR_1332();

    public static final native void UR_2FE9(long j16, boolean z16);

    public static final native int UR_487E(long ptr, String clientId);

    public static final native void UR_8B30(long j16);

    public static final native void UR_8D77(long j16, int i16);

    public static final native int[] UR_A7F9(long ptr, String clientId);

    public static final BaseObjectDef UR_C() {
        return new p();
    }
}
