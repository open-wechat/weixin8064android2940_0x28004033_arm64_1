package urgen.ur_0025;

import b94.h1;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010\n\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 \u00a2\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\fH\u0087 J\u0019\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0087 J\u0019\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\bH\u0087 J\u0019\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\fH\u0087 J\u0019\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\fH\u0087 J!\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\fH\u0087 \u00a8\u0006\u001f"}, d2 = {"Lurgen/ur_0025/UR_E53E;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "UR_1332", "", "ptr", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "UR_ABD8", "UR_C36B", "", "", "UR_1AC0", "(J)[[B", "tapeInfo", "Loh5/f0;", "UR_5A61", "", "tapeId", "UR_3A75", "isFullVolume", "UR_D21E", "recommendInfo", "UR_0C2D", "categoryItem", "UR_EFFE", "newInfo", "UR_49E3", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_E53E {
    public static final UR_E53E INSTANCE = new UR_E53E();

    private UR_E53E() {
    }

    public static final native void UR_0C2D(long j16, byte[] bArr);

    public static final native BaseObjectDef UR_1332();

    public static final native byte[][] UR_1AC0(long ptr);

    public static final native void UR_3A75(long j16, String str);

    public static final native boolean UR_49E3(long ptr, String tapeId, byte[] newInfo);

    public static final native void UR_5A61(long j16, byte[] bArr);

    public static final native boolean UR_ABD8(long ptr, BaseObjectDef listener);

    public static final BaseObjectDef UR_C() {
        return new h1();
    }

    public static final native boolean UR_C36B(long ptr, BaseObjectDef listener);

    public static final native boolean UR_D21E(long ptr, boolean isFullVolume);

    public static final native boolean UR_EFFE(long ptr, byte[] categoryItem);
}
