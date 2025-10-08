package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizFinderVideoPlayerPlugin;
import com.tencent.pigeon.biz_base.BizFinderVideoPlayersCallbackApi;
import com.tencent.pigeon.biz_base.BizTLPlayerInfo;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f330975d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BizTLPlayerInfo f330976e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f330977f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f330978g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f330979h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f330980i;

    public r(WeakReference weakReference, BizTLPlayerInfo bizTLPlayerInfo, String str, int i16, int i17, int i18) {
        this.f330975d = weakReference;
        this.f330976e = bizTLPlayerInfo;
        this.f330977f = str;
        this.f330978g = i16;
        this.f330979h = i17;
        this.f330980i = i18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BizFinderVideoPlayersCallbackApi bizFinderVideoPlayersCallbackApi;
        FlutterBizFinderVideoPlayerPlugin flutterBizFinderVideoPlayerPlugin = (FlutterBizFinderVideoPlayerPlugin) this.f330975d.get();
        if (flutterBizFinderVideoPlayerPlugin == null || (bizFinderVideoPlayersCallbackApi = flutterBizFinderVideoPlayerPlugin.f62137f) == null) {
            return;
        }
        Long playerId = this.f330976e.getPlayerId();
        kotlin.jvm.internal.o.d(playerId);
        long jLongValue = playerId.longValue();
        String str = this.f330977f;
        if (str == null) {
            str = "";
        }
        bizFinderVideoPlayersCallbackApi.onGetVideoPlayFps(jLongValue, str, this.f330978g, this.f330979h, this.f330980i, q.f330966d);
    }
}
