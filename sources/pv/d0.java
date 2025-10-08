package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizFinderVideoPlayerPlugin;
import com.tencent.pigeon.biz_base.BizFinderVideoPlayersCallbackApi;
import com.tencent.pigeon.biz_base.BizTLPlayerInfo;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f330850d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BizTLPlayerInfo f330851e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f330852f;

    public d0(WeakReference weakReference, BizTLPlayerInfo bizTLPlayerInfo, String str) {
        this.f330850d = weakReference;
        this.f330851e = bizTLPlayerInfo;
        this.f330852f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BizFinderVideoPlayersCallbackApi bizFinderVideoPlayersCallbackApi;
        FlutterBizFinderVideoPlayerPlugin flutterBizFinderVideoPlayerPlugin = (FlutterBizFinderVideoPlayerPlugin) this.f330850d.get();
        if (flutterBizFinderVideoPlayerPlugin == null || (bizFinderVideoPlayersCallbackApi = flutterBizFinderVideoPlayerPlugin.f62137f) == null) {
            return;
        }
        Long playerId = this.f330851e.getPlayerId();
        kotlin.jvm.internal.o.d(playerId);
        long jLongValue = playerId.longValue();
        String str = this.f330852f;
        if (str == null) {
            str = "";
        }
        bizFinderVideoPlayersCallbackApi.onVideoPlay(jLongValue, str, c0.f330841d);
    }
}
