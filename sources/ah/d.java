package ah;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;

/* loaded from: classes11.dex */
public class d implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public float f3212d = 0.0f;

    /* renamed from: e, reason: collision with root package name */
    public float f3213e = 0.0f;

    /* renamed from: f, reason: collision with root package name */
    public int f3214f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f3215g = 0;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ WindowManager.LayoutParams f3216h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ WindowManager f3217i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f3218m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ o f3219n;

    public d(o oVar, WindowManager.LayoutParams layoutParams, WindowManager windowManager, int i16) {
        this.f3219n = oVar;
        this.f3216h = layoutParams;
        this.f3217i = windowManager;
        this.f3218m = i16;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        WindowManager.LayoutParams layoutParams = this.f3216h;
        if (action == 0) {
            this.f3212d = motionEvent.getX();
            this.f3213e = motionEvent.getY();
            this.f3214f = layoutParams.x;
            this.f3215g = layoutParams.y;
            return false;
        }
        if (action != 1) {
            if (action != 2) {
                return false;
            }
            float x16 = motionEvent.getX();
            float y16 = motionEvent.getY();
            layoutParams.x = (int) (layoutParams.x + ((x16 - this.f3212d) / 3.0f));
            layoutParams.y = (int) (layoutParams.y + ((y16 - this.f3213e) / 3.0f));
            if (view == null) {
                return false;
            }
            this.f3217i.updateViewLayout(view, layoutParams);
            return false;
        }
        int[] iArr = new int[2];
        int i16 = layoutParams.x;
        iArr[0] = i16;
        o oVar = this.f3219n;
        iArr[1] = i16 > (oVar.f3239a.widthPixels - oVar.f3243e.getWidth()) / 2 ? oVar.f3239a.widthPixels - oVar.f3243e.getWidth() : 0;
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofInt("trans", iArr));
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new c(this, view));
        valueAnimatorOfPropertyValuesHolder.setInterpolator(new AccelerateInterpolator());
        valueAnimatorOfPropertyValuesHolder.setDuration(180L).start();
        return Math.abs(layoutParams.x - this.f3214f) > 20 || Math.abs(layoutParams.y - this.f3215g) > 20;
    }
}
