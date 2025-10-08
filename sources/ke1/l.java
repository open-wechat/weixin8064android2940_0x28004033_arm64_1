package ke1;

import android.view.animation.Animation;
import com.tencent.mm.R;

/* loaded from: classes14.dex */
public class l implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f288804a;

    public l(v vVar) {
        this.f288804a = vVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        v vVar = this.f288804a;
        vVar.setBackgroundResource(R.color.a0z);
        vVar.f288820q = false;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
