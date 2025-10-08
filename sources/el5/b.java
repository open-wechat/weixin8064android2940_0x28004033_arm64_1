package el5;

import android.animation.ValueAnimator;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import me.imid.swipebacklayout.lib.SwipeBackLayout;

/* loaded from: classes14.dex */
public class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SwipeBackLayout f222016d;

    public b(SwipeBackLayout swipeBackLayout) {
        this.f222016d = swipeBackLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        SwipeBackLayout swipeBackLayout = this.f222016d;
        if (swipeBackLayout.f304388g == null) {
            return;
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        CopyOnWriteArrayList copyOnWriteArrayList = swipeBackLayout.f304393o;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        Iterator it = swipeBackLayout.f304393o.iterator();
        while (it.hasNext()) {
            ((e) it.next()).c(swipeBackLayout.f304388g, swipeBackLayout.f304391m + ((int) fFloatValue), swipeBackLayout.f304392n + ((int) swipeBackLayout.D));
        }
    }
}
