package urgen.ur_0025;

import b94.t4;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0015\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b*\u0010+J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010\n\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010\f\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010\r\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0087 J#\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0087 J#\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0087 J+\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00172\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 \u00a2\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0087 J+\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0087 J#\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0011\u0010 \u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 J\u001b\u0010!\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0011\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 J\u001b\u0010#\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0019\u0010$\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0087 J#\u0010%\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0087 J0\u0010'\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130\u00172\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a2\u0006\u0004\b'\u0010(J\u0011\u0010)\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 \u00a8\u0006,"}, d2 = {"Lurgen/ur_0025/UR_1F2B;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "UR_1332", "", "ptr", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "UR_ABD8", "UR_C36B", "callback", "UR_DF34", "UR_CD30", "", "categoryItem", "UR_EFFE", "playingInfo", "UR_2AF4", "", "tapeId", "UR_6196", "UR_1AC0", "", "UR_E747", "(J)[[B", "UR_D21E", "requestId", "UR_F772", "UR_3A75", "UR_2D44", "UR_4288", "UR_675A", "UR_C941", "UR_8569", "UR_0830", "UR_FBD7", "UR_B589", "idList", "UR_98F4", "(J[Ljava/lang/String;Lcom/tencent/unit_rc/BaseObjectDef;)V", "UR_0A14", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_1F2B {
    public static final UR_1F2B INSTANCE = new UR_1F2B();

    private UR_1F2B() {
    }

    public static final native void UR_0830(long j16, BaseObjectDef baseObjectDef);

    public static final native byte[] UR_0A14(long ptr);

    public static final native BaseObjectDef UR_1332();

    public static final native void UR_1AC0(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_2AF4(long j16, byte[] bArr, BaseObjectDef baseObjectDef);

    public static final native void UR_2D44(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_3A75(long j16, String str, BaseObjectDef baseObjectDef);

    public static final native void UR_4288(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_6196(long j16, String str, byte[] bArr, BaseObjectDef baseObjectDef);

    public static final native byte[] UR_675A(long ptr);

    public static final native byte[] UR_8569(long ptr);

    public static final native void UR_98F4(long ptr, String[] idList, BaseObjectDef callback);

    public static final native void UR_ABD8(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_B589(long j16, String str, BaseObjectDef baseObjectDef);

    public static final BaseObjectDef UR_C() {
        return new t4();
    }

    public static final native void UR_C36B(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_C941(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_CD30(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_D21E(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_DF34(long j16, BaseObjectDef baseObjectDef);

    public static final native byte[][] UR_E747(long ptr);

    public static final native void UR_EFFE(long j16, byte[] bArr, BaseObjectDef baseObjectDef);

    public static final native void UR_F772(long j16, long j17, String str, BaseObjectDef baseObjectDef);

    public static final native byte[] UR_FBD7(long ptr, String tapeId);
}
