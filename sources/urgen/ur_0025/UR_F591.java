package urgen.ur_0025;

import b94.q1;
import b94.r1;
import b94.t2;
import com.tencent.unit_rc.BaseObjectDef;
import gf5.bc0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0011\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0019\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006H\u0087 J\u0011\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0019\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000bH\u0087 J\u0011\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0019\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0006H\u0087 J\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0002H\u0007J\u0018\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0006H\u0007J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0002H\u0007J\u0018\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000bH\u0007J\u0010\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0002H\u0007J\u0018\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0006H\u0007\u00a8\u0006\u001b"}, d2 = {"Lurgen/ur_0025/UR_F591;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "ptr", "", "UR_D5ED", "appId", "Loh5/f0;", "UR_2E33", "", "UR_030E", "appName", "UR_18DB", "UR_4AB1", "playTaskType", "UR_633D", "obj", "URB_D5ED", "URB_2E33", "URB_030E", "URB_18DB", "URB_4AB1", "URB_633D", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_F591 {
    public static final UR_F591 INSTANCE = new UR_F591();

    private UR_F591() {
    }

    public static final String URB_030E(BaseObjectDef obj) {
        o.g(obj, "obj");
        return ((q1) obj).c0();
    }

    public static final void URB_18DB(BaseObjectDef obj, String appName) {
        o.g(obj, "obj");
        o.g(appName, "appName");
        ((q1) obj).a1(appName);
    }

    public static final void URB_2E33(BaseObjectDef obj, int i16) {
        o.g(obj, "obj");
        bc0 bc0VarA = bc0.a(i16);
        o.d(bc0VarA);
        ((q1) obj).q(bc0VarA);
    }

    public static final int URB_4AB1(BaseObjectDef obj) {
        o.g(obj, "obj");
        return ((q1) obj).V().f13511d;
    }

    public static final void URB_633D(BaseObjectDef obj, int i16) {
        o.g(obj, "obj");
        ((q1) obj).J0(t2.f13503e.a(i16));
    }

    public static final int URB_D5ED(BaseObjectDef obj) {
        o.g(obj, "obj");
        return ((q1) obj).getAppId().f238585d;
    }

    public static final native String UR_030E(long ptr);

    public static final native void UR_18DB(long j16, String str);

    public static final native void UR_2E33(long j16, int i16);

    public static final native int UR_4AB1(long ptr);

    public static final native void UR_633D(long j16, int i16);

    public static final BaseObjectDef UR_C() {
        return new r1();
    }

    public static final native int UR_D5ED(long ptr);
}
