package urgen.ur_0025;

import b94.n;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0087 J#\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0087 J#\u0010\f\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0087 J!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0087 J\u0011\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 J\u001b\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0007H\u0087 J!\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\rH\u0087 J\u0011\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 J!\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\nH\u0087 \u00a8\u0006\u001b"}, d2 = {"Lurgen/ur_0025/UR_0BB0;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "UR_1332", "", "ptr", "", "listenerId", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "UR_ABD8", "UR_C36B", "", "reqInfo", "Loh5/f0;", "UR_0E8F", "UR_1FAA", "categoryId", "UR_684C", "response", "UR_7E52", "UR_61E1", "topLines", "UR_007C", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_0BB0 {
    public static final UR_0BB0 INSTANCE = new UR_0BB0();

    private UR_0BB0() {
    }

    public static final native void UR_007C(long j16, byte[] bArr, boolean z16);

    public static final native void UR_0E8F(long j16, String str, byte[] bArr);

    public static final native BaseObjectDef UR_1332();

    public static final native long UR_1FAA(long ptr);

    public static final native void UR_61E1(long j16);

    public static final native byte[] UR_684C(long ptr, String categoryId);

    public static final native void UR_7E52(long j16, String str, byte[] bArr);

    public static final native boolean UR_ABD8(long ptr, String listenerId, BaseObjectDef listener);

    public static final BaseObjectDef UR_C() {
        return new n();
    }

    public static final native boolean UR_C36B(long ptr, String listenerId, BaseObjectDef listener);
}
