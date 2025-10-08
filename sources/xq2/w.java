package xq2;

import com.tencent.mm.plugin.flutter.plugin.MegaVideoPlayerServicePlugin;
import com.tencent.pigeon.mega_video.MegaVideoPlayerCallbackApi;
import com.tencent.pigeon.mega_video.MegaVideoPlayerTextureInfo;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public final class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f427057d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MegaVideoPlayerTextureInfo f427058e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f427059f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f427060g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f427061h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f427062i;

    public w(WeakReference weakReference, MegaVideoPlayerTextureInfo megaVideoPlayerTextureInfo, String str, int i16, int i17, int i18) {
        this.f427057d = weakReference;
        this.f427058e = megaVideoPlayerTextureInfo;
        this.f427059f = str;
        this.f427060g = i16;
        this.f427061h = i17;
        this.f427062i = i18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MegaVideoPlayerCallbackApi megaVideoPlayerCallbackApi;
        MegaVideoPlayerServicePlugin megaVideoPlayerServicePlugin = (MegaVideoPlayerServicePlugin) this.f427057d.get();
        if (megaVideoPlayerServicePlugin == null || (megaVideoPlayerCallbackApi = megaVideoPlayerServicePlugin.f129105f) == null) {
            return;
        }
        Long playerId = this.f427058e.getPlayerId();
        kotlin.jvm.internal.o.d(playerId);
        long jLongValue = playerId.longValue();
        String str = this.f427059f;
        if (str == null) {
            str = "";
        }
        megaVideoPlayerCallbackApi.onGetVideoPlayFps(jLongValue, str, this.f427060g, this.f427061h, this.f427062i, v.f427056d);
    }
}
