package pv;

import android.os.Bundle;
import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizFinderLivePlayerPlugin;
import com.tencent.pigeon.biz_base.BizFinderLivePlayersCallbackApi;
import com.tencent.pigeon.biz_base.BizTLPlayerInfo;
import com.tencent.pigeon.biz_base.FinderLivePlayInfo;
import com.tencent.rtmp.ITXLivePlayListener;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public final class l implements ITXLivePlayListener {

    /* renamed from: d */
    public final /* synthetic */ FlutterBizFinderLivePlayerPlugin f330910d;

    /* renamed from: e */
    public final /* synthetic */ BizTLPlayerInfo f330911e;

    /* renamed from: f */
    public final /* synthetic */ FinderLivePlayInfo f330912f;

    public l(FlutterBizFinderLivePlayerPlugin flutterBizFinderLivePlayerPlugin, BizTLPlayerInfo bizTLPlayerInfo, FinderLivePlayInfo finderLivePlayInfo) {
        this.f330910d = flutterBizFinderLivePlayerPlugin;
        this.f330911e = bizTLPlayerInfo;
        this.f330912f = finderLivePlayInfo;
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onNetStatus(Bundle bundle) {
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onPlayEvent(int i16, Bundle bundle) {
        BizFinderLivePlayersCallbackApi bizFinderLivePlayersCallbackApi;
        BizTLPlayerInfo bizTLPlayerInfo = this.f330911e;
        FlutterBizFinderLivePlayerPlugin flutterBizFinderLivePlayerPlugin = this.f330910d;
        if (i16 != 2003) {
            if (i16 != 2006) {
                if (i16 == 2103 && (bizFinderLivePlayersCallbackApi = flutterBizFinderLivePlayerPlugin.f62125e) != null) {
                    Long playerId = bizTLPlayerInfo.getPlayerId();
                    kotlin.jvm.internal.o.d(playerId);
                    bizFinderLivePlayersCallbackApi.onPlayWarningReconnect(playerId.longValue(), k.f330902d);
                    return;
                }
                return;
            }
            BizFinderLivePlayersCallbackApi bizFinderLivePlayersCallbackApi2 = flutterBizFinderLivePlayerPlugin.f62125e;
            if (bizFinderLivePlayersCallbackApi2 != null) {
                Long playerId2 = bizTLPlayerInfo.getPlayerId();
                kotlin.jvm.internal.o.d(playerId2);
                bizFinderLivePlayersCallbackApi2.onPlayEnd(playerId2.longValue(), j.f330893d);
                return;
            }
            return;
        }
        BizFinderLivePlayersCallbackApi bizFinderLivePlayersCallbackApi3 = flutterBizFinderLivePlayerPlugin.f62125e;
        if (bizFinderLivePlayersCallbackApi3 != null) {
            Long playerId3 = bizTLPlayerInfo.getPlayerId();
            kotlin.jvm.internal.o.d(playerId3);
            bizFinderLivePlayersCallbackApi3.onRecFirstFrame(playerId3.longValue(), i.f330887d);
        }
        Map map = g.f330874a;
        String finder_object_id = this.f330912f.getFinder_object_id();
        if (finder_object_id == null) {
            finder_object_id = "";
        }
        if (finder_object_id.length() == 0) {
            return;
        }
        HashMap map2 = (HashMap) g.f330874a;
        if (!map2.containsKey(finder_object_id)) {
            map2.put(finder_object_id, new HashMap());
        }
        Map map3 = (Map) map2.get(finder_object_id);
        if (map3 != null) {
            map3.put("playstatus", 1);
        }
    }
}
