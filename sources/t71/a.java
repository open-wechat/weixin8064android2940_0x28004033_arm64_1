package t71;

import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoTextureView;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.BaseVideoView;

/* loaded from: classes14.dex */
public class a implements m71.l {

    /* renamed from: a */
    public final /* synthetic */ AbstractVideoTextureView f361954a;

    public a(AbstractVideoTextureView abstractVideoTextureView) {
        this.f361954a = abstractVideoTextureView;
    }

    @Override // m71.l
    public boolean a(m71.e eVar, int i16, int i17) {
        Object[] objArr = {Integer.valueOf(i16), Integer.valueOf(i17)};
        int i18 = AbstractVideoTextureView.Q;
        AbstractVideoTextureView abstractVideoTextureView = this.f361954a;
        abstractVideoTextureView.d("onInfo [%d %d]", objArr);
        a0 a0Var = abstractVideoTextureView.f78754r;
        if (a0Var == null) {
            return false;
        }
        ((BaseVideoView) a0Var).u(i16, i17);
        return false;
    }
}
