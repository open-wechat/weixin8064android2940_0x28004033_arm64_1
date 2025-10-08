package urgen.ur_C563;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.unit_rc.BaseObjectDef;
import com.tencent.unit_rc.LibraryLoader;
import kotlin.Metadata;
import u01.c1;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\t\u0010\u0004\u001a\u00020\u0002H\u0087 J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0087 J\u001b\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0087 J%\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0087 J\u001b\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0087 J \u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 \u00a2\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0087 J \u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 \u00a2\u0006\u0004\b\u0016\u0010\u0013J\u001b\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0011\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 J\u0019\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0087 \u00a8\u0006\u001e"}, d2 = {"Lurgen/ur_C563/UR_C400;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "UR_FC0E", "", "ptr", "", "info", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "platformConfig", "", "UR_AE82", "UR_1A5B", "UR_1663", "UR_87F4", "UR_AAF1", "", "UR_349B", "(J)[Lcom/tencent/unit_rc/BaseObjectDef;", "module", "UR_9DE7", "UR_FD6F", "UR_F5FA", "Loh5/f0;", "UR_23A4", "isPositive", "UR_6C30", "<init>", "()V", "urgen_iam_common_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_C400 {
    public static final UR_C400 INSTANCE = new UR_C400();

    static {
        LibraryLoader.INSTANCE.load("aff_biz");
    }

    private UR_C400() {
    }

    public static final native boolean UR_1663(long ptr, byte[] info, BaseObjectDef listener);

    public static final native boolean UR_1A5B(long ptr, byte[] info);

    public static final native void UR_23A4(long j16);

    public static final native BaseObjectDef[] UR_349B(long ptr);

    public static final native void UR_6C30(long j16, boolean z16);

    public static final native boolean UR_87F4(long ptr, byte[] info);

    public static final native boolean UR_9DE7(long ptr, BaseObjectDef module);

    public static final native boolean UR_AAF1(long ptr, byte[] info);

    public static final native boolean UR_AE82(long ptr, byte[] info, BaseObjectDef listener, byte[] platformConfig);

    public static final BaseObjectDef UR_C() {
        return new c1();
    }

    public static final native boolean UR_F5FA(long ptr, BaseObjectDef module);

    public static final native BaseObjectDef UR_FC0E();

    public static final native BaseObjectDef[] UR_FD6F(long ptr);
}
