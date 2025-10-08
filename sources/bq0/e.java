package bq0;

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
import so0.j;

/* loaded from: classes3.dex */
public final class e implements j {

    /* renamed from: a, reason: collision with root package name */
    public float f17376a;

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
        float f16 = this.f17376a;
        animView.animate().setInterpolator(new AccelerateInterpolator(1.5f)).translationY(f16).withEndAction(new a(end)).setUpdateListener(new b(animView, numValueOf, backgroundView, cVar, 0, onTranslation, f16)).setDuration(300L).start();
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
        if (this.f17376a == 0.0f) {
            this.f17376a = panelHeight;
        }
        float f16 = panelHeight - this.f17376a;
        animView.setTranslationY(panelHeight);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(animView, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/anim/ComposingAddTitlePanelAnimation", "startOpenAnimation", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/base/BaseComposingPanel;Landroid/view/View;Landroid/view/View;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        animView.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(animView, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/anim/ComposingAddTitlePanelAnimation", "startOpenAnimation", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/base/BaseComposingPanel;Landroid/view/View;Landroid/view/View;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        animView.animate().setInterpolator(new DecelerateInterpolator(1.5f)).translationY(f16).alpha(1.0f).withEndAction(new c(end)).setUpdateListener(new d(numValueOf, backgroundView, cVar, 0, onTranslation, panelHeight)).setDuration(300L).start();
    }
}
