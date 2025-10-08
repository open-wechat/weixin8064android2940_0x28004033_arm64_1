package t71;

import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoTextureView;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView;

/* loaded from: classes14.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AbstractVideoTextureView f361972d;

    public h(AbstractVideoTextureView abstractVideoTextureView) {
        this.f361972d = abstractVideoTextureView;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractVideoTextureView abstractVideoTextureView = this.f361972d;
        try {
            abstractVideoTextureView.f78746g.setSurface(abstractVideoTextureView.f78745f);
            abstractVideoTextureView.f78746g.prepareAsync();
            abstractVideoTextureView.f78749m = abstractVideoTextureView.f78746g.getVideoHeight();
            abstractVideoTextureView.f78748i = abstractVideoTextureView.f78746g.getVideoWidth();
            abstractVideoTextureView.setMute(abstractVideoTextureView.L);
            float f16 = abstractVideoTextureView.P;
            if (f16 <= 0.0f) {
                return;
            }
            abstractVideoTextureView.P = f16;
            m71.e eVar = abstractVideoTextureView.f78746g;
            if (eVar != null) {
                eVar.e(f16);
            }
        } catch (Exception e16) {
            int i16 = AbstractVideoTextureView.Q;
            abstractVideoTextureView.f(e16, "prepare async error path", new Object[0]);
            z zVar = abstractVideoTextureView.f78751o;
            if (zVar != null) {
                ((AbstractVideoView) zVar).n(-1, -1);
            }
        }
    }
}
