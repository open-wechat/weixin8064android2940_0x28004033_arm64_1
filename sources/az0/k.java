package az0;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerViewContainer;
import com.tencent.mm.pluginsdk.ui.tools.r3;

/* loaded from: classes10.dex */
public final class k implements r3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f10405d;

    public k(p pVar) {
        this.f10405d = pVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
        this.f10405d.f("onGetVideoSize >> width " + i16 + " height: " + i17);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
        StringBuilder sb6 = new StringBuilder("onCompletion ");
        p pVar = this.f10405d;
        sb6.append(pVar.f10421n);
        pVar.f(sb6.toString());
        ThumbPlayerViewContainer thumbPlayerViewContainer = pVar.f10414g;
        if (thumbPlayerViewContainer == null) {
            kotlin.jvm.internal.o.o("tpPlayerView");
            throw null;
        }
        thumbPlayerViewContainer.stop();
        ((w) pVar.a(w.class)).f10446k = false;
        if (pVar.f10421n) {
            return;
        }
        ((g) pVar.a(g.class)).k();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onError(int i16, int i17) {
        this.f10405d.e("onError " + i16 + ' ' + i17);
        fs4.m.f233264a.a("play_local_live_photo", -2, 0L, "what: " + i16 + " extra: " + i17);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onPrepared() {
        StringBuilder sb6 = new StringBuilder("onPrepared isPaused:");
        p pVar = this.f10405d;
        sb6.append(pVar.f10421n);
        sb6.append(" isMuted: ");
        ThumbPlayerViewContainer thumbPlayerViewContainer = pVar.f10414g;
        if (thumbPlayerViewContainer == null) {
            kotlin.jvm.internal.o.o("tpPlayerView");
            throw null;
        }
        sb6.append(thumbPlayerViewContainer.getF164616z());
        pVar.f(sb6.toString());
        if (pVar.f10421n) {
            return;
        }
        ThumbPlayerViewContainer thumbPlayerViewContainer2 = pVar.f10414g;
        if (thumbPlayerViewContainer2 == null) {
            kotlin.jvm.internal.o.o("tpPlayerView");
            throw null;
        }
        thumbPlayerViewContainer2.start();
        g gVar = (g) pVar.a(g.class);
        gVar.f("aniToPlayView");
        ThumbPlayerViewContainer thumbPlayerViewContainer3 = ((p) gVar.a(p.class)).f10414g;
        if (thumbPlayerViewContainer3 == null) {
            kotlin.jvm.internal.o.o("tpPlayerView");
            throw null;
        }
        FrameLayout frameLayout = ((p) gVar.a(p.class)).f10413f;
        if (frameLayout == null) {
            kotlin.jvm.internal.o.o("videoViewContainer");
            throw null;
        }
        thumbPlayerViewContainer3.setVisibility(0);
        frameLayout.post(new d(gVar, thumbPlayerViewContainer3, frameLayout));
        boolean z16 = ((w) pVar.a(w.class)).f10446k;
        pVar.f("start isLongClickToPlay: " + z16);
        if (!z16) {
            FrameLayout frameLayout2 = pVar.f10413f;
            if (frameLayout2 == null) {
                kotlin.jvm.internal.o.o("videoViewContainer");
                throw null;
            }
            frameLayout2.performHapticFeedback(4);
        }
        fs4.m.b(fs4.m.f233264a, "play_local_live_photo", 0, 0L, null, 12, null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public int p(int i16, int i17) {
        this.f10405d.f("onPlayTime >> playTime " + i16 + " videoTime: " + i17);
        return 0;
    }
}
