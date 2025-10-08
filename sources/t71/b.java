package t71;

import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoTextureView;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes14.dex */
public class b implements m71.g {

    /* renamed from: a */
    public final /* synthetic */ AbstractVideoTextureView f361955a;

    public b(AbstractVideoTextureView abstractVideoTextureView) {
        this.f361955a = abstractVideoTextureView;
    }

    @Override // m71.g
    public void a(m71.e eVar) {
        int i16 = AbstractVideoTextureView.Q;
        AbstractVideoTextureView abstractVideoTextureView = this.f361955a;
        abstractVideoTextureView.e("video on completion", new Object[0]);
        abstractVideoTextureView.f78757u = x8.i1();
        z zVar = abstractVideoTextureView.f78751o;
        if (zVar != null) {
            zVar.onCompletion();
        }
    }
}
