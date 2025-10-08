package urgen.ur_0025;

import b94.i5;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0011\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 J\u0013\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 J!\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0087 \u00a8\u0006\u0011"}, d2 = {"Lurgen/ur_0025/UR_DAAF;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "UR_1332", "", "ptr", "Loh5/f0;", "UR_2BF4", "", "UR_EEAA", "config", "", "needNetwork", "UR_5D87", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_DAAF {
    public static final UR_DAAF INSTANCE = new UR_DAAF();

    private UR_DAAF() {
    }

    public static final native BaseObjectDef UR_1332();

    public static final native void UR_2BF4(long j16);

    public static final native void UR_5D87(long j16, byte[] bArr, boolean z16);

    public static final BaseObjectDef UR_C() {
        return new i5();
    }

    public static final native byte[] UR_EEAA(long ptr);
}
