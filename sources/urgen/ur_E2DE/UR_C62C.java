package urgen.ur_E2DE;

import com.tencent.unit_rc.BaseObjectDef;
import et1.f;
import kotlin.Metadata;
import oa.b;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0087 J8\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a2\u0006\u0004\b\u000e\u0010\u000fJ8\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a2\u0006\u0004\b\u0010\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\bH\u0087 J\u0019\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\bH\u0087 \u00a8\u0006\u0016"}, d2 = {"Lurgen/ur_E2DE/UR_C62C;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "UR_1332", "", "ptr", "", "", "jsonStrList", "", b.SOURCE, "callback", "Loh5/f0;", "UR_B8C5", "(J[Ljava/lang/String;ILcom/tencent/unit_rc/BaseObjectDef;)V", "UR_859E", "str", "UR_A5D3", "UR_48E7", "<init>", "()V", "urgen_iam_feat_ecs_core_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class UR_C62C {
    public static final UR_C62C INSTANCE = new UR_C62C();

    private UR_C62C() {
    }

    public static final native BaseObjectDef UR_1332();

    public static final native String UR_48E7(long ptr, String str);

    public static final native void UR_859E(long ptr, String[] jsonStrList, int source, BaseObjectDef callback);

    public static final native String UR_A5D3(long ptr, String str);

    public static final native void UR_B8C5(long ptr, String[] jsonStrList, int source, BaseObjectDef callback);

    public static final BaseObjectDef UR_C() {
        return new f();
    }
}
