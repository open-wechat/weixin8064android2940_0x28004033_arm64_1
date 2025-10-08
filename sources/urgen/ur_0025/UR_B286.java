package urgen.ur_0025;

import b94.l4;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u001b\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0011\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 \u00a8\u0006\u0010"}, d2 = {"Lurgen/ur_0025/UR_B286;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "ptr", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "UR_ABD8", "UR_C36B", "Loh5/f0;", "UR_8BAD", "", "UR_B348", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_B286 {
    public static final UR_B286 INSTANCE = new UR_B286();

    private UR_B286() {
    }

    public static final native void UR_8BAD(long j16);

    public static final native boolean UR_ABD8(long ptr, BaseObjectDef listener);

    public static final native byte[] UR_B348(long ptr);

    public static final BaseObjectDef UR_C() {
        return new l4();
    }

    public static final native boolean UR_C36B(long ptr, BaseObjectDef listener);
}
