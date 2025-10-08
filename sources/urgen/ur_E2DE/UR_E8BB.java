package urgen.ur_E2DE;

import com.tencent.unit_rc.BaseObjectDef;
import et1.i0;
import et1.j0;
import et1.r;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001d\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0007\u00a2\u0006\u0002\u0010\u0007J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0007\u00a2\u0006\u0002\u0010\nJ\u001b\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0007\u00a2\u0006\u0002\u0010\nJ\u001e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\r\u001a\u00020\u000eH\u0087 \u00a2\u0006\u0002\u0010\u000fJ\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\u0006\u0010\r\u001a\u00020\u000eH\u0087 \u00a2\u0006\u0002\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0005H\u0007J\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\u0006\u0010\r\u001a\u00020\u000eH\u0087 \u00a2\u0006\u0002\u0010\u0011\u00a8\u0006\u0014"}, d2 = {"Lurgen/ur_E2DE/UR_E8BB;", "", "()V", "URB_2D11", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "obj", "(Lcom/tencent/unit_rc/BaseObjectDef;)[Lcom/tencent/unit_rc/BaseObjectDef;", "URB_B227", "", "(Lcom/tencent/unit_rc/BaseObjectDef;)[Ljava/lang/String;", "URB_D878", "UR_2D11", "ptr", "", "(J)[Lcom/tencent/unit_rc/BaseObjectDef;", "UR_B227", "(J)[Ljava/lang/String;", "UR_C", "UR_D878", "urgen_iam_feat_ecs_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class UR_E8BB {
    public static final UR_E8BB INSTANCE = new UR_E8BB();

    private UR_E8BB() {
    }

    public static final BaseObjectDef[] URB_2D11(BaseObjectDef obj) {
        o.g(obj, "obj");
        r[] rVarArrD1 = ((i0) obj).d1();
        ArrayList arrayList = new ArrayList(rVarArrD1.length);
        for (r rVar : rVarArrD1) {
            arrayList.add(rVar);
        }
        return (BaseObjectDef[]) arrayList.toArray(new BaseObjectDef[0]);
    }

    public static final String[] URB_B227(BaseObjectDef obj) {
        o.g(obj, "obj");
        return ((i0) obj).M();
    }

    public static final String[] URB_D878(BaseObjectDef obj) {
        o.g(obj, "obj");
        return ((i0) obj).M0();
    }

    public static final native BaseObjectDef[] UR_2D11(long ptr);

    public static final native String[] UR_B227(long ptr);

    public static final BaseObjectDef UR_C() {
        return new j0();
    }

    public static final native String[] UR_D878(long ptr);
}
