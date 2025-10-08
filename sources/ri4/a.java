package ri4;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.tencent.mm.plugin.websearch.view.CircleToSearchCropperView;
import com.tencent.mm.ui.base.WxImageView;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes3.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ k f346389d;

    /* renamed from: e */
    public final /* synthetic */ RectF f346390e;

    /* renamed from: f */
    public final /* synthetic */ RectF f346391f;

    /* renamed from: g */
    public final /* synthetic */ float f346392g;

    /* renamed from: h */
    public final /* synthetic */ float f346393h;

    /* renamed from: i */
    public final /* synthetic */ float f346394i;

    /* renamed from: m */
    public final /* synthetic */ e0 f346395m;

    public a(k kVar, RectF rectF, RectF rectF2, float f16, float f17, float f18, e0 e0Var) {
        this.f346389d = kVar;
        this.f346390e = rectF;
        this.f346391f = rectF2;
        this.f346392g = f16;
        this.f346393h = f17;
        this.f346394i = f18;
        this.f346395m = e0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = f16 != null ? f16.floatValue() : 0.0f;
        k kVar = this.f346389d;
        WxImageView wxImageViewJ3 = kVar.J3();
        Matrix matrix = new Matrix();
        float f17 = this.f346393h;
        float f18 = this.f346392g;
        float f19 = f18 + ((f17 - f18) * fFloatValue);
        float f26 = this.f346395m.f292774d;
        float f27 = this.f346394i;
        matrix.setScale(f19, f19);
        matrix.postTranslate(0.0f, f27 + ((f26 - f27) * fFloatValue));
        wxImageViewJ3.setImageViewMatrix(matrix);
        RectF rect = this.f346391f;
        RectF rectF = this.f346390e;
        if (rectF != null) {
            float f28 = rectF.left;
            float f29 = f28 + ((rect.left - f28) * fFloatValue);
            float f36 = rectF.top;
            float f37 = f36 + ((rect.top - f36) * fFloatValue);
            float f38 = rectF.right;
            float f39 = f38 + ((rect.right - f38) * fFloatValue);
            float f46 = rectF.bottom;
            rect = new RectF(f29, f37, f39, f46 + ((rect.bottom - f46) * fFloatValue));
        }
        CircleToSearchCropperView circleToSearchCropperView = (CircleToSearchCropperView) ((n) kVar.f346410g).getValue();
        circleToSearchCropperView.getClass();
        o.g(rect, "rect");
        circleToSearchCropperView.f171679g = rect;
        circleToSearchCropperView.postInvalidate();
    }
}
