package urgen.ur_E2DE;

import com.tencent.unit_rc.BaseObjectDef;
import di5.l;
import et1.b0;
import et1.f0;
import et1.h0;
import et1.i;
import et1.p;
import et1.r;
import gf5.g6;
import gf5.x5;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\"\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0007J4\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0007J,\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0007\u00a8\u0006\u0012"}, d2 = {"Lurgen/ur_E2DE/UR_0C38;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "obj", "", "URB_4297", "", "jumpInfo", "context", "", "URB_52B5", "preloadConfig", "callback", "Loh5/f0;", "URB_9B49", "URB_F12B", "<init>", "()V", "urgen_iam_feat_ecs_core_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_0C38 {
    public static final UR_0C38 INSTANCE = new UR_0C38();

    private UR_0C38() {
    }

    public static final String URB_4297(BaseObjectDef obj) {
        o.g(obj, "obj");
        return ((r) obj).name();
    }

    public static final boolean URB_52B5(BaseObjectDef obj, byte[] jumpInfo, BaseObjectDef context) {
        o.g(obj, "obj");
        o.g(jumpInfo, "jumpInfo");
        return ((r) obj).y((x5) i.a(jumpInfo, new x5()), (p) context);
    }

    public static final void URB_9B49(BaseObjectDef obj, byte[] jumpInfo, BaseObjectDef baseObjectDef, byte[] preloadConfig, BaseObjectDef baseObjectDef2) {
        l f0Var;
        l lVar;
        o.g(obj, "obj");
        o.g(jumpInfo, "jumpInfo");
        o.g(preloadConfig, "preloadConfig");
        x5 x5Var = (x5) i.a(jumpInfo, new x5());
        g6 g6Var = (g6) i.a(preloadConfig, new g6());
        int i16 = h0.f223818g;
        b0 b0Var = (b0) baseObjectDef2;
        if (b0Var == null) {
            lVar = null;
        } else {
            if (!(b0Var instanceof h0) || (f0Var = ((h0) b0Var).f223820e) == null) {
                f0Var = new f0(b0Var);
            }
            lVar = f0Var;
        }
        ((r) obj).W0(x5Var, (p) baseObjectDef, g6Var, lVar);
    }

    public static final void URB_F12B(BaseObjectDef obj, byte[] jumpInfo, BaseObjectDef baseObjectDef, BaseObjectDef baseObjectDef2) {
        l f0Var;
        l lVar;
        o.g(obj, "obj");
        o.g(jumpInfo, "jumpInfo");
        x5 x5Var = (x5) i.a(jumpInfo, new x5());
        int i16 = h0.f223818g;
        b0 b0Var = (b0) baseObjectDef2;
        if (b0Var == null) {
            lVar = null;
        } else {
            if (!(b0Var instanceof h0) || (f0Var = ((h0) b0Var).f223820e) == null) {
                f0Var = new f0(b0Var);
            }
            lVar = f0Var;
        }
        ((r) obj).i1(x5Var, (p) baseObjectDef, lVar);
    }
}
