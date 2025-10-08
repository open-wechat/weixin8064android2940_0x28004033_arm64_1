package b25;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.tencent.mm.plugin.media.live.LivePlayButton;
import hl.z0;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t f11394d;

    public g(t tVar) {
        this.f11394d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/media/chat/live/ChatLiveBottomBarLayer$attach$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = this.f11394d;
        tVar.S();
        z0 z0Var = tVar.f11429v;
        if (z0Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        LivePlayButton livePlayButtonC = z0Var.c();
        livePlayButtonC.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - livePlayButtonC.f139791h >= livePlayButtonC.f139792i) {
            livePlayButtonC.f139791h = jCurrentTimeMillis;
            livePlayButtonC.performHapticFeedback(1, 2);
        }
        z0 z0Var2 = tVar.f11429v;
        if (z0Var2 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        LivePlayButton livePlayButtonC2 = z0Var2.c();
        livePlayButtonC2.clearAnimation();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(livePlayButtonC2, (Property<LivePlayButton, Float>) View.SCALE_X, 1.0f, 0.9f);
        objectAnimatorOfFloat.setDuration(150L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(livePlayButtonC2, (Property<LivePlayButton, Float>) View.SCALE_Y, 1.0f, 0.9f);
        objectAnimatorOfFloat2.setDuration(150L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(livePlayButtonC2, (Property<LivePlayButton, Float>) View.SCALE_X, 0.9f, 0.9f);
        objectAnimatorOfFloat3.setDuration(50L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(livePlayButtonC2, (Property<LivePlayButton, Float>) View.SCALE_X, 0.9f, 1.0f);
        objectAnimatorOfFloat4.setDuration(150L);
        objectAnimatorOfFloat4.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(livePlayButtonC2, (Property<LivePlayButton, Float>) View.SCALE_Y, 0.9f, 1.0f);
        objectAnimatorOfFloat5.setDuration(150L);
        objectAnimatorOfFloat5.setInterpolator(new AccelerateDecelerateInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat5);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playSequentially(animatorSet, objectAnimatorOfFloat3, animatorSet2);
        animatorSet3.start();
        tVar.b0();
        a25.a.f808c++;
        ie0.a.h(this, "com/tencent/mm/ui/media/chat/live/ChatLiveBottomBarLayer$attach$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
