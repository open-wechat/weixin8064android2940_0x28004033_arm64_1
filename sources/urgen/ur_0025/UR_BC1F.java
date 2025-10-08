package urgen.ur_0025;

import b94.s;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0087 J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0011\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0087 J\u001b\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0019\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\rH\u0087 J\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0087 J\u0011\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0087 \u00a8\u0006\u0017"}, d2 = {"Lurgen/ur_0025/UR_BC1F;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "UR_1332", "UR_8AEC", "", "item", "", "UR_0819", "", "ptr", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "UR_ABD8", "UR_C36B", "shouldRefresh", "Loh5/f0;", "UR_4456", "UR_FFEC", "UR_A31C", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_BC1F {
    public static final UR_BC1F INSTANCE = new UR_BC1F();

    private UR_BC1F() {
    }

    public static final native int UR_0819(byte[] item);

    public static final native BaseObjectDef UR_1332();

    public static final native void UR_4456(long j16, boolean z16);

    public static final native BaseObjectDef UR_8AEC();

    public static final native byte[] UR_A31C(long ptr);

    public static final native boolean UR_ABD8(long ptr, BaseObjectDef listener);

    public static final BaseObjectDef UR_C() {
        return new s();
    }

    public static final native boolean UR_C36B(long ptr, BaseObjectDef listener);

    public static final native BaseObjectDef UR_FFEC(long ptr);
}
