package qw2;

import android.os.Parcelable;
import com.tencent.mm.feature.gamelive.GameLiveCommonService$IPCLiveControlData;
import com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$LiveMemberInfoListPayload;
import com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$LiveMemberInfoPayload;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes8.dex */
public final class d0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ n1 f340587d;

    public d0(n1 n1Var) {
        this.f340587d = n1Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        ArrayList arrayList = new ArrayList();
        Parcelable parcelable = ((GameLiveCommonService$IPCLiveControlData) obj).f63188g;
        kotlin.jvm.internal.o.e(parcelable, "null cannot be cast to non-null type com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService.LiveMemberInfoListPayload");
        List<GameLiveAppbrandEventService$LiveMemberInfoPayload> list = ((GameLiveAppbrandEventService$LiveMemberInfoListPayload) parcelable).f133570d;
        kotlin.jvm.internal.o.e(list, "null cannot be cast to non-null type kotlin.collections.List<com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService.LiveMemberInfoPayload>");
        for (GameLiveAppbrandEventService$LiveMemberInfoPayload gameLiveAppbrandEventService$LiveMemberInfoPayload : list) {
            arrayList.add(ph5.c1.j(new oh5.l("nickname", gameLiveAppbrandEventService$LiveMemberInfoPayload.f133571d), new oh5.l("rewardAmountInHeat", Integer.valueOf(gameLiveAppbrandEventService$LiveMemberInfoPayload.f133572e))));
        }
        i51.e eVar = (i51.e) this.f340587d;
        eVar.getClass();
        HashMap map = new HashMap(1);
        map.put("memberList", arrayList);
        eVar.f267002a.a(eVar.f267003b, eVar.f267004c.r("ok", map));
    }
}
