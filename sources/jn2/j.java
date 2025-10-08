package jn2;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.fl;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import j42.w;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import oh5.n;
import sf2.j5;

/* loaded from: classes2.dex */
public final class j {

    /* renamed from: i, reason: collision with root package name */
    public static Rect f281431i;

    /* renamed from: j, reason: collision with root package name */
    public static Rect f281432j;

    /* renamed from: a, reason: collision with root package name */
    public final Context f281433a;

    /* renamed from: b, reason: collision with root package name */
    public final View f281434b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f281435c;

    /* renamed from: d, reason: collision with root package name */
    public AnimatorSet f281436d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f281437e;

    /* renamed from: f, reason: collision with root package name */
    public s0 f281438f;

    /* renamed from: g, reason: collision with root package name */
    public Runnable f281439g;

    /* renamed from: h, reason: collision with root package name */
    public AnimatorSet f281440h;

    static {
        new b(null);
    }

    public j(Context context, View speedPlayLayout) {
        o.g(context, "context");
        o.g(speedPlayLayout, "speedPlayLayout");
        this.f281433a = context;
        this.f281434b = speedPlayLayout;
        this.f281435c = oh5.h.a(new i(this));
    }

    public static void d(j jVar, View view, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            view = jVar.f281434b;
        }
        jVar.getClass();
        o.g(view, "view");
        AnimatorSet animatorSet = jVar.f281440h;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 1.1f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 1.1f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "scaleX", 1.1f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "scaleY", 1.1f, 1.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat2.setDuration(300L);
        objectAnimatorOfFloat3.setDuration(300L);
        objectAnimatorOfFloat4.setDuration(300L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.setStartDelay(300L);
        AnimatorSet animatorSet5 = new AnimatorSet();
        animatorSet5.playSequentially(animatorSet2, animatorSet4, animatorSet3);
        animatorSet5.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet5.addListener(new f(jVar));
        jVar.f281440h = animatorSet5;
        animatorSet5.start();
    }

    public static final ValueAnimator f(long j16, View view, float f16, float f17) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setStartDelay(j16);
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.addUpdateListener(new h(view, f16, f17));
        return valueAnimatorOfFloat;
    }

    public final void a(boolean z16, s0 s0Var, boolean z17) {
        Rect rect;
        View viewM3;
        View viewFindViewById;
        String strH = w.h((j5) s0Var.f20435i, false, 1, null);
        if (!z16) {
            View view = this.f281434b;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "checkAddOrRemoveSpeedLayout", "(ZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "checkAddOrRemoveSpeedLayout", "(ZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            m2.j("FinderSpeedTipsAnimateHelper", strH + " remove ...", null);
            return;
        }
        View view2 = this.f281434b;
        if (o.b(view2.getParent(), s0Var.itemView) && !z17) {
            m2.j("FinderSpeedTipsAnimateHelper", "checkAddOrRemoveSpeedLayout return for has added.", null);
            return;
        }
        ViewParent parent = view2.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view2);
        }
        Context context = this.f281433a;
        o.e(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        z zVar = z.f207384a;
        if (!(activity instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        fl flVar = (fl) zVar.a((AppCompatActivity) activity).e(fl.class);
        if (flVar == null || (viewM3 = flVar.M3()) == null || (viewFindViewById = viewM3.findViewById(R.id.nup)) == null) {
            ViewGroup viewGroup2 = (ViewGroup) activity.findViewById(R.id.t7c);
            if (viewGroup2 != null) {
                Rect rect2 = f281431i;
                if (!(rect2 != null)) {
                    rect2 = null;
                }
                if (rect2 == null) {
                    Rect rect3 = new Rect();
                    viewGroup2.getGlobalVisibleRect(rect3);
                    f281431i = rect3;
                    rect = rect3;
                } else {
                    rect = rect2;
                }
            } else {
                rect = null;
            }
        } else {
            rect = f281432j;
            if (!(rect != null)) {
                rect = null;
            }
            if (rect == null) {
                rect = new Rect();
                viewFindViewById.getGlobalVisibleRect(rect);
                f281432j = rect;
            }
        }
        if (rect == null) {
            return;
        }
        View view3 = s0Var.itemView;
        o.e(view3, "null cannot be cast to non-null type android.view.ViewGroup");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, rect.height());
        layoutParams.topMargin = rect.top;
        ((ViewGroup) view3).addView(view2, layoutParams);
        m2.j("FinderSpeedTipsAnimateHelper", strH + " add top:" + rect.top + " height:" + rect.height(), null);
    }

    public final View b() {
        View viewM3;
        View viewFindViewById;
        Context context = this.f281433a;
        o.e(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        z zVar = z.f207384a;
        if (!(activity instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        fl flVar = (fl) zVar.a((AppCompatActivity) activity).e(fl.class);
        if (flVar != null && (viewM3 = flVar.M3()) != null && (viewFindViewById = viewM3.findViewById(R.id.nup)) != null) {
            return viewFindViewById;
        }
        ViewGroup viewGroup = (ViewGroup) ((Activity) context).findViewById(R.id.t7c);
        if (viewGroup != null) {
            return viewGroup.findViewById(R.id.ggm);
        }
        return null;
    }

    public final TextView c() {
        return (TextView) ((n) this.f281435c).getValue();
    }

    public final void e(boolean z16, s0 holder, String speedStr) {
        o.g(holder, "holder");
        o.g(speedStr, "speedStr");
        this.f281437e = z16;
        a(z16, holder, false);
        if (!z16) {
            View view = this.f281434b;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "showSpeedPlayAnim", "(ZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "showSpeedPlayAnim", "(ZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            AnimatorSet animatorSet = this.f281436d;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            this.f281436d = null;
            View viewB = b();
            if (viewB != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewB, arrayList2.toArray(), "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "showSpeedPlayAnim", "(ZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewB.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewB, "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "showSpeedPlayAnim", "(ZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            this.f281438f = null;
            return;
        }
        this.f281438f = holder;
        View viewB2 = b();
        if (viewB2 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewB2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "showSpeedPlayAnim", "(ZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewB2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewB2, "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "showSpeedPlayAnim", "(ZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        c().removeCallbacks(this.f281439g);
        if (!TextUtils.isEmpty(speedStr)) {
            c().setText(speedStr);
        }
        View view2 = this.f281434b;
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "showSpeedPlayAnim", "(ZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "showSpeedPlayAnim", "(ZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        AnimatorSet animatorSet2 = this.f281436d;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        View view3 = this.f281434b;
        View viewFindViewById = view3.findViewById(R.id.g3a);
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        ie0.a.d(viewFindViewById, arrayList5.toArray(), "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "showSpeedPlayAnim", "(ZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "showSpeedPlayAnim", "(ZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(Float.valueOf(0.1f));
        Collections.reverse(arrayList6);
        ie0.a.d(viewFindViewById, arrayList6.toArray(), "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "showSpeedPlayAnim", "(ZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;Ljava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewFindViewById.setAlpha(((Float) arrayList6.get(0)).floatValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "showSpeedPlayAnim", "(ZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;Ljava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View viewFindViewById2 = view3.findViewById(R.id.g3b);
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(0);
        Collections.reverse(arrayList7);
        ie0.a.d(viewFindViewById2, arrayList7.toArray(), "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "showSpeedPlayAnim", "(ZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "showSpeedPlayAnim", "(ZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList8 = new ArrayList();
        arrayList8.add(Float.valueOf(0.1f));
        Collections.reverse(arrayList8);
        ie0.a.d(viewFindViewById2, arrayList8.toArray(), "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "showSpeedPlayAnim", "(ZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;Ljava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewFindViewById2.setAlpha(((Float) arrayList8.get(0)).floatValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "showSpeedPlayAnim", "(ZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;Ljava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(f(0L, viewFindViewById, 0.1f, 0.8f), f(250L, viewFindViewById, 0.8f, 0.1f), f(400L, viewFindViewById2, 0.1f, 0.8f), f(650L, viewFindViewById2, 0.8f, 0.1f));
        animatorSet3.addListener(new g(this, animatorSet3));
        animatorSet3.start();
        this.f281436d = animatorSet3;
    }
}
