package ke1;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;

/* loaded from: classes14.dex */
public final class b extends v {

    /* renamed from: w */
    public static final /* synthetic */ int f288791w = 0;

    public b(Context context) {
        super(context);
        super.setId(R.id.z2);
        setBackgroundResource(R.color.a9e);
        setOnClickListener(new a(this));
    }

    public void h() {
        d(true);
    }

    public void i() {
        if (this.f288821r) {
            clearAnimation();
            this.f288821r = false;
        }
        if (this.f288820q) {
            return;
        }
        if (this.f288810d == null) {
            setVisibility(8);
            return;
        }
        Runnable runnable = this.f288823t;
        if (runnable != null) {
            ((s) runnable).run();
            this.f288823t = null;
        }
        this.f288810d.onShow(this);
        clearAnimation();
        setVisibility(0);
        this.f288820q = true;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.a1);
        this.f288818o.startAnimation(animationLoadAnimation);
        startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.z));
        animationLoadAnimation.setAnimationListener(new l(this));
    }

    @Override // ke1.v, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        if (!isShown()) {
            super.onMeasure(i16, i17);
            return;
        }
        int measuredHeight = (getParent() == null || !(getParent() instanceof ViewGroup)) ? 0 : ((ViewGroup) getParent()).getMeasuredHeight();
        if (measuredHeight > 0) {
            g(i16, View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        } else {
            super.onMeasure(i16, i17);
        }
    }

    @Override // ke1.v
    public void setHeader(String str) {
        super.setHeader(str);
    }

    @Override // android.view.View
    public void setId(int i16) {
    }
}
