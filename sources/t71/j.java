package t71;

import android.widget.RelativeLayout;
import c71.h1;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoTextureView;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView;

/* loaded from: classes14.dex */
public class j implements m71.q {

    /* renamed from: a */
    public final /* synthetic */ AbstractVideoTextureView f361975a;

    public j(AbstractVideoTextureView abstractVideoTextureView) {
        this.f361975a = abstractVideoTextureView;
    }

    @Override // m71.q
    public void a(m71.e eVar, int i16, int i17) {
        m71.e eVar2;
        AbstractVideoTextureView abstractVideoTextureView = this.f361975a;
        try {
            eVar2 = abstractVideoTextureView.f78746g;
        } catch (Exception e16) {
            Object[] objArr = {Integer.valueOf(i16), Integer.valueOf(i17)};
            int i18 = AbstractVideoTextureView.Q;
            abstractVideoTextureView.f(e16, "on video size changed error[%d, %d]", objArr);
        }
        if (eVar != eVar2) {
            abstractVideoTextureView.g("another player on video size changed, return now.[%s, %s]", eVar, eVar2);
            return;
        }
        abstractVideoTextureView.f78748i = eVar.getVideoWidth();
        abstractVideoTextureView.f78749m = eVar.getVideoHeight();
        abstractVideoTextureView.e("on size change size:( " + abstractVideoTextureView.f78748i + " , " + abstractVideoTextureView.f78749m + " )", new Object[0]);
        z zVar = abstractVideoTextureView.f78751o;
        if (zVar != null) {
            int i19 = abstractVideoTextureView.f78748i;
            int i26 = abstractVideoTextureView.f78749m;
            AbstractVideoView abstractVideoView = (AbstractVideoView) zVar;
            abstractVideoView.k("MicroMsg.Video.AbstractVideoView", "on get video size [%d, %d]", Integer.valueOf(i19), Integer.valueOf(i26));
            h1 h1Var = abstractVideoView.f78773q;
            if (h1Var != null) {
                h1Var.J(abstractVideoView.getSessionId(), abstractVideoView.getMediaId(), i19, i26);
            }
        }
        int i27 = AbstractVideoTextureView.Q;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) abstractVideoTextureView.getLayoutParams();
        layoutParams.addRule(13);
        abstractVideoTextureView.setLayoutParams(layoutParams);
    }
}
