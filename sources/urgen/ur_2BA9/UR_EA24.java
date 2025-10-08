package urgen.ur_2BA9;

import com.tencent.unit_rc.BaseObjectDef;
import do5.q;
import do5.r;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0003\u001a\u00020\u0002H\u0007J)\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0006H\u0087 J)\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0087 J(\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0006H\u0007J(\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0007\u00a8\u0006\u0016"}, d2 = {"Lurgen/ur_2BA9/UR_EA24;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "ptr", "", "context", "", "event", "msg", "Loh5/f0;", "UR_4D3C", "position", "displayTimeMs", "duration", "UR_8654", "obj", "URB_4D3C", "URB_8654", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes15.dex */
public final class UR_EA24 {
    public static final UR_EA24 INSTANCE = new UR_EA24();

    private UR_EA24() {
    }

    public static final void URB_4D3C(BaseObjectDef obj, byte[] context, int i16, byte[] msg) {
        o.g(obj, "obj");
        o.g(context, "context");
        o.g(msg, "msg");
        ((q) obj).e(context, i16, msg);
    }

    public static final void URB_8654(BaseObjectDef obj, long j16, long j17, long j18) {
        o.g(obj, "obj");
        ((q) obj).m(j16, j17, j18);
    }

    public static final native void UR_4D3C(long j16, byte[] bArr, int i16, byte[] bArr2);

    public static final native void UR_8654(long j16, long j17, long j18, long j19);

    public static final BaseObjectDef UR_C() {
        return new r();
    }
}
