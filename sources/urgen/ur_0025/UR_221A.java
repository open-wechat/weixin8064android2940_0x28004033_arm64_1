package urgen.ur_0025;

import b94.b5;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u001d\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 J\u0011\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0087 J\u001b\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\bH\u0087 J\u0019\u0010\u0010\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0005H\u0087 J\u0011\u0010\u0011\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0087 \u00a8\u0006\u0014"}, d2 = {"Lurgen/ur_0025/UR_221A;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "playTask", "", "info", "UR_21C5", "", "ptr", "", "UR_0B1F", "Loh5/f0;", "UR_F531", "UR_0C69", "stateInfo", "UR_391F", "UR_45E7", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class UR_221A {
    public static final UR_221A INSTANCE = new UR_221A();

    private UR_221A() {
    }

    public static final native String UR_0B1F(long ptr);

    public static final native BaseObjectDef UR_0C69(long ptr);

    public static final native BaseObjectDef UR_21C5(BaseObjectDef playTask, byte[] info);

    public static final native void UR_391F(long j16, byte[] bArr);

    public static final native byte[] UR_45E7(long ptr);

    public static final BaseObjectDef UR_C() {
        return new b5();
    }

    public static final native void UR_F531(long j16, BaseObjectDef baseObjectDef);
}
