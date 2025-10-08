package urgen.ur_0025;

import b94.k2;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.storage.table.ClientInfoTable;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;
import oa.b;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b1\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\bL\u0010MJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u001b\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0011\u0010\f\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u0013\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u001b\u0010\u000e\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u0019\u0010\u0012\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0087 J\u001b\u0010\u0014\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0019\u0010\u0017\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0087 J\u0019\u0010\u0019\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0015H\u0087 J!\u0010\u001c\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001aH\u0087 J\u0011\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\u0007H\u0087 J!\u0010 \u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u0015H\u0087 J\u0011\u0010!\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u0011\u0010\"\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u0011\u0010#\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u0019\u0010%\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u001aH\u0087 J#\u0010'\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u001a2\b\u0010&\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0019\u0010)\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0004H\u0087 J#\u0010*\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010\u0002H\u0087 J!\u0010-\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u00102\u0006\u0010,\u001a\u00020\u0015H\u0087 J\u0019\u0010/\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u001dH\u0087 J\u0011\u00100\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u0011\u00101\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u0013\u00102\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u0011\u00103\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u0011\u00104\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u0011\u00105\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u001b\u00107\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\b\u00106\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u00108\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\b\u00106\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u00109\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\b\u00106\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0011\u0010:\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u0011\u0010;\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u001b\u0010=\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\b\u0010<\u001a\u0004\u0018\u00010\u0002H\u0087 J#\u0010?\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\b\u0010>\u001a\u0004\u0018\u00010\u00022\u0006\u0010$\u001a\u00020\u001aH\u0087 J%\u0010@\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\b\u0010<\u001a\u0004\u0018\u00010\u00022\b\u0010&\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0019\u0010B\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010A\u001a\u00020\u001dH\u0087 J\u0019\u0010C\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010A\u001a\u00020\u001dH\u0087 J\u0011\u0010D\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u0019\u0010F\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010E\u001a\u00020\u0015H\u0087 J\u0011\u0010G\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u0013\u0010H\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u001b\u0010I\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\b\u0010<\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0011\u0010J\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\u0011\u0010K\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u0007H\u0087 \u00a8\u0006N"}, d2 = {"Lurgen/ur_0025/UR_C8FE;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "taskId", "UR_21C5", "", "ptr", "player", "Loh5/f0;", "UR_860D", "UR_45D3", "UR_3679", "UR_578E", "UR_FA2F", "", "volume", "UR_ADA4", "audioFocus", "UR_4F23", "", "enable", "UR_99CE", "disable", "UR_E1AB", "", "mode", "UR_DAED", "", "UR_3D7F", "saveSettings", "UR_8ED8", "UR_7896", "UR_82F3", "UR_A3CD", b.INDEX, "UR_A407", "callback", "UR_6523", ClientInfoTable.Columns.CLIENTID, "UR_AF69", "UR_EDD3", TPReportKeys.Common.COMMON_MEDIA_RATE, "inGlobal", "UR_8F1F", "tingItem", "UR_A91F", "UR_4C4D", "UR_9746", "UR_97F8", "UR_E47E", "UR_9ACE", "UR_B351", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "UR_EC58", "UR_1D09", "UR_A25F", "UR_4D90", "UR_8B30", "service", "UR_F7F6", "listSource", "UR_2453", "UR_3FE9", "context", "UR_C98A", "UR_CC61", "UR_D99E", "background", "UR_FF42", "UR_B566", "UR_97FF", "UR_13AB", "UR_C815", "UR_6B45", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_C8FE {
    public static final UR_C8FE INSTANCE = new UR_C8FE();

    private UR_C8FE() {
    }

    public static final native void UR_13AB(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_1D09(long j16, BaseObjectDef baseObjectDef);

    public static final native BaseObjectDef UR_21C5(String taskId);

    public static final native void UR_2453(long j16, BaseObjectDef baseObjectDef, int i16);

    public static final native BaseObjectDef UR_3679(long ptr);

    public static final native byte[] UR_3D7F(long ptr);

    public static final native void UR_3FE9(long j16, BaseObjectDef baseObjectDef, BaseObjectDef baseObjectDef2);

    public static final native void UR_45D3(long j16);

    public static final native void UR_4C4D(long j16);

    public static final native void UR_4D90(long j16);

    public static final native void UR_4F23(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_578E(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_6523(long j16, int i16, BaseObjectDef baseObjectDef);

    public static final native boolean UR_6B45(long ptr);

    public static final native boolean UR_7896(long ptr);

    public static final native void UR_82F3(long j16);

    public static final native void UR_860D(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_8B30(long j16);

    public static final native void UR_8ED8(long j16, boolean z16, boolean z17);

    public static final native void UR_8F1F(long j16, float f16, boolean z16);

    public static final native boolean UR_9746(long ptr);

    public static final native BaseObjectDef UR_97F8(long ptr);

    public static final native BaseObjectDef UR_97FF(long ptr);

    public static final native void UR_99CE(long j16, boolean z16);

    public static final native byte[] UR_9ACE(long ptr);

    public static final native void UR_A25F(long j16, BaseObjectDef baseObjectDef);

    public static final native byte[] UR_A3CD(long ptr);

    public static final native boolean UR_A407(long ptr, int index);

    public static final native void UR_A91F(long j16, byte[] bArr);

    public static final native void UR_ADA4(long j16, float f16);

    public static final native boolean UR_AF69(long ptr, String clientId);

    public static final native void UR_B351(long j16);

    public static final native boolean UR_B566(long ptr);

    public static final BaseObjectDef UR_C() {
        return new k2();
    }

    public static final native boolean UR_C815(long ptr);

    public static final native void UR_C98A(long j16, byte[] bArr);

    public static final native void UR_CC61(long j16, byte[] bArr);

    public static final native void UR_D99E(long j16);

    public static final native void UR_DAED(long j16, boolean z16, int i16);

    public static final native void UR_E1AB(long j16, boolean z16);

    public static final native byte[] UR_E47E(long ptr);

    public static final native void UR_EC58(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_EDD3(long j16, String str, BaseObjectDef baseObjectDef);

    public static final native void UR_F7F6(long j16, BaseObjectDef baseObjectDef);

    public static final native BaseObjectDef UR_FA2F(long ptr);

    public static final native void UR_FF42(long j16, boolean z16);
}
