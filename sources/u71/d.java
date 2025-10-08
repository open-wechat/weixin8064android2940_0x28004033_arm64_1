package u71;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoTextureView;
import o71.x;

/* loaded from: classes8.dex */
public class d extends AbstractVideoTextureView {
    public d(Context context) {
        super(context, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoTextureView
    public m71.e b() {
        return new x(new Handler(Looper.getMainLooper()));
    }
}
