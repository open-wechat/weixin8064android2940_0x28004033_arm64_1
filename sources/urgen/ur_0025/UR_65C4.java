package urgen.ur_0025;

import b94.p2;
import com.tencent.map.geolocation.sapp.TencentLocation;
import com.tencent.tmassistantsdk.storage.table.ClientInfoTable;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;
import oa.b;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b6\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\bX\u0010YJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 J \u0010\t\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u0087 \u00a2\u0006\u0004\b\t\u0010\nJ \u0010\r\u001a\u0004\u0018\u00010\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\bH\u0087 \u00a2\u0006\u0004\b\r\u0010\u000eJ(\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u0087 \u00a2\u0006\u0004\b\u0011\u0010\u0012J8\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0005H\u0087 \u00a2\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0019\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0087 J\u001b\u0010\u001b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0087 J\u0015\u0010\u001d\u001a\u0004\u0018\u00010\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0019\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0087 J\u0011\u0010&\u001a\u00020$2\u0006\u0010!\u001a\u00020 H\u0087 J\u0011\u0010'\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 H\u0087 J\u0019\u0010)\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\u0006\u0010(\u001a\u00020\"H\u0087 J\u0019\u0010*\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0018\u001a\u00020\u0005H\u0087 J\u0011\u0010+\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 H\u0087 J\u0019\u0010-\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 2\u0006\u0010,\u001a\u00020\u000bH\u0087 J\u0011\u0010.\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 H\u0087 J\u001b\u00100\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\b\u0010/\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u00101\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\b\u0010/\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0011\u00102\u001a\u00020$2\u0006\u0010!\u001a\u00020 H\u0087 J\u001b\u00103\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\b\u0010/\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0019\u00105\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\u0006\u00104\u001a\u00020\u0005H\u0087 J\u001b\u00106\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\b\u0010/\u001a\u0004\u0018\u00010\u0002H\u0087 J!\u00109\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\u0006\u00107\u001a\u00020\"2\u0006\u00108\u001a\u00020\u0013H\u0087 J\u0019\u0010:\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 2\u0006\u00107\u001a\u00020\"H\u0087 J\u0019\u0010;\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 2\u0006\u00107\u001a\u00020\"H\u0087 J&\u0010=\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u000b0\bH\u0087 \u00a2\u0006\u0004\b=\u0010>J\u0019\u0010?\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 J!\u0010A\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010@\u001a\u00020\"H\u0087 J\u0011\u0010B\u001a\u00020$2\u0006\u0010!\u001a\u00020 H\u0087 J\u0011\u0010C\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 H\u0087 J\u0011\u0010D\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 H\u0087 J\u0019\u0010F\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\u0006\u0010E\u001a\u00020\u0013H\u0087 J\u0011\u0010G\u001a\u00020$2\u0006\u0010!\u001a\u00020 H\u0087 J\u0011\u0010H\u001a\u00020$2\u0006\u0010!\u001a\u00020 H\u0087 J\u0019\u0010J\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\u0006\u0010I\u001a\u00020\"H\u0087 J\u001e\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010!\u001a\u00020 H\u0087 \u00a2\u0006\u0004\bK\u0010LJ\u0019\u0010M\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 J&\u0010O\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u0087 \u00a2\u0006\u0004\bO\u0010PJ\u001e\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010!\u001a\u00020 H\u0087 \u00a2\u0006\u0004\bQ\u0010LJ\u0011\u0010R\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 H\u0087 J\u0013\u0010S\u001a\u0004\u0018\u00010\u00052\u0006\u0010!\u001a\u00020 H\u0087 J\u001b\u0010T\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0013\u0010U\u001a\u0004\u0018\u00010\u00052\u0006\u0010!\u001a\u00020 H\u0087 J\u0011\u0010V\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 H\u0087 J\u0011\u0010W\u001a\u00020$2\u0006\u0010!\u001a\u00020 H\u0087 \u00a8\u0006Z"}, d2 = {"Lurgen/ur_0025/UR_65C4;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "UR_0D5E", "", "item", "UR_0A0F", "", "UR_0E93", "([[B)Lcom/tencent/unit_rc/BaseObjectDef;", "", "listenIdList", "UR_C306", "([Ljava/lang/String;)Lcom/tencent/unit_rc/BaseObjectDef;", "category", "itemList", "UR_4DA0", "([B[[B)Lcom/tencent/unit_rc/BaseObjectDef;", "", "mergeWithBaseListenId", "sessionBuffer", "UR_8210", "([B[[BZ[B)Lcom/tencent/unit_rc/BaseObjectDef;", "context", "UR_234A", "tapeInfo", "UR_64B0", "service", "UR_74BC", b.SOURCE, "UR_CCC4", "", "ptr", "", "count", "Loh5/f0;", "UR_4D1C", "UR_E604", "UR_AF6B", "enterScene", "UR_D7DF", "UR_E520", "UR_E9EC", ClientInfoTable.Columns.CLIENTID, "UR_8F0F", "UR_854C", "client", "UR_7484", "UR_86C4", "UR_6FA3", "UR_47EE", "tingItem", "UR_066B", "UR_ABC9", TencentLocation.EXTRA_DIRECTION, "canSwitchRange", "UR_322C", "UR_245D", "UR_F2F5", "clientIds", "UR_1AE7", "(J[Ljava/lang/String;)V", "UR_3293", b.INDEX, "UR_B2C0", "UR_0D5F", "UR_5E65", "UR_36CE", "enable", "UR_CCBF", "UR_F2D7", "UR_C277", "listOrderType", "UR_4943", "UR_112E", "(J)[[B", "UR_62D9", "extInfoList", "UR_F0CA", "(J[[B)V", "UR_BCA6", "UR_005E", "UR_F62A", "UR_6D2D", "UR_14AE", "UR_25EE", "UR_9E8F", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_65C4 {
    public static final UR_65C4 INSTANCE = new UR_65C4();

    private UR_65C4() {
    }

    public static final native boolean UR_005E(long ptr);

    public static final native void UR_066B(long j16, byte[] bArr);

    public static final native BaseObjectDef UR_0A0F(byte[] item);

    public static final native BaseObjectDef UR_0D5E();

    public static final native void UR_0D5F(long j16);

    public static final native BaseObjectDef UR_0E93(byte[][] item);

    public static final native byte[][] UR_112E(long ptr);

    public static final native byte[] UR_14AE(long ptr);

    public static final native void UR_1AE7(long ptr, String[] clientIds);

    public static final native BaseObjectDef UR_234A(byte[] category, byte[] context);

    public static final native boolean UR_245D(long ptr, int direction);

    public static final native boolean UR_25EE(long ptr);

    public static final native void UR_322C(long j16, int i16, boolean z16);

    public static final native boolean UR_3293(long ptr, byte[] item);

    public static final native boolean UR_36CE(long ptr);

    public static final native void UR_47EE(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_4943(long j16, int i16);

    public static final native void UR_4D1C(long j16, int i16);

    public static final native BaseObjectDef UR_4DA0(byte[] category, byte[][] itemList);

    public static final native byte[] UR_5E65(long ptr);

    public static final native void UR_62D9(long j16, byte[] bArr);

    public static final native BaseObjectDef UR_64B0(byte[] tapeInfo, byte[] context);

    public static final native void UR_6D2D(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_6FA3(long j16);

    public static final native void UR_7484(long j16, BaseObjectDef baseObjectDef);

    public static final native BaseObjectDef UR_74BC(BaseObjectDef service);

    public static final native BaseObjectDef UR_8210(byte[] category, byte[][] itemList, boolean mergeWithBaseListenId, byte[] sessionBuffer);

    public static final native byte[] UR_854C(long ptr);

    public static final native void UR_86C4(long j16, BaseObjectDef baseObjectDef);

    public static final native byte[] UR_8F0F(long ptr, String clientId);

    public static final native void UR_9E8F(long j16);

    public static final native void UR_ABC9(long j16, BaseObjectDef baseObjectDef);

    public static final native boolean UR_AF6B(long ptr);

    public static final native void UR_B2C0(long j16, byte[] bArr, int i16);

    public static final native byte[][] UR_BCA6(long ptr);

    public static final BaseObjectDef UR_C() {
        return new p2();
    }

    public static final native void UR_C277(long j16);

    public static final native BaseObjectDef UR_C306(String[] listenIdList);

    public static final native void UR_CCBF(long j16, boolean z16);

    public static final native BaseObjectDef UR_CCC4(BaseObjectDef source);

    public static final native void UR_D7DF(long j16, int i16);

    public static final native void UR_E520(long j16, byte[] bArr);

    public static final native void UR_E604(long j16);

    public static final native byte[] UR_E9EC(long ptr);

    public static final native void UR_F0CA(long ptr, byte[][] extInfoList);

    public static final native void UR_F2D7(long j16);

    public static final native boolean UR_F2F5(long ptr, int direction);

    public static final native byte[] UR_F62A(long ptr);
}
