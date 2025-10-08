package urgen.ur_54A4;

import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;
import n53.u;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\t\u0010\u0004\u001a\u00020\u0002H\u0087 J\u001b\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0087 J#\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u0002H\u0087 J\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0087 J\u0011\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 J\u0011\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 J!\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u0002H\u0087 \u00a8\u0006\u0015"}, d2 = {"Lurgen/ur_54A4/UR_76CA;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "UR_AFBA", "", "ptr", "", "redDotInfo", "Loh5/f0;", "UR_793D", "onCompleted", "UR_98BD", "", "markReadStatus", "UR_FF23", "UR_A903", "UR_A6D0", "UR_49C1", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class UR_76CA {
    public static final UR_76CA INSTANCE = new UR_76CA();

    private UR_76CA() {
    }

    public static final native void UR_49C1(long j16, boolean z16, BaseObjectDef baseObjectDef);

    public static final native void UR_793D(long j16, byte[] bArr);

    public static final native void UR_98BD(long j16, byte[] bArr, BaseObjectDef baseObjectDef);

    public static final native boolean UR_A6D0(long ptr);

    public static final native void UR_A903(long j16);

    public static final native BaseObjectDef UR_AFBA();

    public static final BaseObjectDef UR_C() {
        return new u();
    }

    public static final native byte[] UR_FF23(long ptr, boolean markReadStatus);
}
