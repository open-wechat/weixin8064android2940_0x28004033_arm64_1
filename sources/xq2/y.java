package xq2;

import com.tencent.mm.plugin.flutter.plugin.MegaVideoPlayerServicePlugin;
import com.tencent.pigeon.mega_video.MegaVideoPlayerCallbackApi;
import com.tencent.pigeon.mega_video.MegaVideoPlayerTextureInfo;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f427064d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MegaVideoPlayerTextureInfo f427065e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f427066f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f427067g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f427068h;

    public y(WeakReference weakReference, MegaVideoPlayerTextureInfo megaVideoPlayerTextureInfo, String str, int i16, int i17) {
        this.f427064d = weakReference;
        this.f427065e = megaVideoPlayerTextureInfo;
        this.f427066f = str;
        this.f427067g = i16;
        this.f427068h = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MegaVideoPlayerCallbackApi megaVideoPlayerCallbackApi;
        MegaVideoPlayerServicePlugin megaVideoPlayerServicePlugin = (MegaVideoPlayerServicePlugin) this.f427064d.get();
        if (megaVideoPlayerServicePlugin == null || (megaVideoPlayerCallbackApi = megaVideoPlayerServicePlugin.f129105f) == null) {
            return;
        }
        Long playerId = this.f427065e.getPlayerId();
        kotlin.jvm.internal.o.d(playerId);
        long jLongValue = playerId.longValue();
        String str = this.f427066f;
        if (str == null) {
            str = "";
        }
        megaVideoPlayerCallbackApi.onGetVideoSize(jLongValue, str, this.f427067g, this.f427068h, x.f427063d);
    }
}
