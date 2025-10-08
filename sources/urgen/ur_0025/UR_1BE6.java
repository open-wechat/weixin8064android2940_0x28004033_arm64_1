package urgen.ur_0025;

import b94.d1;
import b94.f1;
import b94.j0;
import b94.l2;
import b94.m2;
import b94.v0;
import b94.w4;
import b94.y4;
import bv4.n0;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.unit_rc.BaseObjectDef;
import di5.a;
import f74.k8;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.n;
import p74.c;
import vj.i9;
import vt.b;
import wt.a0;
import wt.z;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u001a\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0007J\u001a\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0007J\u001a\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0007J\u001a\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0007\u00a8\u0006\u000f"}, d2 = {"Lurgen/ur_0025/UR_1BE6;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "obj", "", "URB_EF3F", "callback", "Loh5/f0;", "URB_4181", "URB_660A", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "URB_ABD8", "URB_C36B", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_1BE6 {
    public static final UR_1BE6 INSTANCE = new UR_1BE6();

    private UR_1BE6() {
    }

    public static final void URB_4181(BaseObjectDef obj, BaseObjectDef baseObjectDef) {
        o.g(obj, "obj");
        v0.f13516r.b((j0) baseObjectDef);
        a0 a0VarFa = ((b) ((z) n0.c(z.class))).fa();
        if (a0VarFa != null) {
            a0.r0(a0VarFa, 0, null, 3, null);
        }
    }

    public static final void URB_660A(BaseObjectDef obj, BaseObjectDef baseObjectDef) {
        o.g(obj, "obj");
        a aVarB = v0.f13516r.b((j0) baseObjectDef);
        if (aVarB != null) {
            aVarB.invoke();
        }
    }

    public static final void URB_ABD8(BaseObjectDef obj, BaseObjectDef baseObjectDef) {
        o.g(obj, "obj");
        ((c) ((f1) obj)).f325663d.add((d1) baseObjectDef);
    }

    public static final void URB_C36B(BaseObjectDef obj, BaseObjectDef baseObjectDef) {
        o.g(obj, "obj");
        ((c) ((f1) obj)).f325663d.remove((d1) baseObjectDef);
    }

    public static final boolean URB_EF3F(BaseObjectDef obj) {
        w4 w4Var;
        l2 l2Var;
        o.g(obj, "obj");
        i9 i9Var = (i9) n0.c(i9.class);
        if (i9Var == null || (w4Var = (w4) ((n) ((k8) i9Var).f226805n).getValue()) == null || (l2Var = (l2) UR_B9B9.UR_7F97(((y4) w4Var).getCppPointer())) == null) {
            return false;
        }
        return UR_04B4.UR_9639(((m2) l2Var).getCppPointer());
    }
}
