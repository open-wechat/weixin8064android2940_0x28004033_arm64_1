package urgen.ur_0025;

import b94.p1;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b%\u0010&J\b\u0010\u0003\u001a\u00020\u0002H\u0007J9\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0015\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0087 J\u0011\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0087 J\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0087 J\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0087 J\u001b\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0087 J\u001b\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0087 J\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0087 J\u001b\u0010 \u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010\"\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010$\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a8\u0006'"}, d2 = {"Lurgen/ur_0025/UR_882D;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "appId", "", "appName", "player", "miniHelper", "nowplayingHelper", "UR_21C5", "createInfo", "UR_C4D2", "", "ptr", "UR_0C69", "UR_4ADC", "", "UR_384C", "UR_F14F", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "UR_5E17", "UR_0857", "task", "UR_605F", "UR_8A7B", "UR_77DB", "UR_ACB1", "UR_A4E2", "minimizeModule", "UR_9C0B", "nowPlayingModule", "UR_99D2", "audioFocus", "UR_4F23", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_882D {
    public static final UR_882D INSTANCE = new UR_882D();

    private UR_882D() {
    }

    public static final native void UR_0857(long j16, BaseObjectDef baseObjectDef);

    public static final native BaseObjectDef UR_0C69(long ptr);

    public static final native BaseObjectDef UR_21C5(int appId, String appName, BaseObjectDef player, BaseObjectDef miniHelper, BaseObjectDef nowplayingHelper);

    public static final native byte[] UR_384C(long ptr);

    public static final native long UR_4ADC(long ptr);

    public static final native void UR_4F23(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_5E17(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_605F(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_77DB(long j16, BaseObjectDef baseObjectDef);

    public static final native BaseObjectDef UR_8A7B(long ptr);

    public static final native void UR_99D2(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_9C0B(long j16, BaseObjectDef baseObjectDef);

    public static final native BaseObjectDef UR_A4E2(long ptr);

    public static final native BaseObjectDef UR_ACB1(long ptr);

    public static final BaseObjectDef UR_C() {
        return new p1();
    }

    public static final native BaseObjectDef UR_C4D2(BaseObjectDef createInfo);

    public static final native BaseObjectDef UR_F14F(long ptr);
}
