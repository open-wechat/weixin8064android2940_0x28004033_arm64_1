package c82;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import kotlin.jvm.internal.o;
import y72.g;
import y72.m;
import y72.n;

/* loaded from: classes13.dex */
public final class a extends b82.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context);
        o.g(context, "context");
    }

    @Override // b82.a
    public void k() {
        ViewGroup viewGroup = this.f13031q;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ViewGroup viewGroup2 = this.f13031q;
        ViewParent parent = viewGroup2 != null ? viewGroup2.getParent() : null;
        ViewGroup viewGroup3 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup3 != null) {
            viewGroup3.addView(this.f13028n, new FrameLayout.LayoutParams((int) (x() * s().width()), (int) (x() * s().height())));
        }
    }

    @Override // b82.a
    public Rect m() {
        return new Rect(0, 0, (int) (x() * s().width()), (int) (x() * s().height()));
    }

    @Override // b82.a
    public Rect n() {
        n nVar = this.f13030p;
        o.d(nVar);
        return nVar.f432762i;
    }

    @Override // b82.a
    public View o() {
        Context context = this.f13021d;
        RoundedCornerFrameLayout roundedCornerFrameLayout = new RoundedCornerFrameLayout(context);
        roundedCornerFrameLayout.setRadius(context.getResources().getDimension(R.dimen.f36550dv));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        n nVar = this.f13030p;
        g gVar = nVar instanceof g ? (g) nVar : null;
        if (gVar != null) {
            View view = gVar.f432726j;
            o.e(view, "null cannot be cast to non-null type android.widget.ImageView");
            imageView.setImageDrawable(((ImageView) view).getDrawable());
        }
        roundedCornerFrameLayout.addView(imageView, layoutParams);
        return roundedCornerFrameLayout;
    }

    @Override // b82.b, b82.a, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator p06) {
        o.g(p06, "p0");
        super.onAnimationEnd(p06);
        m.f432745a.d();
    }

    @Override // b82.a
    public void p() {
        ViewGroup viewGroup = this.f13031q;
        ViewParent parent = viewGroup != null ? viewGroup.getParent() : null;
        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup2 != null) {
            viewGroup2.removeView(this.f13028n);
        }
    }

    @Override // b82.a
    public String r() {
        return "SwitchInImageDirector";
    }

    public final float x() {
        ViewGroup viewGroup = this.f13031q;
        if (viewGroup == null) {
            return 1.0f;
        }
        o.d(viewGroup);
        float height = viewGroup.getHeight() / s().height();
        o.d(this.f13031q);
        float width = r1.getWidth() / s().width();
        return width < height ? height : width;
    }
}
