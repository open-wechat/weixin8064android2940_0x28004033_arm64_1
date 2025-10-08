package lu;

import android.os.Bundle;
import com.tencent.mm.feature.brandecs.flutter.FlutterBrsFinderLivePlayerPlugin;
import com.tencent.pigeon.biz_base.BizFinderLivePlayersCallbackApi;
import com.tencent.pigeon.biz_base.BizTLPlayerInfo;
import com.tencent.pigeon.biz_base.FinderLivePlayInfo;
import com.tencent.rtmp.ITXLivePlayListener;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class k implements ITXLivePlayListener {

    /* renamed from: d */
    public final /* synthetic */ FlutterBrsFinderLivePlayerPlugin f300539d;

    /* renamed from: e */
    public final /* synthetic */ BizTLPlayerInfo f300540e;

    /* renamed from: f */
    public final /* synthetic */ FinderLivePlayInfo f300541f;

    public k(FlutterBrsFinderLivePlayerPlugin flutterBrsFinderLivePlayerPlugin, BizTLPlayerInfo bizTLPlayerInfo, FinderLivePlayInfo finderLivePlayInfo) {
        this.f300539d = flutterBrsFinderLivePlayerPlugin;
        this.f300540e = bizTLPlayerInfo;
        this.f300541f = finderLivePlayInfo;
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onNetStatus(Bundle bundle) {
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onPlayEvent(int i16, Bundle bundle) {
        BizFinderLivePlayersCallbackApi bizFinderLivePlayersCallbackApi;
        BizTLPlayerInfo bizTLPlayerInfo = this.f300540e;
        FlutterBrsFinderLivePlayerPlugin flutterBrsFinderLivePlayerPlugin = this.f300539d;
        if (i16 != 2003) {
            if (i16 != 2006) {
                if (i16 == 2103 && (bizFinderLivePlayersCallbackApi = flutterBrsFinderLivePlayerPlugin.f62110e) != null) {
                    Long playerId = bizTLPlayerInfo.getPlayerId();
                    o.d(playerId);
                    bizFinderLivePlayersCallbackApi.onPlayWarningReconnect(playerId.longValue(), j.f300538d);
                    return;
                }
                return;
            }
            BizFinderLivePlayersCallbackApi bizFinderLivePlayersCallbackApi2 = flutterBrsFinderLivePlayerPlugin.f62110e;
            if (bizFinderLivePlayersCallbackApi2 != null) {
                Long playerId2 = bizTLPlayerInfo.getPlayerId();
                o.d(playerId2);
                bizFinderLivePlayersCallbackApi2.onPlayEnd(playerId2.longValue(), i.f300537d);
                return;
            }
            return;
        }
        BizFinderLivePlayersCallbackApi bizFinderLivePlayersCallbackApi3 = flutterBrsFinderLivePlayerPlugin.f62110e;
        if (bizFinderLivePlayersCallbackApi3 != null) {
            Long playerId3 = bizTLPlayerInfo.getPlayerId();
            o.d(playerId3);
            bizFinderLivePlayersCallbackApi3.onRecFirstFrame(playerId3.longValue(), h.f300536d);
        }
        Map map = f.f300534a;
        String finder_object_id = this.f300541f.getFinder_object_id();
        if (finder_object_id == null) {
            finder_object_id = "";
        }
        if (finder_object_id.length() == 0) {
            return;
        }
        HashMap map2 = (HashMap) f.f300534a;
        if (!map2.containsKey(finder_object_id)) {
            map2.put(finder_object_id, new HashMap());
        }
        Map map3 = (Map) map2.get(finder_object_id);
        if (map3 != null) {
            map3.put("playstatus", 1);
        }
    }
}
