package t71;

import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoTextureView;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView;

/* loaded from: classes14.dex */
public class c implements m71.j {

    /* renamed from: a */
    public final /* synthetic */ AbstractVideoTextureView f361956a;

    public c(AbstractVideoTextureView abstractVideoTextureView) {
        this.f361956a = abstractVideoTextureView;
    }

    @Override // m71.j
    public boolean a(m71.e eVar, int i16, int i17) {
        int i18 = AbstractVideoTextureView.Q;
        AbstractVideoTextureView abstractVideoTextureView = this.f361956a;
        abstractVideoTextureView.g("Error: " + i16 + "," + i17, new Object[0]);
        z zVar = abstractVideoTextureView.f78751o;
        if (zVar == null) {
            return true;
        }
        ((AbstractVideoView) zVar).n(i16, i17);
        return true;
    }
}
