package t71;

import android.view.Surface;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoTextureView;

/* loaded from: classes14.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Surface f361958d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractVideoTextureView f361959e;

    public e(AbstractVideoTextureView abstractVideoTextureView, Surface surface) {
        this.f361959e = abstractVideoTextureView;
        this.f361958d = surface;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractVideoTextureView abstractVideoTextureView = this.f361959e;
        Surface surface = this.f361958d;
        if (surface != null) {
            try {
                if (surface.isValid()) {
                    Object[] objArr = {Integer.valueOf(surface.hashCode())};
                    int i16 = AbstractVideoTextureView.Q;
                    abstractVideoTextureView.e("release surface [%d]", objArr);
                    surface.release();
                }
            } catch (Exception e16) {
                int i17 = AbstractVideoTextureView.Q;
                abstractVideoTextureView.f(e16, "release Surface error", new Object[0]);
            }
        }
    }
}
