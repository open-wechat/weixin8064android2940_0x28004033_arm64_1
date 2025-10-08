package np0;

import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.voice.MCVoiceInputLayout;
import rq0.b7;

/* loaded from: classes6.dex */
public final class b0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f313069d;

    public b0(d dVar) {
        this.f313069d = dVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        b7 b7Var = (b7) obj;
        b7.f347805d.getClass();
        if ((b7Var == b7.f347808g || b7Var == b7.f347810i) && go0.c.e().f254740b) {
            MCVoiceInputLayout narrationLayout$plugin_mj_template_release = this.f313069d.getNarrationLayout$plugin_mj_template_release();
            narrationLayout$plugin_mj_template_release.performHapticFeedback(0, 2);
            narrationLayout$plugin_mj_template_release.C(false);
        }
    }
}
