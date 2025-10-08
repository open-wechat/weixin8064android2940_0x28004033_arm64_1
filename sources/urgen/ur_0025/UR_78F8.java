package urgen.ur_0025;

import b94.o3;
import b94.q3;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rd5.t0;
import z74.a1;
import z74.s0;
import z74.u0;
import z74.w0;
import z74.y0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0007J0\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\rH\u0007J \u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0007J\u001a\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002H\u0007\u00a8\u0006\u001c"}, d2 = {"Lurgen/ur_0025/UR_78F8;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "obj", "Loh5/f0;", "URB_6B92", "URB_045B", "URB_2D39", "URB_39F9", "URB_EE29", "", "volume", "URB_C04E", "", "streamType", "sampleRate", "sampleFormat", "channelCount", "URB_6359", "", "buffer", "", "hasMore", "URB_14E5", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "URB_6CFD", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public final class UR_78F8 {
    public static final UR_78F8 INSTANCE = new UR_78F8();

    private UR_78F8() {
    }

    public static final void URB_045B(BaseObjectDef obj) {
        o.g(obj, "obj");
        a1 a1Var = (a1) ((o3) obj);
        synchronized (a1Var) {
            if (a1Var.A) {
                a1Var.A = false;
                m2.j(a1Var.f442413z, "stop called", null);
                a1Var.j0();
            }
        }
    }

    public static final void URB_14E5(BaseObjectDef obj, byte[] buffer, boolean z16) {
        o.g(obj, "obj");
        o.g(buffer, "buffer");
        ((t0) t0.f344539d).g(new s0((a1) ((o3) obj), buffer, z16));
    }

    public static final void URB_2D39(BaseObjectDef obj) {
        o.g(obj, "obj");
        ((t0) t0.f344539d).g(new w0((a1) ((o3) obj)));
    }

    public static final void URB_39F9(BaseObjectDef obj) {
        o.g(obj, "obj");
        ((t0) t0.f344539d).g(new u0((a1) ((o3) obj)));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void URB_6359(com.tencent.unit_rc.BaseObjectDef r11, int r12, int r13, int r14, int r15) throws java.lang.UnsupportedOperationException {
        /*
            Method dump skipped, instructions count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: urgen.ur_0025.UR_78F8.URB_6359(com.tencent.unit_rc.BaseObjectDef, int, int, int, int):void");
    }

    public static final void URB_6B92(BaseObjectDef obj) {
        o.g(obj, "obj");
        a1 a1Var = (a1) ((o3) obj);
        synchronized (a1Var) {
            if (!a1Var.A) {
                a1Var.A = true;
                ((t0) t0.f344539d).g(new y0(a1Var));
            }
        }
    }

    public static final void URB_6CFD(BaseObjectDef obj, BaseObjectDef baseObjectDef) {
        o.g(obj, "obj");
        ((a1) ((o3) obj)).f442408u = (q3) baseObjectDef;
    }

    public static final void URB_C04E(BaseObjectDef obj, float f16) {
        o.g(obj, "obj");
    }

    public static final void URB_EE29(BaseObjectDef obj) {
        o.g(obj, "obj");
    }
}
