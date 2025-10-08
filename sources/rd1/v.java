package rd1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.actionbar.AppBrandOptionButton;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class v extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ AppBrandOptionButton f344446d;

    public v(AppBrandOptionButton appBrandOptionButton) {
        this.f344446d = appBrandOptionButton;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        AppBrandOptionButton appBrandOptionButton = this.f344446d;
        View viewFindViewById = appBrandOptionButton.findViewById(R.id.eyp);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandOptionButton$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandOptionButton$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int i16 = AppBrandOptionButton.f85778i;
        appBrandOptionButton.f85779d.setVisibility(0);
        if (!appBrandOptionButton.f85783h) {
            appBrandOptionButton.f85779d.setAlpha(1.0f);
        }
        appBrandOptionButton.f85779d.setImageDrawable(appBrandOptionButton.getDefaultImageDrawable());
        appBrandOptionButton.f85780e = null;
    }
}
