package f03;

import android.content.res.Resources;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f224839d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f224840e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f224841f;

    public k(View view, e eVar, di5.a aVar) {
        this.f224839d = view;
        this.f224840e = eVar;
        this.f224841f = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        View view = this.f224839d;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(view.getContext(), R.anim.f34723e0);
        animationLoadAnimation.setInterpolator(new DecelerateInterpolator());
        animationLoadAnimation.setDuration(200L);
        di5.a aVar = this.f224841f;
        e eVar = this.f224840e;
        animationLoadAnimation.setAnimationListener(new j(eVar, aVar));
        View view2 = this.f224839d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/lite/keyboard/KeyboardAnimation$showWithAnimation$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/lite/keyboard/KeyboardAnimation$showWithAnimation$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        eVar.f224811b = animationLoadAnimation;
        view.startAnimation(animationLoadAnimation);
    }
}
