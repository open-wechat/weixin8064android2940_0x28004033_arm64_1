package urgen.ur_C563;

import com.tencent.unit_rc.BaseObjectDef;
import com.tencent.unit_rc.LibraryLoader;
import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import u01.a0;
import u01.e0;
import u01.f0;
import u01.g0;
import u01.m;
import u01.w;
import u01.z;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u001b\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0011\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004H\u0087 J%\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0011\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0087 J$\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0007J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0002H\u0007\u00a8\u0006\u0016"}, d2 = {"Lurgen/ur_C563/UR_30EB;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "routerId", "handler", "Loh5/f0;", "UR_A00B", "target", "UR_9832", "", "ptr", "params", "callback", "UR_F12B", "UR_907B", "obj", "URB_F12B", "URB_907B", "<init>", "()V", "urgen_iam_common_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_30EB {
    public static final UR_30EB INSTANCE = new UR_30EB();

    static {
        LibraryLoader.INSTANCE.load("aff_biz");
    }

    private UR_30EB() {
    }

    public static final String URB_907B(BaseObjectDef obj) {
        o.g(obj, "obj");
        return ((e0) obj).i();
    }

    public static final void URB_F12B(BaseObjectDef obj, BaseObjectDef baseObjectDef, BaseObjectDef baseObjectDef2) {
        l wVar;
        l lVar;
        o.g(obj, "obj");
        z zVar = a0.f368705e;
        m mVar = (m) baseObjectDef2;
        if (mVar == null) {
            lVar = null;
        } else {
            if (!(mVar instanceof a0) || (wVar = ((a0) mVar).f368706d) == null) {
                wVar = new w(mVar);
            }
            lVar = wVar;
        }
        ((e0) obj).A0((g0) baseObjectDef, lVar);
    }

    public static final native String UR_907B(long ptr);

    public static final native void UR_9832(String str);

    public static final native void UR_A00B(String str, BaseObjectDef baseObjectDef);

    public static final BaseObjectDef UR_C() {
        return new f0();
    }

    public static final native void UR_F12B(long j16, BaseObjectDef baseObjectDef, BaseObjectDef baseObjectDef2);
}
