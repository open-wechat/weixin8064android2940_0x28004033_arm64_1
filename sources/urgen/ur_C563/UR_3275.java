package urgen.ur_C563;

import com.tencent.unit_rc.BaseObjectDef;
import com.tencent.unit_rc.LibraryLoader;
import kotlin.Metadata;
import u01.c;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\t\u0010\u0004\u001a\u00020\u0002H\u0087 J\u0019\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u0019\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u0011\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 J\u0011\u0010\r\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 J\u0011\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 \u00a8\u0006\u0011"}, d2 = {"Lurgen/ur_C563/UR_3275;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "UR_FC0E", "", "ptr", "", "uin", "Loh5/f0;", "UR_52DA", "UR_7942", "UR_59BF", "UR_044C", "UR_D5B6", "<init>", "()V", "urgen_iam_common_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public final class UR_3275 {
    public static final UR_3275 INSTANCE = new UR_3275();

    static {
        LibraryLoader.INSTANCE.load("aff_biz");
    }

    private UR_3275() {
    }

    public static final native void UR_044C(long j16);

    public static final native void UR_52DA(long j16, int i16);

    public static final native void UR_59BF(long j16);

    public static final native void UR_7942(long j16, int i16);

    public static final BaseObjectDef UR_C() {
        return new c();
    }

    public static final native void UR_D5B6(long j16);

    public static final native BaseObjectDef UR_FC0E();
}
