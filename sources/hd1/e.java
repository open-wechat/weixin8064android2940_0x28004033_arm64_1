package hd1;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.BaseVideoView;
import kotlin.jvm.internal.o;
import t71.e0;

/* loaded from: classes14.dex */
public final class e extends BaseVideoView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context) {
        super(context);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.videoview.BaseVideoView
    public e0 t(Context context) {
        o.g(context, "context");
        this.f78775s = 2;
        return new d(context);
    }
}
