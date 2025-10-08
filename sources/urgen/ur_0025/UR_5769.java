package urgen.ur_0025;

import b94.n3;
import com.tencent.tav.core.AssetExtension;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;
import oa.b;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\bI\u0010JJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 J\u0019\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0087 J\u0019\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0005H\u0087 J!\u0010\u0011\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0087 J5\u0010\u0014\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\nH\u0087 J+\u0010\u0016\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H\u0087 J+\u0010\u0017\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0087 J?\u0010\u001a\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H\u0087 J?\u0010\u001b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0087 J;\u0010\u001f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H\u0087 J9\u0010 \u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000b\u001a\u00020\nH\u0087 J3\u0010!\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H\u0087 J1\u0010\"\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0087 J5\u0010#\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H\u0087 J3\u0010$\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0087 J)\u0010'\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0005H\u0087 J5\u0010(\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\nH\u0087 J\u0011\u0010)\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0087 J\u0011\u0010*\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0087 J\u0011\u0010+\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0087 J\u0011\u0010,\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0087 J\u0011\u0010-\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0087 J\u0011\u0010.\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0087 J\u0011\u0010/\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0087 J\u0011\u00100\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0087 J\u0011\u00101\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0087 J\u0019\u00104\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u00103\u001a\u000202H\u0087 J\u0011\u00105\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0087 J\u0019\u00106\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0005H\u0087 J\u0019\u00107\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0005H\u0087 J\u0019\u00108\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0005H\u0087 J\u0019\u00109\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0005H\u0087 J\u0019\u0010;\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010:\u001a\u00020\u0005H\u0087 J\u0019\u0010=\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010<\u001a\u00020\u0005H\u0087 J\u0011\u0010>\u001a\u0002022\u0006\u0010\t\u001a\u00020\bH\u0087 J\u0011\u0010?\u001a\u0002022\u0006\u0010\t\u001a\u00020\bH\u0087 J\u001b\u0010@\u001a\u0002022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0087 J\u001b\u0010A\u001a\u0002022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0087 J\u001b\u0010B\u001a\u0002022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0087 J\u001b\u0010C\u001a\u0002022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0087 J\u001b\u0010D\u001a\u0002022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0087 J\u001b\u0010E\u001a\u0002022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0087 J\u001b\u0010F\u001a\u0002022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0087 J\u001b\u0010G\u001a\u0002022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0087 J\u0011\u0010H\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0087 \u00a8\u0006K"}, d2 = {"Lurgen/ur_0025/UR_5769;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "UR_1332", "", "playAppId", "UR_E170", "", "ptr", "", "context", "Loh5/f0;", "UR_17B7", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "UR_DB48", "action", "UR_50F6", "playTask", "eventContext", "UR_79E1", "fillBlock", "UR_60C4", "UR_15B3", "tingItem", "categoryItem", "UR_6EC5", "UR_D12B", b.INDEX, "", AssetExtension.SCENE_PLAY, "UR_C3B9", "UR_BADF", "UR_01BD", "UR_36AF", "UR_F8E4", "UR_C574", "discoverLine", "discoverItem", "UR_13B3", "UR_1A50", "UR_70DC", "UR_AF11", "UR_60B4", "UR_1818", "UR_2A78", "UR_AB95", "UR_2595", "UR_2C1C", "UR_8671", "", "sessionId", "UR_636B", "UR_F655", "UR_8B58", "UR_2927", "UR_1D8E", "UR_ABCD", "sessionRoute", "UR_0F3E", DownloadInfo.NETTYPE, "UR_34C7", "UR_1E61", "UR_F05B", "UR_0F50", "UR_6225", "UR_CF06", "UR_2369", "UR_F791", "UR_1D86", "UR_FD6F", "UR_263C", "UR_AFF3", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_5769 {
    public static final UR_5769 INSTANCE = new UR_5769();

    private UR_5769() {
    }

    public static final native void UR_01BD(long j16, byte[] bArr, int i16, int i17, BaseObjectDef baseObjectDef);

    public static final native void UR_0F3E(long j16, int i16);

    public static final native String UR_0F50(long ptr, byte[] context);

    public static final native BaseObjectDef UR_1332();

    public static final native void UR_13B3(long j16, byte[] bArr, byte[] bArr2, int i16);

    public static final native void UR_15B3(long j16, int i16, int i17, byte[] bArr);

    public static final native void UR_17B7(long j16, byte[] bArr);

    public static final native void UR_1818(long j16);

    public static final native void UR_1A50(long j16, int i16, byte[] bArr, BaseObjectDef baseObjectDef, byte[] bArr2);

    public static final native String UR_1D86(long ptr, byte[] context);

    public static final native void UR_1D8E(long j16, int i16);

    public static final native String UR_1E61(long ptr);

    public static final native String UR_2369(long ptr, byte[] context);

    public static final native void UR_2595(long j16);

    public static final native String UR_263C(long ptr, byte[] context);

    public static final native void UR_2927(long j16, int i16);

    public static final native void UR_2A78(long j16);

    public static final native void UR_2C1C(long j16);

    public static final native void UR_34C7(long j16, int i16);

    public static final native void UR_36AF(long j16, byte[] bArr, int i16, int i17, byte[] bArr2);

    public static final native void UR_50F6(long j16, int i16, byte[] bArr);

    public static final native void UR_60B4(long j16);

    public static final native void UR_60C4(long j16, int i16, int i17, BaseObjectDef baseObjectDef);

    public static final native String UR_6225(long ptr, byte[] context);

    public static final native void UR_636B(long j16, String str);

    public static final native void UR_6EC5(long j16, int i16, int i17, byte[] bArr, byte[] bArr2, BaseObjectDef baseObjectDef);

    public static final native void UR_70DC(long j16);

    public static final native void UR_79E1(long j16, int i16, byte[] bArr, BaseObjectDef baseObjectDef, byte[] bArr2);

    public static final native void UR_8671(long j16);

    public static final native void UR_8B58(long j16, int i16);

    public static final native void UR_AB95(long j16);

    public static final native void UR_ABCD(long j16, int i16);

    public static final native byte[] UR_AF11(long ptr);

    public static final native int UR_AFF3(long ptr);

    public static final native void UR_BADF(long j16, byte[] bArr, int i16, int i17, boolean z16, byte[] bArr2);

    public static final BaseObjectDef UR_C() {
        return new n3();
    }

    public static final native void UR_C3B9(long j16, byte[] bArr, int i16, int i17, boolean z16, BaseObjectDef baseObjectDef);

    public static final native void UR_C574(long j16, byte[] bArr, int i16, int i17, byte[] bArr2);

    public static final native String UR_CF06(long ptr, byte[] context);

    public static final native void UR_D12B(long j16, int i16, int i17, byte[] bArr, byte[] bArr2, byte[] bArr3);

    public static final native byte[] UR_DB48(long ptr, int scene);

    public static final native BaseObjectDef UR_E170(int playAppId);

    public static final native String UR_F05B(long ptr);

    public static final native void UR_F655(long j16);

    public static final native String UR_F791(long ptr, byte[] context);

    public static final native void UR_F8E4(long j16, byte[] bArr, int i16, int i17, BaseObjectDef baseObjectDef);

    public static final native String UR_FD6F(long ptr, byte[] context);
}
