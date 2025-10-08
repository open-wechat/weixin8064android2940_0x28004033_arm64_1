package urgen.ur_0025;

import b94.a5;
import com.tencent.unit_rc.BaseObjectDef;
import gf5.ux;
import gf5.yc0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s.e;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0012\u0010\u0013J5\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0007\u00a2\u0006\u0004\b\f\u0010\rJC\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0007\u00a2\u0006\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0014"}, d2 = {"Lurgen/ur_0025/UR_7109;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "obj", "", "", "items", "", "errMsg", "", "taskId", "Loh5/f0;", "URB_9632", "(Lcom/tencent/unit_rc/BaseObjectDef;[[BLjava/lang/String;I)V", "listenIds", "commentInfo", "URB_D43B", "(Lcom/tencent/unit_rc/BaseObjectDef;[Ljava/lang/String;[[BLjava/lang/String;I)V", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_7109 {
    public static final UR_7109 INSTANCE = new UR_7109();

    private UR_7109() {
    }

    public static final void URB_9632(BaseObjectDef obj, byte[][] items, String errMsg, int taskId) {
        o.g(obj, "obj");
        o.g(items, "items");
        o.g(errMsg, "errMsg");
        int length = items.length;
        yc0[] yc0VarArr = new yc0[length];
        for (int i16 = 0; i16 < length; i16++) {
            yc0VarArr[i16] = new yc0();
        }
        a5.c(items, yc0VarArr);
        e.a(obj);
        throw null;
    }

    public static final void URB_D43B(BaseObjectDef obj, String[] listenIds, byte[][] commentInfo, String errMsg, int taskId) {
        o.g(obj, "obj");
        o.g(listenIds, "listenIds");
        o.g(commentInfo, "commentInfo");
        o.g(errMsg, "errMsg");
        int length = commentInfo.length;
        ux[] uxVarArr = new ux[length];
        for (int i16 = 0; i16 < length; i16++) {
            uxVarArr[i16] = new ux();
        }
        a5.c(commentInfo, uxVarArr);
        e.a(obj);
        throw null;
    }
}
