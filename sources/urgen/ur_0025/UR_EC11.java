package urgen.ur_0025;

import b94.a5;
import com.tencent.unit_rc.BaseObjectDef;
import gf5.yc0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oa.b;
import s.e;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0010\u0010\u0011J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007J%\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0007\u00a2\u0006\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0012"}, d2 = {"Lurgen/ur_0025/UR_EC11;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "obj", "", "requestId", "", b.SUCCESS, "", "tapeInfo", "Loh5/f0;", "URB_912D", "", "list", "URB_FF74", "(Lcom/tencent/unit_rc/BaseObjectDef;[[B)V", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_EC11 {
    public static final UR_EC11 INSTANCE = new UR_EC11();

    private UR_EC11() {
    }

    public static final void URB_912D(BaseObjectDef obj, long j16, boolean z16, byte[] tapeInfo) {
        o.g(obj, "obj");
        o.g(tapeInfo, "tapeInfo");
        e.a(obj);
        throw null;
    }

    public static final void URB_FF74(BaseObjectDef obj, byte[][] list) {
        o.g(obj, "obj");
        o.g(list, "list");
        int length = list.length;
        yc0[] yc0VarArr = new yc0[length];
        for (int i16 = 0; i16 < length; i16++) {
            yc0VarArr[i16] = new yc0();
        }
        a5.c(list, yc0VarArr);
        e.a(obj);
        throw null;
    }
}
