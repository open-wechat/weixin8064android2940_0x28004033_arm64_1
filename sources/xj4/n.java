package xj4;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.g1;

/* loaded from: classes3.dex */
public final class n implements g1 {

    /* renamed from: a */
    public final /* synthetic */ o f424322a;

    public n(o oVar) {
        this.f424322a = oVar;
    }

    @Override // com.tencent.xweb.g1
    public void d(int i16, int i17, int i18, int i19, View view) {
        View view2;
        kotlin.jvm.internal.o.g(view, "view");
        o oVar = this.f424322a;
        View view3 = oVar.f424335m;
        if ((view3 != null ? view3.getVisibility() : 8) == 0 && (view2 = oVar.f424335m) != null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, ((Number) ((oh5.n) oVar.f424324b).getValue()).intValue() - ((Number) ((oh5.n) oVar.f424323a).getValue()).intValue());
            translateAnimation.setDuration(80L);
            translateAnimation.setInterpolator(new AccelerateInterpolator());
            translateAnimation.setAnimationListener(new i(oVar));
            view2.startAnimation(translateAnimation);
        }
    }

    @Override // com.tencent.xweb.g1
    public void e(int i16, int i17, boolean z16, boolean z17, View view) {
        kotlin.jvm.internal.o.g(view, "view");
    }

    @Override // com.tencent.xweb.g1
    public boolean f(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, boolean z16, View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return true;
    }

    @Override // com.tencent.xweb.g1
    public void g(int i16) {
        o oVar = this.f424322a;
        MMWebView mMWebView = oVar.f424330h;
        if (mMWebView != null) {
            int scale = (int) (mMWebView.getScale() * i16);
            FrameLayout frameLayout = oVar.f424328f;
            int measuredHeight = frameLayout != null ? frameLayout.getMeasuredHeight() : 0;
            if (scale < measuredHeight) {
                scale = measuredHeight;
            }
            View view = oVar.f424331i;
            ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
            if (layoutParams == null) {
                return;
            }
            layoutParams.height = scale + 2;
            View view2 = oVar.f424331i;
            if (view2 == null) {
                return;
            }
            view2.setLayoutParams(layoutParams);
        }
    }
}
