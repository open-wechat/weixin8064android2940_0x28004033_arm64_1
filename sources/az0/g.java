package az0;

import android.animation.AnimatorSet;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerViewContainer;

/* loaded from: classes10.dex */
public final class g extends x {

    /* renamed from: f */
    public AnimatorSet f10399f;

    /* renamed from: g */
    public AnimatorSet f10400g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(zy0.a pcContext) {
        super(pcContext);
        kotlin.jvm.internal.o.g(pcContext, "pcContext");
    }

    @Override // az0.x
    public String c() {
        return "MicroMsg.LivePhotoPlayAniPc";
    }

    @Override // az0.x
    public void h() {
        super.h();
        boolean zK = ((p) a(p.class)).k();
        f("pause >> isPlaying: " + zK);
        if (zK) {
            k();
        }
    }

    @Override // az0.x
    public void j() {
        super.j();
        AnimatorSet animatorSet = this.f10399f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.f10400g;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
    }

    public final void k() {
        f("aniToThumbView");
        ThumbPlayerViewContainer thumbPlayerViewContainer = ((p) a(p.class)).f10414g;
        if (thumbPlayerViewContainer == null) {
            kotlin.jvm.internal.o.o("tpPlayerView");
            throw null;
        }
        FrameLayout frameLayout = ((p) a(p.class)).f10413f;
        if (frameLayout == null) {
            kotlin.jvm.internal.o.o("videoViewContainer");
            throw null;
        }
        this.f10400g = new AnimatorSet();
        frameLayout.post(new f(thumbPlayerViewContainer, this, frameLayout));
    }
}
