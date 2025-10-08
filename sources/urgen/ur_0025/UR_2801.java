package urgen.ur_0025;

import b94.a2;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.tmassistantsdk.storage.table.ClientInfoTable;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;
import oa.b;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0010\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b,\u0010-J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u001b\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0087 J%\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0011\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0019\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000eH\u0087 J\u0019\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0087 J\u0011\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0019\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0015H\u0087 J!\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u0013H\u0087 J\u001e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110\u001e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\b\u001f\u0010 J\u001b\u0010\"\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010#\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010$\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010%\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0013\u0010&\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u001e\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u0015H\u0087 J\u0011\u0010+\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 \u00a8\u0006."}, d2 = {"Lurgen/ur_0025/UR_2801;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "ptr", "UR_9AFC", "UR_22C1", "service", "Loh5/f0;", "UR_57EC", "callback", "UR_DA27", "UR_64E9", "", "UR_D4C5", b.INDEX, "", "UR_D346", "", ClientInfoTable.Columns.CLIENTID, "", "UR_18FD", "UR_8B30", "UR_3BFF", "random", "UR_51AB", "shuffled", "topClientId", "UR_0DE4", "", "UR_076C", "(J)[[B", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "UR_2460", "UR_BAB1", "UR_4E58", "UR_8881", "UR_EBEB", "UR_275F", "(J)[Lcom/tencent/unit_rc/BaseObjectDef;", "enable", "UR_4ABC", "UR_193B", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_2801 {
    public static final UR_2801 INSTANCE = new UR_2801();

    private UR_2801() {
    }

    public static final native byte[][] UR_076C(long ptr);

    public static final native void UR_0DE4(long j16, boolean z16, String str);

    public static final native boolean UR_18FD(long ptr, String str);

    public static final native boolean UR_193B(long ptr);

    public static final native BaseObjectDef UR_22C1(long ptr);

    public static final native void UR_2460(long j16, BaseObjectDef baseObjectDef);

    public static final native BaseObjectDef[] UR_275F(long ptr);

    public static final native boolean UR_3BFF(long ptr);

    public static final native void UR_4ABC(long j16, boolean z16);

    public static final native void UR_4E58(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_51AB(long j16, boolean z16);

    public static final native void UR_57EC(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_64E9(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_8881(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_8B30(long j16);

    public static final native BaseObjectDef UR_9AFC(long ptr);

    public static final native void UR_BAB1(long j16, BaseObjectDef baseObjectDef);

    public static final BaseObjectDef UR_C() {
        return new a2();
    }

    public static final native byte[] UR_D346(long ptr, int i16);

    public static final native int UR_D4C5(long ptr);

    public static final native void UR_DA27(long j16, BaseObjectDef baseObjectDef, BaseObjectDef baseObjectDef2);

    public static final native byte[] UR_EBEB(long ptr);
}
