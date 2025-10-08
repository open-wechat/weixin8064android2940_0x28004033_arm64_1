package urgen.ur_C563;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.unit_rc.BaseObjectDef;
import com.tencent.unit_rc.LibraryLoader;
import kotlin.Metadata;
import u01.x0;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\"\u0010#J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0019\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u0019\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u000bH\u0087 J!\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0087 J)\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0087 J\u0011\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 J\u0019\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014H\u0087 J\u0019\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u000bH\u0087 J\u0019\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u000bH\u0087 J!\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0087 J#\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000eH\u0087 J#\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002H\u0087 J#\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010 \u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010!\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a8\u0006$"}, d2 = {"Lurgen/ur_C563/UR_379F;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "UR_1332", "", "ptr", "", "businessType", "Loh5/f0;", "UR_75EC", "", "UR_434A", "actionCode", "", "recvData", "UR_DE8E", "bizType", "UR_6FB1", "UR_D278", "", ConstantsKinda.INTENT_LITEAPP_PATH, "UR_0A45", "UR_0E0E", "UR_638A", "syncScene", "UR_D93D", "request", "UR_C92C", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "UR_3F94", "UR_FB2A", "UR_5E33", "UR_1319", "<init>", "()V", "urgen_iam_common_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_379F {
    public static final UR_379F INSTANCE = new UR_379F();

    static {
        LibraryLoader.INSTANCE.load("aff_biz");
    }

    private UR_379F() {
    }

    public static final native void UR_0A45(long j16, String str);

    public static final native void UR_0E0E(long j16, int i16);

    public static final native void UR_1319(long j16, BaseObjectDef baseObjectDef);

    public static final native BaseObjectDef UR_1332();

    public static final native void UR_3F94(long j16, String str, BaseObjectDef baseObjectDef);

    public static final native void UR_434A(long j16, int i16);

    public static final native void UR_5E33(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_638A(long j16, int i16);

    public static final native void UR_6FB1(long j16, long j17, long j18, byte[] bArr);

    public static final native void UR_75EC(long j16, int[] iArr);

    public static final BaseObjectDef UR_C() {
        return new x0();
    }

    public static final native void UR_C92C(long j16, int i16, byte[] bArr);

    public static final native void UR_D278(long j16);

    public static final native void UR_D93D(long j16, int i16, int i17);

    public static final native void UR_DE8E(long j16, long j17, byte[] bArr);

    public static final native void UR_FB2A(long j16, String str, BaseObjectDef baseObjectDef);
}
