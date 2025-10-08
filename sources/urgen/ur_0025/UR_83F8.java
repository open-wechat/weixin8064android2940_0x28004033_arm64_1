package urgen.ur_0025;

import b94.a5;
import b94.t3;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import com.tencent.unit_rc.BaseObjectDef;
import gf5.rb0;
import gf5.sb0;
import gf5.t00;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0015\u0010\u0016J(\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0007J \u0010\u000f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007J \u0010\u0012\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007J \u0010\u0014\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0004H\u0007\u00a8\u0006\u0017"}, d2 = {"Lurgen/ur_0025/UR_83F8;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "obj", "", "response", "", OpenSDKTool4Assistant.EXTRA_ERROR_CODE, WxaLiteAppInfo.KEY_EXTRA_DATA, "Loh5/f0;", "URB_ED05", "", "sessionId", "", "status", "URB_0828", "", "peakPower", "URB_FED7", "event", "URB_9453", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_83F8 {
    public static final UR_83F8 INSTANCE = new UR_83F8();

    private UR_83F8() {
    }

    public static final void URB_0828(BaseObjectDef obj, String sessionId, int i16) {
        o.g(obj, "obj");
        o.g(sessionId, "sessionId");
        sb0 sb0VarA = sb0.a(i16);
        o.d(sb0VarA);
        ((t3) obj).w(sessionId, sb0VarA);
    }

    public static final void URB_9453(BaseObjectDef obj, int i16, byte[] extraData) {
        rb0 rb0Var;
        o.g(obj, "obj");
        o.g(extraData, "extraData");
        switch (i16) {
            case 0:
                rb0Var = rb0.TingMusicChatBizEventUnknown;
                break;
            case 1:
                rb0Var = rb0.TingMusicChatBizEventFirstSpeaking;
                break;
            case 2:
                rb0Var = rb0.TingMusicChatBizEventListeningStatusChanged;
                break;
            case 3:
                rb0Var = rb0.TingMusicChatBizEventIsSpeakingChanged;
                break;
            case 4:
                rb0Var = rb0.TingMusicChatBizEventDidStartRecordingChanged;
                break;
            case 5:
                rb0Var = rb0.TingMusicChatBizEventRecordTimeTooShort;
                break;
            case 6:
                rb0Var = rb0.TingMusicChatBizEventRecordingNotStarted;
                break;
            case 7:
                rb0Var = rb0.TingMusicChatBizEventDisplayTextUpdated;
                break;
            default:
                rb0Var = null;
                break;
        }
        o.d(rb0Var);
        ((t3) obj).n0(rb0Var, extraData);
    }

    public static final void URB_ED05(BaseObjectDef obj, byte[] response, long j16, byte[] extraData) {
        o.g(obj, "obj");
        o.g(response, "response");
        o.g(extraData, "extraData");
        ((t3) obj).S((t00) a5.d(response, new t00()), j16, extraData);
    }

    public static final void URB_FED7(BaseObjectDef obj, String sessionId, float f16) {
        o.g(obj, "obj");
        o.g(sessionId, "sessionId");
        ((t3) obj).P(sessionId, f16);
    }
}
