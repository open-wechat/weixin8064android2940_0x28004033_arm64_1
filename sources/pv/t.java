package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizFinderVideoPlayerPlugin;
import com.tencent.pigeon.biz_base.BizFinderVideoPlayersCallbackApi;
import com.tencent.pigeon.biz_base.BizTLPlayerInfo;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f330994d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BizTLPlayerInfo f330995e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f330996f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f330997g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f330998h;

    public t(WeakReference weakReference, BizTLPlayerInfo bizTLPlayerInfo, String str, int i16, int i17) {
        this.f330994d = weakReference;
        this.f330995e = bizTLPlayerInfo;
        this.f330996f = str;
        this.f330997g = i16;
        this.f330998h = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BizFinderVideoPlayersCallbackApi bizFinderVideoPlayersCallbackApi;
        FlutterBizFinderVideoPlayerPlugin flutterBizFinderVideoPlayerPlugin = (FlutterBizFinderVideoPlayerPlugin) this.f330994d.get();
        if (flutterBizFinderVideoPlayerPlugin == null || (bizFinderVideoPlayersCallbackApi = flutterBizFinderVideoPlayerPlugin.f62137f) == null) {
            return;
        }
        Long playerId = this.f330995e.getPlayerId();
        kotlin.jvm.internal.o.d(playerId);
        long jLongValue = playerId.longValue();
        String str = this.f330996f;
        if (str == null) {
            str = "";
        }
        bizFinderVideoPlayersCallbackApi.onGetVideoSize(jLongValue, str, this.f330997g, this.f330998h, s.f330988d);
    }
}
