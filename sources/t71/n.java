package t71;

import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoTextureView;

/* loaded from: classes14.dex */
public class n implements m71.f {

    /* renamed from: a */
    public final /* synthetic */ AbstractVideoTextureView f361979a;

    public n(AbstractVideoTextureView abstractVideoTextureView) {
        this.f361979a = abstractVideoTextureView;
    }

    @Override // m71.f
    public void a(m71.e eVar, int i16) {
        Object[] objArr = {Integer.valueOf(i16)};
        int i17 = AbstractVideoTextureView.Q;
        AbstractVideoTextureView abstractVideoTextureView = this.f361979a;
        abstractVideoTextureView.d("onBufferingUpdate percent[%d]", objArr);
        abstractVideoTextureView.f78758v = i16;
    }
}
