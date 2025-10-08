package wf;

import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.maas.base.Rect2;
import com.tencent.maas.base.Vec2;
import com.tencent.maas.handlebox.view.RenderViewContainer;
import kotlin.jvm.internal.o;
import oh5.f0;
import tf.d;
import tf.e;

/* loaded from: classes6.dex */
public final class a extends d {

    /* renamed from: a */
    public final /* synthetic */ RenderViewContainer f391532a;

    public a(RenderViewContainer renderViewContainer) {
        this.f391532a = renderViewContainer;
    }

    @Override // tf.d
    public void a(Rect2 curRect, Vec2 scale, float f16) {
        f0 f0Var;
        o.g(curRect, "curRect");
        o.g(scale, "scale");
        RenderViewContainer renderViewContainer = this.f391532a;
        renderViewContainer.getClass();
        e.a("RenderViewContainer", "showBorder rect origin: " + curRect.getOrigin() + ", size:" + curRect.getSize() + ", scale:" + scale + ", rotation:" + f16);
        ImageView imageView = renderViewContainer.f29552e;
        if (imageView == null) {
            f0Var = null;
        } else {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = (int) curRect.getSize().f29312x;
            layoutParams2.height = (int) curRect.getSize().f29313y;
            layoutParams2.setMargins((int) curRect.getOrigin().f29312x, (int) curRect.getOrigin().f29313y, 0, 0);
            imageView.setLayoutParams(layoutParams2);
            ImageView imageView2 = renderViewContainer.f29552e;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadii(new float[]{8.0f, 8.0f, 8.0f, 8.0f, 0.0f, 0.0f, 0.0f, 0.0f});
            gradientDrawable.setStroke(3, -16711936);
            ImageView imageView3 = new ImageView(renderViewContainer.getContext());
            renderViewContainer.f29552e = imageView3;
            imageView3.setImageDrawable(gradientDrawable);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) curRect.getSize().f29312x, (int) curRect.getSize().f29313y);
            layoutParams3.setMargins((int) curRect.getOrigin().f29312x, (int) curRect.getOrigin().f29313y, 0, 0);
            renderViewContainer.addView(renderViewContainer.f29552e, layoutParams3);
            ImageView imageView4 = renderViewContainer.f29552e;
            if (imageView4 != null) {
                imageView4.setVisibility(0);
            }
        }
        ImageView imageView5 = renderViewContainer.f29552e;
        if (imageView5 == null) {
            return;
        }
        imageView5.setRotation(-((float) Math.toDegrees(f16)));
    }
}
