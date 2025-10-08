package urgen.ur_0025;

import com.tencent.unit_rc.BaseObjectDef;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import gf5.yb0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s.e;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0007J\"\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007\u00a8\u0006\u0012"}, d2 = {"Lurgen/ur_0025/UR_A060;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "obj", "", "URB_1CBE", "Loh5/f0;", "URB_D0D6", "", "loadingStatus", "URB_FEF6", "", StateEvent.ProcessResult.SUCCEED, "", "context", "URB_A9D4", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class UR_A060 {
    public static final UR_A060 INSTANCE = new UR_A060();

    private UR_A060() {
    }

    public static final String URB_1CBE(BaseObjectDef obj) {
        o.g(obj, "obj");
        e.a(obj);
        throw null;
    }

    public static final void URB_A9D4(BaseObjectDef obj, boolean z16, byte[] bArr) {
        o.g(obj, "obj");
        if (bArr != null) {
        }
        e.a(obj);
        throw null;
    }

    public static final void URB_D0D6(BaseObjectDef obj) {
        o.g(obj, "obj");
        e.a(obj);
        throw null;
    }

    public static final void URB_FEF6(BaseObjectDef obj, int i16) {
        o.g(obj, "obj");
        yb0 yb0Var = i16 != 0 ? i16 != 1 ? i16 != 2 ? i16 != 3 ? null : yb0.TingMusicSquareLoadingStatus_Error : yb0.TingMusicSquareLoadingStatus_LoadingMorePage : yb0.TingMusicSquareLoadingStatus_LoadingFirstPage : yb0.TingMusicSquareLoadingStatus_Idle;
        e.a(obj);
        o.d(yb0Var);
        throw null;
    }
}
