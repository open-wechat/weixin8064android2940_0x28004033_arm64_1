package urgen.ur_0025;

import b94.j0;
import b94.q0;
import b94.t;
import b94.t0;
import b94.u;
import b94.u0;
import b94.v0;
import b94.w;
import b94.y;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.unit_rc.BaseObjectDef;
import di5.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u001b\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001a\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0007J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0007J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0007J\u001a\u0010\u000e\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0007J\u001a\u0010\u000f\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0007J'\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00112\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0014\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0007\u00a8\u0006\u0017"}, d2 = {"Lurgen/ur_0025/UR_A47A;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "ptr", "callback", "Loh5/f0;", "UR_11CF", "obj", "URB_6B92", "URB_045B", "URB_2792", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "URB_ABD8", "URB_C36B", "bufferId", "", "URB_E704", "(Lcom/tencent/unit_rc/BaseObjectDef;J)[Lcom/tencent/unit_rc/BaseObjectDef;", "URB_11CF", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes15.dex */
public final class UR_A47A {
    public static final UR_A47A INSTANCE = new UR_A47A();

    private UR_A47A() {
    }

    public static final void URB_045B(BaseObjectDef obj) {
        o.g(obj, "obj");
        ((t) obj).stop();
    }

    public static final void URB_11CF(BaseObjectDef obj, BaseObjectDef baseObjectDef) {
        l q0Var;
        l lVar;
        o.g(obj, "obj");
        u0 u0Var = v0.f13516r;
        j0 j0Var = (j0) baseObjectDef;
        if (j0Var == null) {
            lVar = null;
        } else {
            if (!(j0Var instanceof v0) || (q0Var = ((v0) j0Var).f13521h) == null) {
                q0Var = new q0(j0Var);
            }
            lVar = q0Var;
        }
        ((t) obj).L(lVar);
    }

    public static final void URB_2792(BaseObjectDef obj) {
        o.g(obj, "obj");
        ((t) obj).prepare();
    }

    public static final void URB_6B92(BaseObjectDef obj, BaseObjectDef baseObjectDef) {
        t0 t0Var;
        o.g(obj, "obj");
        u0 u0Var = v0.f13516r;
        j0 j0Var = (j0) baseObjectDef;
        if (j0Var == null) {
            t0Var = null;
        } else {
            if (j0Var instanceof v0) {
            }
            t0Var = new t0(j0Var);
        }
        ((t) obj).j1(t0Var);
    }

    public static final void URB_ABD8(BaseObjectDef obj, BaseObjectDef baseObjectDef) {
        o.g(obj, "obj");
        ((t) obj).l0((y) baseObjectDef);
    }

    public static final void URB_C36B(BaseObjectDef obj, BaseObjectDef baseObjectDef) {
        o.g(obj, "obj");
        ((t) obj).p1((y) baseObjectDef);
    }

    public static final BaseObjectDef[] URB_E704(BaseObjectDef obj, long bufferId) {
        o.g(obj, "obj");
        u[] uVarArrV0 = ((t) obj).v0(bufferId);
        ArrayList arrayList = new ArrayList(uVarArrV0.length);
        for (u uVar : uVarArrV0) {
            arrayList.add(uVar);
        }
        return (BaseObjectDef[]) arrayList.toArray(new BaseObjectDef[0]);
    }

    public static final native void UR_11CF(long j16, BaseObjectDef baseObjectDef);

    public static final BaseObjectDef UR_C() {
        return new w();
    }
}
