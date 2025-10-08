package urgen.ur_C563;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.unit_rc.BaseObjectDef;
import com.tencent.unit_rc.LibraryLoader;
import kotlin.Metadata;
import u01.b1;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u001b\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0013\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u001b\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0087 \u00a8\u0006\u0013"}, d2 = {"Lurgen/ur_C563/UR_8677;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "ptr", "UR_5240", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "UR_5356", "", "UR_0234", "", "UR_5416", "UR_177B", "audioSessionConfig", "UR_EDA2", "<init>", "()V", "urgen_iam_common_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_8677 {
    public static final UR_8677 INSTANCE = new UR_8677();

    static {
        LibraryLoader.INSTANCE.load("aff_biz");
    }

    private UR_8677() {
    }

    public static final native byte[] UR_0234(long ptr);

    public static final native byte[] UR_177B(long ptr);

    public static final native BaseObjectDef UR_5240(long ptr);

    public static final native void UR_5356(long j16, BaseObjectDef baseObjectDef);

    public static final native String UR_5416(long ptr);

    public static final BaseObjectDef UR_C() {
        return new b1();
    }

    public static final native void UR_EDA2(long j16, byte[] bArr);
}
