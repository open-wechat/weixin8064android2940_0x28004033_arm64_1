package urgen.ur_0025;

import b94.a5;
import b94.x0;
import b94.y0;
import b94.z0;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.unit_rc.BaseObjectDef;
import gf5.pb0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u001b\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0019\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0087 J\u001a\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0007J\u0018\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0007\u00a8\u0006\u0012"}, d2 = {"Lurgen/ur_0025/UR_CF17;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "ptr", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "UR_5356", "", "position", "", "UR_197D", "obj", "URB_5356", "URB_197D", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_CF17 {
    public static final UR_CF17 INSTANCE = new UR_CF17();

    private UR_CF17() {
    }

    public static final byte[] URB_197D(BaseObjectDef obj, double position) {
        o.g(obj, "obj");
        byte[] byteArray = ((pb0) a5.d(UR_197D(((y0) ((x0) obj)).getCppPointer(), position), new pb0())).toByteArray();
        o.d(byteArray);
        return byteArray;
    }

    public static final void URB_5356(BaseObjectDef obj, BaseObjectDef baseObjectDef) {
        o.g(obj, "obj");
        ((y0) ((x0) obj)).g0((z0) baseObjectDef);
    }

    public static final native byte[] UR_197D(long ptr, double position);

    public static final native void UR_5356(long j16, BaseObjectDef baseObjectDef);

    public static final BaseObjectDef UR_C() {
        return new y0();
    }
}
