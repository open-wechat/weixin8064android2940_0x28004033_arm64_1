package w32;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import c75.s0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import kr.k;
import oh5.n;
import sf2.f1;
import x52.nl;

/* loaded from: classes3.dex */
public final class h extends k {

    /* renamed from: t, reason: collision with root package name */
    public final RecyclerView f388804t;

    public h(RecyclerView recyclerView) {
        o.g(recyclerView, "recyclerView");
        this.f388804t = recyclerView;
        nl nlVar = nl.f420402a;
        m2.j("RecyclerFadeInDownAnimator", "FINDER_LIVE_SINGLE_FEED_SET_FINISH value: " + ((Number) ((o32.g) ((n) nl.f420514o).getValue()).p()).intValue(), null);
    }

    @Override // kr.k
    public void E(h3 h3Var) {
        if (h3Var != null) {
            h0 h0Var = new h0();
            h0Var.f292782d = this.f388804t.getItemAnimator();
            s0 s0Var = h3Var instanceof s0 ? (s0) h3Var : null;
            boolean z16 = (s0Var != null ? (BaseFinderFeed) s0Var.f20435i : null) instanceof f1;
            m2.j("RecyclerFadeInDownAnimator", "animateRemoveImpl: " + h3Var.hashCode() + ' ' + h3Var.getAdapterPosition() + " originAnimate: " + h0Var.f292782d + " liveFeed: " + z16, null);
            if (!z16) {
                super.E(h3Var);
                return;
            }
            this.f293700q.add(h3Var);
            ViewPropertyAnimator viewPropertyAnimatorAnimate = h3Var.itemView.animate();
            viewPropertyAnimatorAnimate.translationY((-h3Var.itemView.getHeight()) * 1.0f);
            viewPropertyAnimatorAnimate.setDuration(300L);
            viewPropertyAnimatorAnimate.setInterpolator(viewPropertyAnimatorAnimate.getInterpolator());
            viewPropertyAnimatorAnimate.setListener(new g(h3Var, z16, this, viewPropertyAnimatorAnimate, h0Var));
            viewPropertyAnimatorAnimate.setStartDelay(n());
            viewPropertyAnimatorAnimate.start();
        }
    }

    public final void K(View v16) {
        o.g(v16, "v");
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(v16, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/live/RecyclerFadeInDownAnimator", "clear", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        v16.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(v16, "com/tencent/mm/plugin/finder/convert/live/RecyclerFadeInDownAnimator", "clear", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        v16.setScaleY(1.0f);
        v16.setScaleX(1.0f);
        v16.setTranslationY(0.0f);
        v16.setTranslationX(0.0f);
        v16.setRotation(0.0f);
        v16.setRotationY(0.0f);
        v16.setRotationX(0.0f);
        v16.setPivotY(v16.getMeasuredHeight() / 2.0f);
        v16.setPivotX(v16.getMeasuredWidth() / 2.0f);
        v16.animate().setInterpolator(null).setStartDelay(0L);
    }
}
