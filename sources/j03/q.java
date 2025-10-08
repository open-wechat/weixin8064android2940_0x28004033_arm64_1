package j03;

import com.tencent.mm.plugin.lite.media.album.LiteAppAlbumView;
import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;

/* loaded from: classes10.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f275364d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f275365e;

    public q(r rVar, Map map) {
        this.f275365e = rVar;
        this.f275364d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        LiteAppAlbumView liteAppAlbumView = (LiteAppAlbumView) this.f275365e.f275366d.F;
        liteAppAlbumView.getClass();
        Map map = this.f275364d;
        if (map != null) {
            m2.j("MicroMsg.LiteAppAlbumView", "onAlbumChange" + map, null);
            MethodChannel methodChannel = liteAppAlbumView.f135496f;
            if (methodChannel != null) {
                methodChannel.invokeMethod("onAlbumChange", map);
            }
        }
    }
}
