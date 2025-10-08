package qw2;

import com.tencent.mm.feature.gamelive.GameLiveCommonService$IPCLiveControlData;
import com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$LiveMemberInfoListPayload;
import com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$LiveMemberInfoPayload;
import java.util.ArrayList;
import java.util.List;
import pp2.m4;
import wq4.is1;

/* loaded from: classes3.dex */
public final class e1 implements m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z0 f340590a;

    public e1(z0 z0Var) {
        this.f340590a = z0Var;
    }

    @Override // pp2.m4
    public void a(Object obj) {
        List<is1> list = (List) obj;
        kotlin.jvm.internal.o.e(list, "null cannot be cast to non-null type kotlin.collections.List<com.tencent.mm.protocal.protobuf.FinderLiveMemberListInfo>");
        ArrayList arrayList = new ArrayList();
        for (is1 is1Var : list) {
            GameLiveAppbrandEventService$LiveMemberInfoPayload gameLiveAppbrandEventService$LiveMemberInfoPayload = new GameLiveAppbrandEventService$LiveMemberInfoPayload(null, 0);
            gameLiveAppbrandEventService$LiveMemberInfoPayload.f133571d = is1Var.getString(0);
            gameLiveAppbrandEventService$LiveMemberInfoPayload.f133572e = is1Var.getInteger(1);
            arrayList.add(gameLiveAppbrandEventService$LiveMemberInfoPayload);
        }
        GameLiveAppbrandEventService$LiveMemberInfoListPayload gameLiveAppbrandEventService$LiveMemberInfoListPayload = new GameLiveAppbrandEventService$LiveMemberInfoListPayload(null);
        gameLiveAppbrandEventService$LiveMemberInfoListPayload.f133570d = arrayList;
        j20.p pVar = (j20.p) this.f340590a;
        pVar.getClass();
        com.tencent.mm.ipcinvoker.r rVar = pVar.f276162a;
        if (rVar != null) {
            rVar.a(new GameLiveCommonService$IPCLiveControlData(j20.l.f276139d, null, 0, gameLiveAppbrandEventService$LiveMemberInfoListPayload, 6, null));
        }
    }
}
