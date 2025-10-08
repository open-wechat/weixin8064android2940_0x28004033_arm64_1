package urgen.ur_0025;

import ah0.v;
import b94.a5;
import bi1.q0;
import bi1.r0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObjectDef;
import f44.b;
import f44.e;
import f44.j;
import gf5.qc0;
import gf5.u20;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import zh1.q;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\r\u0010\u000eJ \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J\u0018\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u001a\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007\u00a8\u0006\u000f"}, d2 = {"Lurgen/ur_0025/UR_2653;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "obj", "", "type", "", "item", "Loh5/f0;", "URB_D89F", "URB_C68F", "URB_4E20", "URB_26B5", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_2653 {
    public static final UR_2653 INSTANCE = new UR_2653();

    private UR_2653() {
    }

    public static final void URB_26B5(BaseObjectDef obj) {
        o.g(obj, "obj");
        m2.j("MicroMsg.AudioPanelTaskBarController", "onCenterListenSyncItemClear", null);
        q qVar = r0.f16287f;
        if (qVar != null) {
            j jVar = ((b) qVar).f225872a;
            jVar.getClass();
            v.V(new e(jVar));
        }
    }

    public static final void URB_4E20(BaseObjectDef obj, byte[] bArr) {
        o.g(obj, "obj");
        qc0 qc0Var = bArr != null ? (qc0) a5.b(bArr, new qc0()) : null;
        u20 u20Var = qc0Var != null ? qc0Var.f243668f[1] ? qc0Var.f243666d : new u20() : null;
        StringBuilder sb6 = new StringBuilder("onCenterListenSyncItemUpdate, item:");
        String str = "";
        sb6.append(u20Var != null ? u20Var.f244850p[1] ? u20Var.f244841d : "" : null);
        sb6.append(", title:");
        sb6.append(u20Var != null ? u20Var.getTitle() : null);
        sb6.append(", type:");
        sb6.append(u20Var != null ? Integer.valueOf(u20Var.f244842e) : null);
        sb6.append(", id:");
        if (u20Var == null) {
            str = null;
        } else if (u20Var.f244850p[1]) {
            str = u20Var.f244841d;
        }
        sb6.append(str);
        m2.j("MicroMsg.AudioPanelTaskBarController", sb6.toString(), null);
        r0 r0Var = r0.f16282a;
        v.V(new q0(qc0Var));
    }

    public static final void URB_C68F(BaseObjectDef obj, int i16) {
        o.g(obj, "obj");
    }

    public static final void URB_D89F(BaseObjectDef obj, int i16, byte[] item) {
        o.g(obj, "obj");
        o.g(item, "item");
    }
}
