package m83;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f303413d;

    public e(g gVar) {
        this.f303413d = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationX;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator duration;
        g gVar = this.f303413d;
        TextView textView = gVar.f303428f;
        if (textView != null) {
            textView.setVisibility(4);
        }
        WeImageView weImageView = gVar.f303424b;
        if (weImageView != null) {
            weImageView.setVisibility(0);
        }
        WeImageView weImageView2 = gVar.f303424b;
        if (weImageView2 != null) {
            weImageView2.clearAnimation();
        }
        int i16 = -lk.a(gVar.f303423a, 4);
        View view = gVar.f303432j;
        int width = (view != null ? view.getWidth() : 0) - lk.a(gVar.f303423a, 32);
        WeImageView weImageView3 = gVar.f303424b;
        int left = width - (weImageView3 != null ? weImageView3.getLeft() : 0);
        WeImageView weImageView4 = gVar.f303424b;
        if (weImageView4 != null && (viewPropertyAnimatorAnimate = weImageView4.animate()) != null && (viewPropertyAnimatorTranslationX = viewPropertyAnimatorAnimate.translationX(left)) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorTranslationX.translationY(i16)) != null && (duration = viewPropertyAnimatorTranslationY.setDuration(300L)) != null) {
            duration.start();
        }
        int[] iArr = new int[2];
        View view2 = gVar.f303432j;
        iArr[0] = view2 != null ? view2.getWidth() : 0;
        iArr[1] = lk.a(gVar.f303423a, 28);
        PropertyValuesHolder propertyValuesHolderOfInt = PropertyValuesHolder.ofInt("sizeW", iArr);
        int[] iArr2 = new int[2];
        View view3 = gVar.f303432j;
        iArr2[0] = view3 != null ? view3.getHeight() : 0;
        iArr2[1] = lk.a(gVar.f303423a, 28);
        ValueAnimator duration2 = ValueAnimator.ofPropertyValuesHolder(propertyValuesHolderOfInt, PropertyValuesHolder.ofInt("sizeH", iArr2), PropertyValuesHolder.ofInt("marginBottom", 0, lk.a(gVar.f303423a, 8)), PropertyValuesHolder.ofInt("marginEnd", 0, lk.a(gVar.f303423a, 8))).setDuration(300L);
        duration2.addUpdateListener(new d(gVar));
        duration2.start();
    }
}
