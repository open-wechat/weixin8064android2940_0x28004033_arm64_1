package gw4;

import android.animation.ValueAnimator;
import android.view.ViewPropertyAnimator;

/* loaded from: classes9.dex */
public class m extends j {
    @Override // gw4.b
    public b j(a aVar) {
        if (((ViewPropertyAnimator) this.f256665g.get()) != null) {
            this.f256642e = aVar;
        }
        return this;
    }

    @Override // gw4.j, gw4.b
    public void k() {
        System.currentTimeMillis();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f);
        ViewPropertyAnimator viewPropertyAnimator = (ViewPropertyAnimator) this.f256665g.get();
        Runnable runnable = this.f256640c;
        if (runnable != null) {
            this.f256638a.put(valueAnimatorOfFloat, runnable);
            this.f256640c = null;
        }
        Runnable runnable2 = this.f256641d;
        if (runnable2 != null) {
            this.f256639b.put(valueAnimatorOfFloat, runnable2);
            this.f256641d = null;
        }
        viewPropertyAnimator.setListener(new k(this, valueAnimatorOfFloat));
        if (this.f256642e != null) {
            viewPropertyAnimator.setUpdateListener(new l(this));
        }
        viewPropertyAnimator.start();
    }
}
