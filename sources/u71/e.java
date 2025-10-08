package u71;

import android.content.Context;
import android.view.TextureView;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.BaseVideoView;
import t71.e0;

/* loaded from: classes14.dex */
public class e extends BaseVideoView {
    public TextureView getVideoTexture() {
        return (TextureView) this.f78771o;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.videoview.BaseVideoView
    public e0 t(Context context) {
        this.f78775s = 1;
        return new d(context);
    }
}
