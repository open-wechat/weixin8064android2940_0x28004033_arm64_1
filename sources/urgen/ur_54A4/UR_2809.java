package urgen.ur_54A4;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;
import n53.f;
import oa.b;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u001c\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b4\u00105J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0011\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u001b\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0011\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u001b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0006H\u0087 J\u0019\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\bH\u0087 J\u001e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u001a2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\b\u001b\u0010\u001cJ\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0002H\u0087 J!\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0006H\u0087 J!\u0010#\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0006H\u0087 J\u0019\u0010$\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0006H\u0087 J\u0019\u0010%\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\bH\u0087 J&\u0010'\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00160\u001aH\u0087 \u00a2\u0006\u0004\b'\u0010(J\u0011\u0010)\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J!\u0010+\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0002H\u0087 J\u0019\u0010-\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u0002H\u0087 J\u0019\u0010.\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u0002H\u0087 J\u0011\u0010/\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0019\u00101\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u0006H\u0087 J\u0011\u00102\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u00103\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 \u00a8\u00066"}, d2 = {"Lurgen/ur_54A4/UR_2809;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "ptr", "", "UR_F9C1", "", "UR_F541", "monitor", "Loh5/f0;", "UR_3368", "", "UR_AF6B", "UR_0E17", "UR_16C7", "UR_C25D", "UR_0932", "UR_8C77", "UR_14A2", b.INDEX, "", "UR_4F38", "itemId", "UR_6206", "", "UR_C1E3", "(J)[Ljava/lang/String;", "UR_C4D8", "(J)[[B", "callback", "UR_DB1F", "feed", "UR_24EF", "UR_DFF6", "UR_7B68", "UR_5617", "feedList", "UR_B68B", "(J[[B)V", "UR_118F", "fetchType", "UR_040A", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "UR_164A", "UR_F65C", "UR_99FE", "count", "UR_94DB", "UR_62F6", "UR_582A", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_2809 {
    public static final UR_2809 INSTANCE = new UR_2809();

    private UR_2809() {
    }

    public static final native void UR_040A(long j16, int i16, BaseObjectDef baseObjectDef);

    public static final native boolean UR_0932(long ptr);

    public static final native boolean UR_0E17(long ptr);

    public static final native void UR_118F(long j16);

    public static final native int UR_14A2(long ptr);

    public static final native void UR_164A(long j16, BaseObjectDef baseObjectDef);

    public static final native boolean UR_16C7(long ptr);

    public static final native void UR_24EF(long j16, byte[] bArr, int i16);

    public static final native void UR_3368(long j16, BaseObjectDef baseObjectDef);

    public static final native byte[] UR_4F38(long ptr, int index);

    public static final native boolean UR_5617(long ptr, String itemId);

    public static final native int UR_582A(long ptr);

    public static final native int UR_6206(long ptr, String itemId);

    public static final native String UR_62F6(long ptr);

    public static final native boolean UR_7B68(long ptr, int index);

    public static final native boolean UR_8C77(long ptr);

    public static final native void UR_94DB(long j16, int i16);

    public static final native int UR_99FE(long ptr);

    public static final native boolean UR_AF6B(long ptr);

    public static final native void UR_B68B(long ptr, byte[][] feedList);

    public static final BaseObjectDef UR_C() {
        return new f();
    }

    public static final native String[] UR_C1E3(long ptr);

    public static final native boolean UR_C25D(long ptr);

    public static final native byte[][] UR_C4D8(long ptr);

    public static final native void UR_DB1F(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_DFF6(long j16, byte[] bArr, int i16);

    public static final native String UR_F541(long ptr);

    public static final native void UR_F65C(long j16, BaseObjectDef baseObjectDef);

    public static final native int UR_F9C1(long ptr);
}
