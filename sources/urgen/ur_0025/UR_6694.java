package urgen.ur_0025;

import b94.e2;
import b94.f2;
import b94.g2;
import b94.i2;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u001b\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u001b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u001b\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0013\u001a\u00020\u0002H\u0007J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0007J\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0007J\u001a\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0007J\u001a\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0007J\u001a\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0007J\u001a\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0007\u00a8\u0006\u001d"}, d2 = {"Lurgen/ur_0025/UR_6694;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "ptr", "UR_EDB6", "", "taskId", "UR_2B77", "UR_C464", "task", "", "UR_ABE6", "UR_BB83", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "UR_5E17", "UR_0857", "obj", "URB_EDB6", "URB_2B77", "URB_C464", "URB_ABE6", "URB_BB83", "URB_5E17", "URB_0857", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes15.dex */
public final class UR_6694 {
    public static final UR_6694 INSTANCE = new UR_6694();

    private UR_6694() {
    }

    public static final void URB_0857(BaseObjectDef obj, BaseObjectDef baseObjectDef) {
        o.g(obj, "obj");
        ((f2) obj).f1((i2) baseObjectDef);
    }

    public static final BaseObjectDef URB_2B77(BaseObjectDef obj, String taskId) {
        o.g(obj, "obj");
        o.g(taskId, "taskId");
        return ((f2) obj).u(taskId);
    }

    public static final void URB_5E17(BaseObjectDef obj, BaseObjectDef baseObjectDef) {
        o.g(obj, "obj");
        ((f2) obj).W((i2) baseObjectDef);
    }

    public static final boolean URB_ABE6(BaseObjectDef obj, BaseObjectDef task) {
        o.g(obj, "obj");
        return ((f2) obj).m0((e2) task);
    }

    public static final boolean URB_BB83(BaseObjectDef obj, BaseObjectDef task) {
        o.g(obj, "obj");
        return ((f2) obj).V0((e2) task);
    }

    public static final BaseObjectDef URB_C464(BaseObjectDef obj, String taskId) {
        o.g(obj, "obj");
        o.g(taskId, "taskId");
        return ((f2) obj).z0(taskId);
    }

    public static final BaseObjectDef URB_EDB6(BaseObjectDef obj) {
        o.g(obj, "obj");
        return ((f2) obj).h0();
    }

    public static final native void UR_0857(long j16, BaseObjectDef baseObjectDef);

    public static final native BaseObjectDef UR_2B77(long ptr, String taskId);

    public static final native void UR_5E17(long j16, BaseObjectDef baseObjectDef);

    public static final native boolean UR_ABE6(long ptr, BaseObjectDef task);

    public static final native boolean UR_BB83(long ptr, BaseObjectDef task);

    public static final BaseObjectDef UR_C() {
        return new g2();
    }

    public static final native BaseObjectDef UR_C464(long ptr, String taskId);

    public static final native BaseObjectDef UR_EDB6(long ptr);
}
