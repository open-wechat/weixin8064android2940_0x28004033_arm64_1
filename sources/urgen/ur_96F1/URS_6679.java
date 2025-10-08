package urgen.ur_96F1;

import com.tencent.unit_rc.BaseObjectDef;
import com.tencent.unit_rc.ur.FuncDeclare;
import com.tencent.unit_rc.ur.FuncDeclareKt;
import com.tencent.unit_rc.ur.p001static.ThreadUtilsJavaStatic;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007\u00a8\u0006\b"}, d2 = {"Lurgen/ur_96F1/URS_6679;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "runnable", "Loh5/f0;", "UR_CDB8", "<init>", "()V", "unit_rc_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes14.dex */
public final class URS_6679 {
    public static final URS_6679 INSTANCE = new URS_6679();

    private URS_6679() {
    }

    public static final void UR_CDB8(BaseObjectDef baseObjectDef) {
        ThreadUtilsJavaStatic.asyncRunDefault(FuncDeclareKt.INSTANCE.Void_Empty_FromObj((FuncDeclare) baseObjectDef));
    }
}
