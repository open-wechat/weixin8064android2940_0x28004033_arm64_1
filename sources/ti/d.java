package ti;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import com.tencent.matrix.trace.view.FloatFrameView;

/* loaded from: classes11.dex */
public class d implements View.OnTouchListener {

    /* renamed from: d */
    public float f364645d = 0.0f;

    /* renamed from: e */
    public float f364646e = 0.0f;

    /* renamed from: f */
    public int f364647f = 0;

    /* renamed from: g */
    public int f364648g = 0;

    /* renamed from: h */
    public final /* synthetic */ FloatFrameView f364649h;

    /* renamed from: i */
    public final /* synthetic */ i f364650i;

    public d(i iVar, FloatFrameView floatFrameView) {
        this.f364650i = iVar;
        this.f364649h = floatFrameView;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View.OnClickListener onClickListener;
        int action = motionEvent.getAction();
        i iVar = this.f364650i;
        if (action == 0) {
            this.f364645d = motionEvent.getX();
            this.f364646e = motionEvent.getY();
            WindowManager.LayoutParams layoutParams = iVar.f364661b;
            this.f364647f = layoutParams.x;
            this.f364648g = layoutParams.y;
        } else if (action == 1) {
            int[] iArr = new int[2];
            int i16 = iVar.f364661b.x;
            iArr[0] = i16;
            int i17 = iVar.f364665f.widthPixels;
            iArr[1] = i16 > i17 / 2 ? i17 - this.f364649h.getWidth() : 0;
            ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofInt("trans", iArr));
            valueAnimatorOfPropertyValuesHolder.addUpdateListener(new c(this, view));
            valueAnimatorOfPropertyValuesHolder.setInterpolator(new AccelerateInterpolator());
            valueAnimatorOfPropertyValuesHolder.setDuration(180L).start();
            WindowManager.LayoutParams layoutParams2 = iVar.f364661b;
            int i18 = layoutParams2.x;
            int i19 = layoutParams2.y;
            if (Math.abs(i18 - this.f364647f) <= 20 && Math.abs(i19 - this.f364648g) <= 20 && (onClickListener = iVar.f364664e) != null) {
                onClickListener.onClick(view);
            }
        } else if (action == 2) {
            float x16 = motionEvent.getX();
            float y16 = motionEvent.getY();
            WindowManager.LayoutParams layoutParams3 = iVar.f364661b;
            layoutParams3.x = (int) (layoutParams3.x + ((x16 - this.f364645d) / 3.0f));
            layoutParams3.y = (int) (layoutParams3.y + ((y16 - this.f364646e) / 3.0f));
            if (view != null) {
                iVar.f364660a.updateViewLayout(view, layoutParams3);
            }
        }
        return true;
    }
}
