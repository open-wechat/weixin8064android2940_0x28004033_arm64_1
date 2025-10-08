package xq2;

import com.tencent.mm.plugin.flutter.plugin.MegaVideoPlayerServicePlugin;
import com.tencent.pigeon.mega_video.MegaVideoPlayerCallbackApi;
import com.tencent.pigeon.mega_video.MegaVideoPlayerTextureInfo;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f427050d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MegaVideoPlayerTextureInfo f427051e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f427052f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f427053g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f427054h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f427055i;

    public u(WeakReference weakReference, MegaVideoPlayerTextureInfo megaVideoPlayerTextureInfo, String str, String str2, int i16, int i17) {
        this.f427050d = weakReference;
        this.f427051e = megaVideoPlayerTextureInfo;
        this.f427052f = str;
        this.f427053g = str2;
        this.f427054h = i16;
        this.f427055i = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MegaVideoPlayerCallbackApi megaVideoPlayerCallbackApi;
        MegaVideoPlayerServicePlugin megaVideoPlayerServicePlugin = (MegaVideoPlayerServicePlugin) this.f427050d.get();
        if (megaVideoPlayerServicePlugin == null || (megaVideoPlayerCallbackApi = megaVideoPlayerServicePlugin.f129105f) == null) {
            return;
        }
        Long playerId = this.f427051e.getPlayerId();
        kotlin.jvm.internal.o.d(playerId);
        long jLongValue = playerId.longValue();
        String str = this.f427052f;
        if (str == null) {
            str = "";
        }
        String str2 = this.f427053g;
        if (str2 == null) {
            str2 = "";
        }
        megaVideoPlayerCallbackApi.onError(jLongValue, str, str2, this.f427054h, this.f427055i, t.f427049d);
    }
}
