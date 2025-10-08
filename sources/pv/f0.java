package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizFinderVideoPlayerPlugin;
import com.tencent.pigeon.biz_base.BizFinderVideoPlayersCallbackApi;
import com.tencent.pigeon.biz_base.BizTLPlayerInfo;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public final class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f330866d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BizTLPlayerInfo f330867e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f330868f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Boolean f330869g;

    public f0(WeakReference weakReference, BizTLPlayerInfo bizTLPlayerInfo, String str, Boolean bool) {
        this.f330866d = weakReference;
        this.f330867e = bizTLPlayerInfo;
        this.f330868f = str;
        this.f330869g = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BizFinderVideoPlayersCallbackApi bizFinderVideoPlayersCallbackApi;
        FlutterBizFinderVideoPlayerPlugin flutterBizFinderVideoPlayerPlugin = (FlutterBizFinderVideoPlayerPlugin) this.f330866d.get();
        if (flutterBizFinderVideoPlayerPlugin == null || (bizFinderVideoPlayersCallbackApi = flutterBizFinderVideoPlayerPlugin.f62137f) == null) {
            return;
        }
        Long playerId = this.f330867e.getPlayerId();
        kotlin.jvm.internal.o.d(playerId);
        long jLongValue = playerId.longValue();
        String str = this.f330868f;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        Boolean bool = this.f330869g;
        bizFinderVideoPlayersCallbackApi.onVideoWaiting(jLongValue, str2, bool != null ? bool.booleanValue() : false, e0.f330858d);
    }
}
