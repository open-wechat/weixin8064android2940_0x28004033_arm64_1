package urgen.ur_2BA9;

import ah0.v;
import bi1.s;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObjectDef;
import do5.t;
import do5.x;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u000b\u0010\fJ(\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007\u00a8\u0006\r"}, d2 = {"Lurgen/ur_2BA9/UR_27D0;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "obj", "", "type", "", "minLater", "startTimeMs", "Loh5/f0;", "URB_1DB1", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class UR_27D0 {
    public static final UR_27D0 INSTANCE = new UR_27D0();

    private UR_27D0() {
    }

    public static final void URB_1DB1(BaseObjectDef obj, int i16, long j16, long j17) {
        o.g(obj, "obj");
        t.f215197d.a(i16);
        m2.j("MicroMsg.AudioPanelFloatBallHelper", "onShutdown startTimeMs: " + j17 + ", minLater: " + j16, null);
        v.V(new s(((bi1.t) ((x) obj)).f16299d));
    }
}
