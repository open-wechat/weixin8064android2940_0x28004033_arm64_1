package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizFinderVideoPlayerPlugin;
import com.tencent.pigeon.biz_base.BizFinderVideoPlayersCallbackApi;
import com.tencent.pigeon.biz_base.BizTLPlayerInfo;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f330954d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BizTLPlayerInfo f330955e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f330956f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f330957g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f330958h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f330959i;

    public p(WeakReference weakReference, BizTLPlayerInfo bizTLPlayerInfo, String str, String str2, int i16, int i17) {
        this.f330954d = weakReference;
        this.f330955e = bizTLPlayerInfo;
        this.f330956f = str;
        this.f330957g = str2;
        this.f330958h = i16;
        this.f330959i = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BizFinderVideoPlayersCallbackApi bizFinderVideoPlayersCallbackApi;
        FlutterBizFinderVideoPlayerPlugin flutterBizFinderVideoPlayerPlugin = (FlutterBizFinderVideoPlayerPlugin) this.f330954d.get();
        if (flutterBizFinderVideoPlayerPlugin == null || (bizFinderVideoPlayersCallbackApi = flutterBizFinderVideoPlayerPlugin.f62137f) == null) {
            return;
        }
        Long playerId = this.f330955e.getPlayerId();
        kotlin.jvm.internal.o.d(playerId);
        long jLongValue = playerId.longValue();
        String str = this.f330956f;
        if (str == null) {
            str = "";
        }
        String str2 = this.f330957g;
        if (str2 == null) {
            str2 = "";
        }
        bizFinderVideoPlayersCallbackApi.onError(jLongValue, str, str2, this.f330958h, this.f330959i, o.f330949d);
    }
}
