package f03;

import android.content.res.Resources;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f224833d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f224834e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f224835f;

    public i(View view, e eVar, di5.a aVar) {
        this.f224833d = view;
        this.f224834e = eVar;
        this.f224835f = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        View view = this.f224833d;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(view.getContext(), R.anim.f34724e1);
        animationLoadAnimation.setInterpolator(new DecelerateInterpolator());
        animationLoadAnimation.setDuration(200L);
        di5.a aVar = this.f224835f;
        e eVar = this.f224834e;
        animationLoadAnimation.setAnimationListener(new h(eVar, view, aVar));
        eVar.f224811b = animationLoadAnimation;
        view.startAnimation(animationLoadAnimation);
    }
}
