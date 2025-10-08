package urgen.ur_2BA9;

import com.tencent.unit_rc.BaseObjectDef;
import do5.y;
import gf5.ad0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s.e;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\n\u0010\u000bJ%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007\u00a2\u0006\u0004\b\b\u0010\t\u00a8\u0006\f"}, d2 = {"Lurgen/ur_2BA9/UR_332D;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "obj", "", "", "list", "Loh5/f0;", "URB_A008", "(Lcom/tencent/unit_rc/BaseObjectDef;[[B)V", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_332D {
    public static final UR_332D INSTANCE = new UR_332D();

    private UR_332D() {
    }

    public static final void URB_A008(BaseObjectDef obj, byte[][] list) {
        o.g(obj, "obj");
        o.g(list, "list");
        int length = list.length;
        ad0[] ad0VarArr = new ad0[length];
        for (int i16 = 0; i16 < length; i16++) {
            ad0VarArr[i16] = new ad0();
        }
        y.c(list, ad0VarArr);
        e.a(obj);
        throw null;
    }
}
