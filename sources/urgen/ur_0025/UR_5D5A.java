package urgen.ur_0025;

import b94.d0;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u001b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b2\u00103J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0011\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0013\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J3\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0087 J#\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0019\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\tH\u0087 J3\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u00192\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J+\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010!\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010\"\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u0002H\u0087 J\u0013\u0010#\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0019\u0010%\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0006H\u0087 J\u0019\u0010&\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0006H\u0087 J\u0013\u0010'\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J&\u0010)\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\t0\u0019H\u0087 \u00a2\u0006\u0004\b)\u0010*J\u001e\u0010+\u001a\b\u0012\u0004\u0012\u00020\t0\u00192\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\b+\u0010\u001bJ\u0013\u0010,\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u001b\u0010-\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u0002H\u0087 J\u0011\u0010.\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0019\u00100\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u0015H\u0087 J#\u00101\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a8\u00064"}, d2 = {"Lurgen/ur_0025/UR_5D5A;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "ptr", "", "UR_3DA4", "UR_0478", "", "UR_E143", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "", "roomType", "presetCategoryId", "callback", "Loh5/f0;", "UR_BE84", "categoryItem", "UR_05C3", "UR_2E85", "", "isClose", "genPlaylistOnClosing", "UR_EF78", "", "UR_FEA1", "(J)[[B", "UR_394E", "msg", "categoryId", "UR_9845", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "UR_73C5", "UR_F30D", "UR_3B71", "messageId", "UR_A7B3", "UR_0636", "UR_B557", "infos", "UR_CF97", "(J[[B)V", "UR_0AE9", "UR_5279", "UR_C203", "UR_F7E2", "isPlayingHistory", "UR_713B", "UR_7B41", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_5D5A {
    public static final UR_5D5A INSTANCE = new UR_5D5A();

    private UR_5D5A() {
    }

    public static final native String UR_0478(long ptr);

    public static final native void UR_05C3(long j16, byte[] bArr, BaseObjectDef baseObjectDef);

    public static final native void UR_0636(long j16, String str);

    public static final native byte[][] UR_0AE9(long ptr);

    public static final native void UR_2E85(long j16, byte[] bArr);

    public static final native int UR_394E(long ptr);

    public static final native byte[] UR_3B71(long ptr);

    public static final native String UR_3DA4(long ptr);

    public static final native byte[] UR_5279(long ptr);

    public static final native void UR_713B(long j16, boolean z16);

    public static final native void UR_73C5(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_7B41(long j16, String str, BaseObjectDef baseObjectDef);

    public static final native void UR_9845(long j16, byte[] bArr, String str, BaseObjectDef baseObjectDef);

    public static final native boolean UR_A7B3(long ptr, String messageId);

    public static final native BaseObjectDef UR_B557(long ptr);

    public static final native void UR_BE84(long j16, String str, int i16, String str2, BaseObjectDef baseObjectDef);

    public static final BaseObjectDef UR_C() {
        return new d0();
    }

    public static final native void UR_C203(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_CF97(long ptr, byte[][] infos);

    public static final native byte[] UR_E143(long ptr);

    public static final native void UR_EF78(long j16, byte[] bArr, boolean z16, boolean z17, BaseObjectDef baseObjectDef);

    public static final native void UR_F30D(long j16, BaseObjectDef baseObjectDef);

    public static final native boolean UR_F7E2(long ptr);

    public static final native byte[][] UR_FEA1(long ptr);
}
