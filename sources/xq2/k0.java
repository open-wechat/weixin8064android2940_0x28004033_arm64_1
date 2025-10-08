package xq2;

import com.tencent.mm.plugin.flutter.plugin.MegaVideoPlayerServicePlugin;
import com.tencent.pigeon.mega_video.MegaVideoPlayerCallbackApi;
import com.tencent.pigeon.mega_video.MegaVideoPlayerTextureInfo;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public final class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f427005d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MegaVideoPlayerTextureInfo f427006e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f427007f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Boolean f427008g;

    public k0(WeakReference weakReference, MegaVideoPlayerTextureInfo megaVideoPlayerTextureInfo, String str, Boolean bool) {
        this.f427005d = weakReference;
        this.f427006e = megaVideoPlayerTextureInfo;
        this.f427007f = str;
        this.f427008g = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MegaVideoPlayerCallbackApi megaVideoPlayerCallbackApi;
        MegaVideoPlayerServicePlugin megaVideoPlayerServicePlugin = (MegaVideoPlayerServicePlugin) this.f427005d.get();
        if (megaVideoPlayerServicePlugin == null || (megaVideoPlayerCallbackApi = megaVideoPlayerServicePlugin.f129105f) == null) {
            return;
        }
        Long playerId = this.f427006e.getPlayerId();
        kotlin.jvm.internal.o.d(playerId);
        long jLongValue = playerId.longValue();
        String str = this.f427007f;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        Boolean bool = this.f427008g;
        megaVideoPlayerCallbackApi.onBufferStart(jLongValue, str2, bool != null ? bool.booleanValue() : false, j0.f427003d);
    }
}
