package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizFinderVideoPlayerPlugin;
import com.tencent.pigeon.biz_base.BizFinderVideoPlayersCallbackApi;
import com.tencent.pigeon.biz_base.BizTLPlayerInfo;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public final class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f330833d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BizTLPlayerInfo f330834e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f330835f;

    public b0(WeakReference weakReference, BizTLPlayerInfo bizTLPlayerInfo, String str) {
        this.f330833d = weakReference;
        this.f330834e = bizTLPlayerInfo;
        this.f330835f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BizFinderVideoPlayersCallbackApi bizFinderVideoPlayersCallbackApi;
        FlutterBizFinderVideoPlayerPlugin flutterBizFinderVideoPlayerPlugin = (FlutterBizFinderVideoPlayerPlugin) this.f330833d.get();
        if (flutterBizFinderVideoPlayerPlugin == null || (bizFinderVideoPlayersCallbackApi = flutterBizFinderVideoPlayerPlugin.f62137f) == null) {
            return;
        }
        Long playerId = this.f330834e.getPlayerId();
        kotlin.jvm.internal.o.d(playerId);
        long jLongValue = playerId.longValue();
        String str = this.f330835f;
        if (str == null) {
            str = "";
        }
        bizFinderVideoPlayersCallbackApi.onVideoPause(jLongValue, str, a0.f330826d);
    }
}
