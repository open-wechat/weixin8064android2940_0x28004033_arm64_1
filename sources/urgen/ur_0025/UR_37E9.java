package urgen.ur_0025;

import b94.c5;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 \u00a2\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 \u00a2\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\bH\u0087 J\u001b\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0019\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\bH\u0087 \u00a8\u0006\u0015"}, d2 = {"Lurgen/ur_0025/UR_37E9;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "UR_1332", "", "ptr", "", "", "UR_503A", "(J)[Ljava/lang/String;", "UR_A4F6", "(J)[Lcom/tencent/unit_rc/BaseObjectDef;", "stateId", "UR_DCF6", "state", "Loh5/f0;", "UR_70E6", "UR_F618", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_37E9 {
    public static final UR_37E9 INSTANCE = new UR_37E9();

    private UR_37E9() {
    }

    public static final native BaseObjectDef UR_1332();

    public static final native String[] UR_503A(long ptr);

    public static final native void UR_70E6(long j16, BaseObjectDef baseObjectDef);

    public static final native BaseObjectDef[] UR_A4F6(long ptr);

    public static final BaseObjectDef UR_C() {
        return new c5();
    }

    public static final native BaseObjectDef UR_DCF6(long ptr, String stateId);

    public static final native void UR_F618(long j16, String str);
}
