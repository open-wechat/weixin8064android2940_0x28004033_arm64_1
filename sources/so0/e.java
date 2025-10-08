package so0;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import di5.p;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class e implements j {
    @Override // so0.j
    public void a(BaseComposingPanel panel, View animView, View backgroundView, p onTranslation, di5.a end) {
        o.g(panel, "panel");
        o.g(animView, "animView");
        o.g(backgroundView, "backgroundView");
        o.g(onTranslation, "onTranslation");
        o.g(end, "end");
        m9.c cVar = m9.c.f303593a;
        Drawable background = backgroundView.getBackground();
        ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
        Integer numValueOf = colorDrawable != null ? Integer.valueOf(colorDrawable.getColor()) : null;
        float panelHeight = panel.getPanelHeight();
        animView.animate().setInterpolator(new AccelerateInterpolator(1.5f)).translationY(panelHeight).withEndAction(new a(end)).setUpdateListener(new b(animView, numValueOf, backgroundView, cVar, 0, onTranslation, panelHeight)).setDuration(300L).start();
    }

    @Override // so0.j
    public void b(BaseComposingPanel panel, View animView, View backgroundView, p onTranslation, di5.a end) {
        o.g(panel, "panel");
        o.g(animView, "animView");
        o.g(backgroundView, "backgroundView");
        o.g(onTranslation, "onTranslation");
        o.g(end, "end");
        m9.c cVar = m9.c.f303593a;
        Drawable background = backgroundView.getBackground();
        ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
        Integer numValueOf = colorDrawable != null ? Integer.valueOf(colorDrawable.getColor()) : null;
        float panelHeight = panel.getPanelHeight();
        animView.setTranslationY(panelHeight);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(animView, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/base/anim/DefaultComposingPanelAnimation", "startOpenAnimation", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/base/BaseComposingPanel;Landroid/view/View;Landroid/view/View;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        animView.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(animView, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/base/anim/DefaultComposingPanelAnimation", "startOpenAnimation", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/base/BaseComposingPanel;Landroid/view/View;Landroid/view/View;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        animView.animate().setInterpolator(new DecelerateInterpolator(1.5f)).translationY(0.0f).alpha(1.0f).withEndAction(new c(end)).setUpdateListener(new d(numValueOf, backgroundView, cVar, 0, onTranslation, panelHeight)).setDuration(300L).start();
    }
}
