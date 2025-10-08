package qw2;

import com.tencent.mm.feature.gamelive.GameLiveCommonService$IPCLiveControlData;
import com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$LiveTopicPayload;

/* loaded from: classes8.dex */
public final class f1 implements s00.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a1 f340593a;

    public f1(a1 a1Var) {
        this.f340593a = a1Var;
    }

    public void a(boolean z16, String str) {
        j20.o oVar = (j20.o) this.f340593a;
        oVar.getClass();
        GameLiveAppbrandEventService$LiveTopicPayload gameLiveAppbrandEventService$LiveTopicPayload = new GameLiveAppbrandEventService$LiveTopicPayload("", z16, str);
        com.tencent.mm.ipcinvoker.r rVar = oVar.f276161a;
        if (rVar != null) {
            rVar.a(new GameLiveCommonService$IPCLiveControlData(j20.l.f276158z, null, 0, gameLiveAppbrandEventService$LiveTopicPayload, 6, null));
        }
    }
}
