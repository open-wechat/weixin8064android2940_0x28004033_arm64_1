package urgen.ur_E2DE;

import com.tencent.unit_rc.BaseObjectDef;
import et1.w;
import kotlin.Metadata;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0019\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u0019\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u0019\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0087 J&\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0087 \u00a2\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0007H\u0087 J#\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002H\u0087 J#\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002H\u0087 J#\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0019\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\rH\u0087 J\u0019\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\rH\u0087 \u00a8\u0006\u001d"}, d2 = {"Lurgen/ur_E2DE/UR_A8F4;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "UR_1332", "", "ptr", "", "req", "UR_5C65", "UR_DE24", "UR_8EDC", "", "", "jsonStringList", "UR_E8DC", "(J[Ljava/lang/String;)[B", "resp", "UR_0158", "callback", "Loh5/f0;", "UR_A36E", "UR_F067", "UR_B280", "str", "UR_A5D3", "UR_48E7", "<init>", "()V", "urgen_iam_feat_ecs_core_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_A8F4 {
    public static final UR_A8F4 INSTANCE = new UR_A8F4();

    private UR_A8F4() {
    }

    public static final native String UR_0158(long ptr, byte[] resp);

    public static final native BaseObjectDef UR_1332();

    public static final native String UR_48E7(long ptr, String str);

    public static final native byte[] UR_5C65(long ptr, byte[] req);

    public static final native byte[] UR_8EDC(long ptr, byte[] req);

    public static final native void UR_A36E(long j16, byte[] bArr, BaseObjectDef baseObjectDef);

    public static final native String UR_A5D3(long ptr, String str);

    public static final native void UR_B280(long j16, byte[] bArr, BaseObjectDef baseObjectDef);

    public static final BaseObjectDef UR_C() {
        return new w();
    }

    public static final native byte[] UR_DE24(long ptr, byte[] req);

    public static final native byte[] UR_E8DC(long ptr, String[] jsonStringList);

    public static final native void UR_F067(long j16, byte[] bArr, BaseObjectDef baseObjectDef);
}
