package urgen.ur_C563;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.unit_rc.BaseObjectDef;
import com.tencent.unit_rc.LibraryLoader;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0087 J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a8\u0006\t"}, d2 = {"Lurgen/ur_C563/UR_A3B7;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "UR_5356", "UR_5240", "<init>", "()V", "urgen_iam_common_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_A3B7 {
    public static final UR_A3B7 INSTANCE = new UR_A3B7();

    static {
        LibraryLoader.INSTANCE.load("aff_biz");
    }

    private UR_A3B7() {
    }

    public static final native BaseObjectDef UR_5240();

    public static final native void UR_5356(BaseObjectDef baseObjectDef);
}
