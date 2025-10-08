package urgen.ur_0025;

import a84.c;
import b94.u2;
import b94.x2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.unit_rc.BaseObjectDef;
import gf5.bd0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rd5.t0;
import z74.g0;
import z74.h0;
import z74.i0;
import z74.k0;
import z74.l0;
import z74.m0;
import z74.n0;
import z74.o0;
import z74.p0;
import z74.q0;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b+\u0010,J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0007J\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0007J\u0018\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u001a\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0007J\u001a\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0007J\u0018\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u000eH\u0007J \u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0007J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J@\u0010%\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u001bH\u0007J\u0018\u0010(\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&H\u0007J\u0010\u0010)\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010*\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u0002H\u0007\u00a8\u0006-"}, d2 = {"Lurgen/ur_0025/UR_9234;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "obj", "", "item", "Loh5/f0;", "URB_709D", "URB_045B", "URB_2D39", "URB_39F9", "", "position", "URB_4076", "", TPReportKeys.Common.COMMON_MEDIA_RATE, "URB_A1B1", "URB_8BCC", "URB_9296", "URB_413F", "client", "URB_907D", "URB_1F77", "volume", "URB_C04E", "", "enable", "", "mode", "URB_46C7", "URB_3D7F", "buffer", "hasMore", "streamType", "sampleRate", "sampleFormat", "channelCount", "URB_71AA", "", "surfaceId", "URB_29F7", "URB_C706", "URB_1B06", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_9234 {
    public static final UR_9234 INSTANCE = new UR_9234();

    private UR_9234() {
    }

    public static final void URB_045B(BaseObjectDef obj) {
        o.g(obj, "obj");
        q0 q0Var = (q0) ((u2) obj);
        ((t0) t0.f344539d).h(new o0(q0Var), q0Var.f442528s);
    }

    public static final boolean URB_1B06(BaseObjectDef obj) {
        o.g(obj, "obj");
        return false;
    }

    public static final void URB_1F77(BaseObjectDef obj, BaseObjectDef baseObjectDef) {
        o.g(obj, "obj");
        ((q0) ((u2) obj)).m1((x2) baseObjectDef);
    }

    public static final void URB_29F7(BaseObjectDef obj, String surfaceId) {
        o.g(obj, "obj");
        o.g(surfaceId, "surfaceId");
    }

    public static final void URB_2D39(BaseObjectDef obj) {
        o.g(obj, "obj");
        q0 q0Var = (q0) ((u2) obj);
        ((t0) t0.f344539d).h(new k0(q0Var), q0Var.f442528s);
    }

    public static final void URB_39F9(BaseObjectDef obj) {
        o.g(obj, "obj");
        q0 q0Var = (q0) ((u2) obj);
        ((t0) t0.f344539d).h(new h0(q0Var), q0Var.f442528s);
    }

    public static final byte[] URB_3D7F(BaseObjectDef obj) {
        o.g(obj, "obj");
        return null;
    }

    public static final void URB_4076(BaseObjectDef obj, long j16) {
        o.g(obj, "obj");
        q0 q0Var = (q0) ((u2) obj);
        ((t0) t0.f344539d).h(new l0(q0Var, j16), q0Var.f442528s);
    }

    public static final void URB_413F(BaseObjectDef obj) {
        o.g(obj, "obj");
        q0 q0Var = (q0) ((u2) obj);
        m2.j(q0Var.f442529t, "stopLastPlayerCore", null);
        ((t0) t0.f344539d).h(new p0(q0Var), q0Var.f442528s);
    }

    public static final void URB_46C7(BaseObjectDef obj, boolean z16, int i16) {
        o.g(obj, "obj");
    }

    public static final void URB_709D(BaseObjectDef obj, byte[] item) {
        o.g(obj, "obj");
        o.g(item, "item");
        q0 q0Var = (q0) ((u2) obj);
        m2.j(q0Var.f442529t, "Ting-Trace player [" + q0Var.j0() + "] start play before execute", null);
        ((t0) t0.f344539d).h(new i0(q0Var, item), q0Var.f442528s);
    }

    public static final void URB_71AA(BaseObjectDef obj, byte[] buffer, boolean z16, int i16, int i17, int i18, int i19) {
        o.g(obj, "obj");
        o.g(buffer, "buffer");
        c cVar = ((q0) ((u2) obj)).f442518f;
        if (cVar != null) {
            cVar.l(buffer, z16, i16, i17, i18, i19);
        }
    }

    public static final void URB_8BCC(BaseObjectDef obj, byte[] item) {
        o.g(obj, "obj");
        o.g(item, "item");
        m2.j(((q0) ((u2) obj)).f442529t, "update PlayItem : item", null);
    }

    public static final void URB_907D(BaseObjectDef obj, BaseObjectDef baseObjectDef) {
        o.g(obj, "obj");
        ((q0) ((u2) obj)).w0((x2) baseObjectDef);
    }

    public static final void URB_9296(BaseObjectDef obj) {
        o.g(obj, "obj");
        q0 q0Var = (q0) ((u2) obj);
        m2.j(q0Var.f442529t, "holdLastPlayerCore", null);
        ((t0) t0.f344539d).h(new g0(q0Var), q0Var.f442528s);
    }

    public static final void URB_A1B1(BaseObjectDef obj, float f16) {
        o.g(obj, "obj");
        q0 q0Var = (q0) ((u2) obj);
        ((t0) t0.f344539d).h(new m0(q0Var, f16), q0Var.f442528s);
    }

    public static final void URB_C04E(BaseObjectDef obj, float f16) {
        o.g(obj, "obj");
        q0 q0Var = (q0) ((u2) obj);
        ((t0) t0.f344539d).h(new n0(q0Var, f16), q0Var.f442528s);
    }

    public static final byte[] URB_C706(BaseObjectDef obj) {
        o.g(obj, "obj");
        byte[] byteArray = new bd0().toByteArray();
        o.d(byteArray);
        return byteArray;
    }
}
