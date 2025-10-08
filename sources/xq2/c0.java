package xq2;

import com.tencent.mm.plugin.flutter.plugin.MegaVideoPlayerServicePlugin;
import com.tencent.pigeon.mega_video.MegaVideoPlayerCallbackApi;
import com.tencent.pigeon.mega_video.MegaVideoPlayerTextureInfo;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public final class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f426972d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MegaVideoPlayerTextureInfo f426973e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f426974f;

    public c0(WeakReference weakReference, MegaVideoPlayerTextureInfo megaVideoPlayerTextureInfo, String str) {
        this.f426972d = weakReference;
        this.f426973e = megaVideoPlayerTextureInfo;
        this.f426974f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MegaVideoPlayerCallbackApi megaVideoPlayerCallbackApi;
        MegaVideoPlayerServicePlugin megaVideoPlayerServicePlugin = (MegaVideoPlayerServicePlugin) this.f426972d.get();
        if (megaVideoPlayerServicePlugin == null || (megaVideoPlayerCallbackApi = megaVideoPlayerServicePlugin.f129105f) == null) {
            return;
        }
        Long playerId = this.f426973e.getPlayerId();
        kotlin.jvm.internal.o.d(playerId);
        long jLongValue = playerId.longValue();
        String str = this.f426974f;
        if (str == null) {
            str = "";
        }
        megaVideoPlayerCallbackApi.onPlayEnd(jLongValue, str, b0.f426970d);
    }
}
