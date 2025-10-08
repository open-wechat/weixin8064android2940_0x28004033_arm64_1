package ri4;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.websearch.view.CircleToSearchCropperView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.WxImageView;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.o;
import oh5.n;
import s65.x;

/* loaded from: classes3.dex */
public final class k extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f346407d;

    /* renamed from: e, reason: collision with root package name */
    public RectF f346408e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f346409f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f346410g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f346411h;

    /* renamed from: i, reason: collision with root package name */
    public float f346412i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        oh5.h.a(f.f346401d);
        this.f346407d = oh5.h.a(e.f346400d);
        this.f346409f = oh5.h.a(new d(this));
        this.f346410g = oh5.h.a(new b(this));
        this.f346411h = oh5.h.a(new j(this));
    }

    public final void I3(boolean z16) {
        RectF rectF = this.f346408e;
        if (rectF != null) {
            float imageWidth = J3().getImageWidth();
            float imageHeight = J3().getImageHeight();
            float width = J3().getWidth();
            float height = J3().getHeight();
            m2.j("MicroMsg.CircleToSearchPreviewUIC", "onAdjust img:" + imageWidth + '|' + imageHeight + " ; iv:" + width + '|' + height, null);
            float f16 = width / imageWidth;
            e0 e0Var = new e0();
            e0Var.f292774d = ((height - this.f346412i) / ((float) 2)) - ((rectF.centerY() / imageHeight) * (imageHeight * f16));
            float f17 = rectF.left * f16;
            float f18 = rectF.top * f16;
            float f19 = e0Var.f292774d;
            RectF rectF2 = new RectF(f17, f18 + f19, rectF.right * f16, (rectF.bottom * f16) + f19);
            float f26 = rectF2.top;
            if (f26 < 0.0f) {
                float f27 = -f26;
                rectF2.top = f26 + f27;
                rectF2.bottom += f27;
                e0Var.f292774d += f27;
            }
            float fA = x.a(getContext(), 16.0f);
            rectF2.left = Math.max(fA, rectF2.left);
            rectF2.top = Math.max(fA, rectF2.top);
            rectF2.right = Math.min(width - fA, rectF2.right);
            rectF2.bottom = Math.min(height - fA, rectF2.bottom);
            oh5.g gVar = this.f346410g;
            if (((CircleToSearchCropperView) ((n) gVar).getValue()) == null) {
                return;
            }
            if (z16) {
                float f28 = J3().getImageViewMatrixScale().x;
                PointF imageViewMatrixTranslation = J3().getImageViewMatrixTranslation();
                float f29 = imageViewMatrixTranslation != null ? imageViewMatrixTranslation.y : 0.0f;
                RectF f171679g = ((CircleToSearchCropperView) ((n) gVar).getValue()).getF171679g();
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(250L);
                valueAnimatorOfFloat.addUpdateListener(new a(this, f171679g, rectF2, f28, f16, f29, e0Var));
                valueAnimatorOfFloat.start();
                return;
            }
            WxImageView wxImageViewJ3 = J3();
            Matrix matrix = new Matrix();
            matrix.setScale(f16, f16);
            matrix.postTranslate(0.0f, e0Var.f292774d);
            wxImageViewJ3.setImageViewMatrix(matrix);
            CircleToSearchCropperView circleToSearchCropperView = (CircleToSearchCropperView) ((n) gVar).getValue();
            circleToSearchCropperView.getClass();
            circleToSearchCropperView.f171679g = rectF2;
            circleToSearchCropperView.postInvalidate();
        }
    }

    public final WxImageView J3() {
        return (WxImageView) ((n) this.f346411h).getValue();
    }
}
