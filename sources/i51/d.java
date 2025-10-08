package i51;

import bv4.n0;
import com.tencent.mm.feature.gamelive.GameLiveCommonService$IPCLiveControlData;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$LiveTopicPayload;
import com.tencent.mm.sdk.platformtools.z9;
import j20.q;
import j20.u;
import j20.x;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import qw2.d0;
import qw2.m0;
import qw2.r1;
import qw2.v0;

/* loaded from: classes8.dex */
public class d extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1032;
    public static final String NAME = "gameLiveInfoControl";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        f fVar;
        c0 c0Var = (c0) lVar;
        switch (jSONObject.optInt("action", 0)) {
            case 1:
                fVar = f.WAGameLiveInfoControlActionEnableInfo;
                break;
            case 2:
                fVar = f.WAGameLiveInfoControlActionDisableInfo;
                break;
            case 3:
                fVar = f.WAGameLiveInfoControlActionGetCurrentRoomMemberInfo;
                break;
            case 4:
                fVar = f.WAGameLiveInfoControlActionGetCurrentRoomInfo;
                break;
            case 5:
                fVar = f.WAGameLiveInfoControlActionEnableMic;
                break;
            case 6:
                fVar = f.WAGameLiveInfoControlActionDisableMic;
                break;
            case 7:
                fVar = f.WAGameLiveInfoControlActionGetCurrentMicState;
                break;
            case 8:
                fVar = f.WAGameLiveInfoControlActionEnableMicInfo;
                break;
            case 9:
                fVar = f.WAGameLiveInfoControlActionDisableMicInfo;
                break;
            case 10:
                fVar = f.WAGameLiveInfoControlActionSetTopic;
                break;
            default:
                fVar = f.WAGameLiveInfoControlActionUnknow;
                break;
        }
        switch (fVar) {
            case WAGameLiveInfoControlActionUnknow:
                c0Var.a(i16, o("fail:invalid data,unknown action"));
                break;
            case WAGameLiveInfoControlActionEnableInfo:
                ((u) ((x) n0.c(x.class))).getClass();
                u.f276170g.putBoolean("disableLiveInfo", false);
                c0Var.a(i16, o("ok"));
                break;
            case WAGameLiveInfoControlActionDisableInfo:
                ((u) ((x) n0.c(x.class))).getClass();
                u.f276170g.putBoolean("disableLiveInfo", true);
                c0Var.a(i16, o("ok"));
                break;
            case WAGameLiveInfoControlActionGetCurrentRoomMemberInfo:
                r1 r1Var = (r1) n0.c(r1.class);
                e eVar = new e(this, c0Var, i16);
                ((v0) r1Var).getClass();
                com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new GameLiveCommonService$IPCLiveControlData(j20.l.f276148p, null, 0, null, 14, null), q.class, new d0(eVar));
                break;
            case WAGameLiveInfoControlActionGetCurrentRoomInfo:
                r1 r1Var2 = (r1) n0.c(r1.class);
                d$$a d__a = new d$$a(this, c0Var, i16);
                ((v0) r1Var2).getClass();
                com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new GameLiveCommonService$IPCLiveControlData(j20.l.f276149q, null, 0, null, 14, null), q.class, new qw2.c0(d__a));
                break;
            case WAGameLiveInfoControlActionEnableMic:
                ((v0) ((r1) n0.c(r1.class))).ma(Boolean.TRUE);
                c0Var.a(i16, o("ok"));
                break;
            case WAGameLiveInfoControlActionDisableMic:
                ((v0) ((r1) n0.c(r1.class))).ma(Boolean.FALSE);
                c0Var.a(i16, o("ok"));
                break;
            case WAGameLiveInfoControlActionGetCurrentMicState:
                HashMap map = new HashMap(1);
                map.put("mute", Boolean.valueOf(!Boolean.valueOf(((v0) ((r1) n0.c(r1.class))).f340652g).booleanValue()));
                c0Var.a(i16, r("ok", map));
                break;
            case WAGameLiveInfoControlActionEnableMicInfo:
                ((v0) ((r1) n0.c(r1.class))).sa(Boolean.TRUE, jSONObject.optInt("duration", 0));
                c0Var.a(i16, o("ok"));
                break;
            case WAGameLiveInfoControlActionDisableMicInfo:
                ((v0) ((r1) n0.c(r1.class))).sa(Boolean.FALSE, 0);
                c0Var.a(i16, o("ok"));
                break;
            case WAGameLiveInfoControlActionSetTopic:
                String topic = jSONObject.optString("topic");
                r1 r1Var3 = (r1) n0.c(r1.class);
                d$$b d__b = new d$$b(this, c0Var, i16);
                ((v0) r1Var3).getClass();
                o.g(topic, "topic");
                com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new GameLiveCommonService$IPCLiveControlData(j20.l.f276158z, null, 0, new GameLiveAppbrandEventService$LiveTopicPayload(topic, false, null), 6, null), q.class, new m0(d__b));
                break;
        }
    }
}
