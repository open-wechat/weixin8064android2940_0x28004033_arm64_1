package t71;

import android.widget.RelativeLayout;
import c71.h1;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoTextureView;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.BaseVideoView;
import java.util.Objects;

/* loaded from: classes14.dex */
public class l implements m71.m {

    /* renamed from: a */
    public final /* synthetic */ AbstractVideoTextureView f361977a;

    public l(AbstractVideoTextureView abstractVideoTextureView) {
        this.f361977a = abstractVideoTextureView;
    }

    @Override // m71.m
    public void a(m71.e eVar) {
        AbstractVideoTextureView abstractVideoTextureView = this.f361977a;
        m71.e eVar2 = abstractVideoTextureView.f78746g;
        if (eVar != eVar2 && eVar != null) {
            abstractVideoTextureView.g("another player callback, release now.[%s, %s]", eVar, eVar2);
            new g(abstractVideoTextureView, eVar).start();
            return;
        }
        abstractVideoTextureView.f78747h = true;
        abstractVideoTextureView.f78748i = eVar != null ? eVar.getVideoWidth() : 0;
        abstractVideoTextureView.f78749m = eVar != null ? eVar.getVideoHeight() : 0;
        abstractVideoTextureView.e("on prepared. size [%d, %d] mStartWhenPrepared %b ", Integer.valueOf(abstractVideoTextureView.f78748i), Integer.valueOf(abstractVideoTextureView.f78749m), Boolean.valueOf(abstractVideoTextureView.f78750n));
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) abstractVideoTextureView.getLayoutParams();
        layoutParams.addRule(13);
        abstractVideoTextureView.setLayoutParams(layoutParams);
        if (abstractVideoTextureView.f78748i == 0 || abstractVideoTextureView.f78749m == 0) {
            if (abstractVideoTextureView.f78750n) {
                abstractVideoTextureView.f78746g.start();
                abstractVideoTextureView.f78750n = false;
                abstractVideoTextureView.f78746g.a(abstractVideoTextureView.f78759w);
            }
        } else if (abstractVideoTextureView.f78750n) {
            abstractVideoTextureView.f78746g.start();
            abstractVideoTextureView.f78746g.a(abstractVideoTextureView.f78759w);
            abstractVideoTextureView.f78750n = false;
        }
        z zVar = abstractVideoTextureView.f78751o;
        if (zVar != null) {
            AbstractVideoView abstractVideoView = (AbstractVideoView) zVar;
            abstractVideoView.k("MicroMsg.Video.AbstractVideoView", "onPrepared startWhenPrepared[%b] seekTimeWhenPrepared[%d] isPrepared[%b]", Boolean.valueOf(abstractVideoView.f78776t), Integer.valueOf(abstractVideoView.f78777u), Boolean.valueOf(abstractVideoView.f78779w));
            abstractVideoView.f78779w = true;
            e0 e0Var = abstractVideoView.f78771o;
            if (e0Var != null) {
                e0Var.setOneTimeVideoTextureUpdateCallback(abstractVideoView);
            }
            abstractVideoView.setVideoTotalTime(abstractVideoView.getVideoDurationSec());
            if (!abstractVideoView.f78776t) {
                int i16 = abstractVideoView.f78777u;
                if (i16 >= 0) {
                    abstractVideoView.a(i16, false);
                }
            } else if (abstractVideoView.f78777u <= -1) {
                if (abstractVideoView.play()) {
                    abstractVideoView.f78782z.c(1000L, 1000L);
                }
            } else if (((BaseVideoView) abstractVideoView).j()) {
                abstractVideoView.play();
            } else {
                abstractVideoView.a(abstractVideoView.f78777u, abstractVideoView.f78776t);
            }
            abstractVideoView.f78777u = -1;
            abstractVideoView.f78776t = true;
            h1 h1Var = abstractVideoView.f78773q;
            if (h1Var != null) {
                h1Var.n(abstractVideoView.getSessionId(), abstractVideoView.getMediaId());
            }
            if (abstractVideoView.f78778v > 0) {
                Objects.toString(abstractVideoView.f78780x);
                abstractVideoView.A.c(5000L, 5000L);
            }
        }
    }
}
