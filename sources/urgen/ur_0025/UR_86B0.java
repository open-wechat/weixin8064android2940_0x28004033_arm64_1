package urgen.ur_0025;

import b94.f;
import b94.g;
import b94.j;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\f\u0010\rJ \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J\u001a\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0007\u00a8\u0006\u000e"}, d2 = {"Lurgen/ur_0025/UR_86B0;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "obj", "", "type", "", "context", "Loh5/f0;", "URB_1434", "callback", "URB_F923", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_86B0 {
    public static final UR_86B0 INSTANCE = new UR_86B0();

    private UR_86B0() {
    }

    public static final void URB_1434(BaseObjectDef obj, int i16, byte[] context) {
        j jVar;
        o.g(obj, "obj");
        o.g(context, "context");
        j.f13471d.getClass();
        if (i16 == 1) {
            jVar = j.f13472e;
        } else {
            if (i16 != 2) {
                throw new IllegalArgumentException("Invalid AudioFocusType value: " + i16);
            }
            jVar = j.f13473f;
        }
        ((f) obj).s0(jVar, context);
    }

    public static final void URB_F923(BaseObjectDef obj, BaseObjectDef baseObjectDef) {
        o.g(obj, "obj");
        ((f) obj).Y0((g) baseObjectDef);
    }
}
