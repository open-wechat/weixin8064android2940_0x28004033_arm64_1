package urgen.ur_2BA9;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.storage.table.ClientInfoTable;
import com.tencent.unit_rc.BaseObjectDef;
import do5.n;
import kotlin.Metadata;
import oa.b;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b(\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\bD\u0010EJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0011\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0013\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\bH\u0087 J\u0019\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0006H\u0087 J\u0011\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0019\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\nH\u0087 J\u0011\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0019\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0087 J\u0019\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0087 J!\u0010 \u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0087 J\u0011\u0010!\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010\"\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010#\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010$\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0013\u0010%\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010&\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010'\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010(\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010)\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010*\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010+\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010,\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010-\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0019\u0010/\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\nH\u0087 J\u0011\u00100\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J!\u00102\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0087 J\u0011\u00103\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u00104\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0019\u00106\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00105\u001a\u00020\nH\u0087 J\u0013\u00107\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u00108\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J#\u0010:\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\u00109\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\bH\u0087 J\u0013\u0010;\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u001b\u0010<\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\u00109\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0013\u0010=\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u001b\u0010?\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010>\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010@\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010>\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010A\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010>\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010B\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010>\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0011\u0010C\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 \u00a8\u0006F"}, d2 = {"Lurgen/ur_2BA9/UR_C8FE;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "ptr", "", "UR_C89D", "", "UR_8716", "", "UR_AA1E", "UR_1D75", b.INDEX, "Loh5/f0;", "UR_709D", ClientInfoTable.Columns.CLIENTID, "UR_9146", "UR_045B", "context", "UR_0BEB", "UR_39F9", "UR_9D26", "UR_2D39", "position", "UR_4076", "", TPReportKeys.Common.COMMON_MEDIA_RATE, "UR_A1B1", "mode", "", "saveSetting", "UR_E81E", "UR_E80B", "UR_B942", "UR_D25D", "UR_B48B", "UR_A01A", "UR_E8FB", "UR_0CED", "UR_6258", "UR_2FF2", "UR_C3AB", "UR_6033", "UR_16B3", "UR_85BD", "ttsPlayCtx", "UR_2F8F", "UR_1E84", "random", "UR_51AB", "UR_3BFF", "UR_1B62", "config", "UR_69B0", "UR_67D6", "UR_7ACA", "listSource", "UR_EC42", "UR_096B", "UR_2191", "UR_8C60", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "UR_29E0", "UR_1504", "UR_B318", "UR_655E", "UR_44DB", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_C8FE {
    public static final UR_C8FE INSTANCE = new UR_C8FE();

    private UR_C8FE() {
    }

    public static final native void UR_045B(long j16);

    public static final native BaseObjectDef UR_096B(long ptr);

    public static final native void UR_0BEB(long j16, byte[] bArr);

    public static final native int UR_0CED(long ptr);

    public static final native void UR_1504(long j16, BaseObjectDef baseObjectDef);

    public static final native long UR_16B3(long ptr);

    public static final native void UR_1B62(long j16);

    public static final native byte[] UR_1D75(long ptr);

    public static final native byte[] UR_1E84(long ptr);

    public static final native void UR_2191(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_29E0(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_2D39(long j16);

    public static final native void UR_2F8F(long j16, byte[] bArr);

    public static final native long UR_2FF2(long ptr);

    public static final native void UR_39F9(long j16);

    public static final native boolean UR_3BFF(long ptr);

    public static final native void UR_4076(long j16, long j17);

    public static final native void UR_44DB(long j16);

    public static final native void UR_51AB(long j16, boolean z16, boolean z17);

    public static final native long UR_6033(long ptr);

    public static final native int UR_6258(long ptr);

    public static final native void UR_655E(long j16, BaseObjectDef baseObjectDef);

    public static final native byte[] UR_67D6(long ptr);

    public static final native void UR_69B0(long j16, byte[] bArr);

    public static final native void UR_709D(long j16, int i16);

    public static final native byte[] UR_7ACA(long ptr);

    public static final native float UR_85BD(long ptr);

    public static final native int UR_8716(long ptr);

    public static final native BaseObjectDef UR_8C60(long ptr);

    public static final native void UR_9146(long j16, String str);

    public static final native void UR_9D26(long j16);

    public static final native BaseObjectDef UR_A01A(long ptr);

    public static final native void UR_A1B1(long j16, float f16);

    public static final native byte[] UR_AA1E(long ptr);

    public static final native void UR_B318(long j16, BaseObjectDef baseObjectDef);

    public static final native boolean UR_B48B(long ptr);

    public static final native boolean UR_B942(long ptr);

    public static final BaseObjectDef UR_C() {
        return new n();
    }

    public static final native long UR_C3AB(long ptr);

    public static final native String UR_C89D(long ptr);

    public static final native void UR_D25D(long j16);

    public static final native void UR_E80B(long j16);

    public static final native void UR_E81E(long j16, int i16, boolean z16);

    public static final native int UR_E8FB(long ptr);

    public static final native void UR_EC42(long j16, BaseObjectDef baseObjectDef, int i16);
}
