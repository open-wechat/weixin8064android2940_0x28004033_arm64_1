package urgen.ur_54A4;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;
import n53.w1;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\t\u0010\u0004\u001a\u00020\u0002H\u0087 J1\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0002H\u0087 J1\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0002H\u0087 J!\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0002H\u0087 J\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0087 J\u0019\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0087 J\u0011\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 J\u0019\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0002H\u0087 J\u0019\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0002H\u0087 \u00a8\u0006 "}, d2 = {"Lurgen/ur_54A4/UR_5BD0;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "UR_1332", "", "ptr", "", "isPreload", "ignoreCache", "cleanUpExisting", "callback", "Loh5/f0;", "UR_040A", "", "feed", "params", "", "commentScene", "UR_D30A", "num", "UR_C1D0", "", "feedId", "UR_CB67", "UR_6582", "UR_F44C", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "UR_ABD8", "UR_C36B", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_5BD0 {
    public static final UR_5BD0 INSTANCE = new UR_5BD0();

    private UR_5BD0() {
    }

    public static final native void UR_040A(long j16, boolean z16, boolean z17, boolean z18, BaseObjectDef baseObjectDef);

    public static final native BaseObjectDef UR_1332();

    public static final native boolean UR_6582(long ptr, String feedId);

    public static final native void UR_ABD8(long j16, BaseObjectDef baseObjectDef);

    public static final BaseObjectDef UR_C() {
        return new w1();
    }

    public static final native void UR_C1D0(long j16, int i16, BaseObjectDef baseObjectDef);

    public static final native void UR_C36B(long j16, BaseObjectDef baseObjectDef);

    public static final native byte[] UR_CB67(long ptr, String feedId);

    public static final native void UR_D30A(long j16, byte[] bArr, byte[] bArr2, int i16, BaseObjectDef baseObjectDef);

    public static final native void UR_F44C(long j16);
}
