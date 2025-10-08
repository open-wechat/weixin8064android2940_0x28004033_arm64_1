package uj;

import android.animation.Animator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import com.tencent.mm.sdk.platformtools.m2;
import gk.u;

/* loaded from: classes13.dex */
public class c extends f {

    /* renamed from: c, reason: collision with root package name */
    public ValueAnimator f373343c;

    /* renamed from: d, reason: collision with root package name */
    public final u f373344d;

    /* renamed from: e, reason: collision with root package name */
    public float f373345e;

    /* renamed from: f, reason: collision with root package name */
    public float f373346f;

    /* renamed from: g, reason: collision with root package name */
    public float f373347g;

    /* renamed from: h, reason: collision with root package name */
    public Rect f373348h;

    /* renamed from: l, reason: collision with root package name */
    public Animator.AnimatorListener f373352l;

    /* renamed from: k, reason: collision with root package name */
    public long f373351k = 0;

    /* renamed from: j, reason: collision with root package name */
    public final Matrix f373350j = new Matrix();

    /* renamed from: i, reason: collision with root package name */
    public final RectF f373349i = new RectF();

    public c(u uVar) {
        this.f373344d = uVar;
    }

    public void a() {
        this.f373359b = false;
        this.f373358a = true;
        ValueAnimator valueAnimator = this.f373343c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public void b() {
        m2.j("MicroMsg.CropActionUpAnim", "[play]", null);
        if (this.f373358a) {
            this.f373359b = false;
            this.f373358a = false;
            ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("scale", 1.0f, this.f373345e), PropertyValuesHolder.ofFloat("deltaX", 0.0f, this.f373346f), PropertyValuesHolder.ofFloat("deltaY", 0.0f, this.f373347g), PropertyValuesHolder.ofFloat("background_alpha", 0.0f, 255.0f));
            this.f373343c = valueAnimatorOfPropertyValuesHolder;
            valueAnimatorOfPropertyValuesHolder.addUpdateListener(new a(this));
            this.f373343c.addListener(new b(this));
            this.f373343c.setInterpolator(new LinearInterpolator());
            this.f373343c.setDuration(200);
            this.f373343c.setStartDelay(this.f373351k);
            this.f373343c.start();
        }
    }
}
