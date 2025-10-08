package u71;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoTextureView;
import o71.p0;

/* loaded from: classes8.dex */
public final class a extends AbstractVideoTextureView {
    public a(Context context) {
        super(context, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoTextureView
    public m71.e b() {
        return new p0(new Handler(Looper.getMainLooper()));
    }
}
