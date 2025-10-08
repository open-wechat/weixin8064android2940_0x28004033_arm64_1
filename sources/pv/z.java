package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizFinderVideoPlayerPlugin;
import com.tencent.pigeon.biz_base.BizFinderVideoPlayersCallbackApi;
import com.tencent.pigeon.biz_base.BizTLPlayerInfo;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f331036d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BizTLPlayerInfo f331037e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f331038f;

    public z(WeakReference weakReference, BizTLPlayerInfo bizTLPlayerInfo, String str) {
        this.f331036d = weakReference;
        this.f331037e = bizTLPlayerInfo;
        this.f331038f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BizFinderVideoPlayersCallbackApi bizFinderVideoPlayersCallbackApi;
        FlutterBizFinderVideoPlayerPlugin flutterBizFinderVideoPlayerPlugin = (FlutterBizFinderVideoPlayerPlugin) this.f331036d.get();
        if (flutterBizFinderVideoPlayerPlugin == null || (bizFinderVideoPlayersCallbackApi = flutterBizFinderVideoPlayerPlugin.f62137f) == null) {
            return;
        }
        Long playerId = this.f331037e.getPlayerId();
        kotlin.jvm.internal.o.d(playerId);
        long jLongValue = playerId.longValue();
        String str = this.f331038f;
        if (str == null) {
            str = "";
        }
        bizFinderVideoPlayersCallbackApi.onVideoFirstFrameDraw(jLongValue, str, y.f331030d);
    }
}
