package wd1;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Looper;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.a6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;

/* loaded from: classes10.dex */
public final class c0 extends RelativeLayout implements g2 {

    /* renamed from: d */
    public int f390593d;

    /* renamed from: e */
    public final d0 f390594e;

    /* renamed from: f */
    public final q3 f390595f;

    /* renamed from: g */
    public final u1 f390596g;

    /* renamed from: h */
    public final LinkedList f390597h;

    /* renamed from: i */
    public final View.OnClickListener f390598i;

    /* renamed from: m */
    public final Runnable f390599m;

    /* renamed from: n */
    public b2 f390600n;

    /* renamed from: o */
    public b2 f390601o;

    /* renamed from: p */
    public boolean f390602p;

    /* renamed from: q */
    public final Set f390603q;

    /* renamed from: r */
    public final Set f390604r;

    /* renamed from: s */
    public final Set f390605s;

    /* renamed from: t */
    public boolean f390606t;

    /* renamed from: u */
    public boolean f390607u;

    /* renamed from: v */
    public h2 f390608v;

    /* renamed from: w */
    public boolean f390609w;

    public c0(Context context, d0 d0Var) {
        super(context);
        this.f390593d = 0;
        this.f390595f = new q3(Looper.getMainLooper());
        this.f390596g = new u1(this);
        this.f390597h = new LinkedList();
        v vVar = new v(this);
        this.f390598i = vVar;
        this.f390599m = new w(this);
        this.f390602p = false;
        this.f390603q = new t0.d(0);
        this.f390604r = new t0.d(0);
        this.f390605s = new t0.d(0);
        this.f390606t = false;
        this.f390607u = true;
        this.f390608v = null;
        this.f390609w = false;
        setVisibility(4);
        setBackgroundColor(0);
        setOnClickListener(vVar);
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        if (windowManager != null) {
            this.f390593d = windowManager.getDefaultDisplay().getRotation();
        }
        d0Var = d0Var == null ? new d0() : d0Var;
        d0Var.getClass();
        u uVar = d0Var.f390629a;
        uVar.getClass();
        uVar.f390754b.put(this, new t(uVar, this));
        this.f390594e = d0Var;
    }

    @Override // wd1.g2
    public void a(c2 c2Var) {
        if (c2Var == null) {
            return;
        }
        if (this.f390606t) {
            ((t0.d) this.f390605s).add(c2Var);
        } else {
            ((t0.d) this.f390604r).remove(c2Var);
        }
    }

    @Override // wd1.g2
    public void b(b2 b2Var) {
        RelativeLayout.LayoutParams layoutParams;
        ValueAnimator valueAnimator;
        if (b2Var == null) {
            return;
        }
        m2.j("MicroMsg.AppBrandDialogContainerLayout", "showDialog dialog[%s] tid[%d]", b2Var.getClass().getName(), Long.valueOf(Thread.currentThread().getId()));
        if (Looper.getMainLooper() != Looper.myLooper()) {
            this.f390595f.post(new x(this, b2Var));
            return;
        }
        ue.p.a(getContext());
        u1 u1Var = this.f390596g;
        ValueAnimator valueAnimator2 = u1Var.f390759c;
        if ((valueAnimator2 != null && valueAnimator2.isRunning()) && (valueAnimator = u1Var.f390759c) != null) {
            valueAnimator.cancel();
        }
        View contentView = b2Var.getContentView();
        if (contentView == null) {
            m2.s("MicroMsg.AppBrandDialogContainerLayout", "showDialog NULL dialogView from dialog[%s], stack=%s", b2Var, Log.getStackTraceString(new Throwable()));
            return;
        }
        if (contentView.getParent() != this) {
            if (contentView.getParent() != null) {
                ((ViewGroup) contentView.getParent()).removeView(contentView);
            }
            if (b2Var.getPosition() == 2) {
                layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams.addRule(12);
                layoutParams.addRule(14);
            } else {
                layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.addRule(13);
            }
            addView(contentView, layoutParams);
            if (this.f390601o != b2Var) {
                contentView.clearAnimation();
                Animation animationLoadAnimation = b2Var.getPosition() == 2 ? AnimationUtils.loadAnimation(getContext(), R.anim.c4) : AnimationUtils.loadAnimation(getContext(), R.anim.a5);
                animationLoadAnimation.setAnimationListener(new y(this, b2Var));
                contentView.startAnimation(animationLoadAnimation);
            }
            this.f390601o = b2Var;
        }
        if (contentView.getVisibility() != 0) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandDialogContainerLayout", "showDialog", "(Lcom/tencent/mm/plugin/appbrand/widget/dialog/IAppBrandDialog;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(contentView, "com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandDialogContainerLayout", "showDialog", "(Lcom/tencent/mm/plugin/appbrand/widget/dialog/IAppBrandDialog;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        contentView.animate().translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(0L).scaleX(1.0f).scaleY(1.0f).start();
        contentView.setOnClickListener(this.f390598i);
        this.f390597h.add(b2Var);
        b2Var.n(this);
        setVisibility(0);
        if (this.f390607u) {
            bringToFront();
        }
        u1Var.a(Color.argb(127, 0, 0, 0), null);
        t0.d dVar = (t0.d) this.f390603q;
        if (!dVar.isEmpty() && !this.f390602p) {
            Iterator it = dVar.iterator();
            while (true) {
                t0.h hVar = (t0.h) it;
                if (!hVar.hasNext()) {
                    break;
                }
                a6 a6Var = (a6) ((d2) hVar.next());
                a6Var.getClass();
                a6Var.f81342a.i0(false);
            }
        }
        this.f390602p = true;
    }

    @Override // wd1.g2
    public void c(b2 b2Var) {
        AnimatorSet animatorSet;
        if (b2Var == null || b2Var.getContentView() == null) {
            return;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            this.f390595f.post(new z(this, b2Var));
            return;
        }
        if (b2Var.getContentView().getParent() == this && this.f390600n != b2Var) {
            this.f390600n = b2Var;
            if (this.f390601o == b2Var) {
                this.f390601o = null;
            }
            View contentView = b2Var.getContentView();
            contentView.animate().cancel();
            contentView.clearAnimation();
            if (b2Var.getPosition() == 2) {
                AccelerateInterpolator accelerateInterpolator = new AccelerateInterpolator();
                animatorSet = new AnimatorSet();
                ObjectAnimator duration = ObjectAnimator.ofFloat(contentView, "translationY", 0.0f, contentView.getHeight()).setDuration(200L);
                duration.setInterpolator(accelerateInterpolator);
                animatorSet.playTogether(duration);
            } else {
                Interpolator interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(contentView.getContext(), R.anim.ai);
                Interpolator interpolatorLoadInterpolator2 = AnimationUtils.loadInterpolator(contentView.getContext(), R.anim.ah);
                AnimatorSet animatorSet2 = new AnimatorSet();
                ObjectAnimator duration2 = ObjectAnimator.ofFloat(contentView, "scaleX", 1.0f, 0.9f).setDuration(220L);
                duration2.setInterpolator(interpolatorLoadInterpolator);
                ObjectAnimator duration3 = ObjectAnimator.ofFloat(contentView, "scaleY", 1.0f, 0.9f).setDuration(220L);
                duration3.setInterpolator(interpolatorLoadInterpolator);
                ObjectAnimator duration4 = ObjectAnimator.ofFloat(contentView, "alpha", 1.0f, 0.0f).setDuration(150L);
                duration4.setInterpolator(interpolatorLoadInterpolator2);
                animatorSet2.playTogether(duration2, duration3, duration4);
                animatorSet = animatorSet2;
            }
            animatorSet.addListener(new b0(this, contentView, b2Var));
            animatorSet.start();
            if (this.f390597h.size() <= 1) {
                this.f390596g.a(0, this.f390599m);
            }
            t0.d dVar = (t0.d) this.f390603q;
            if (!dVar.isEmpty() && this.f390602p) {
                Iterator it = dVar.iterator();
                while (true) {
                    t0.h hVar = (t0.h) it;
                    if (!hVar.hasNext()) {
                        break;
                    }
                    a6 a6Var = (a6) ((d2) hVar.next());
                    a6Var.getClass();
                    a6Var.f81342a.i0(true);
                }
            }
            this.f390602p = false;
        }
    }

    @Override // wd1.g2
    public void d(c2 c2Var) {
        if (c2Var == null) {
            return;
        }
        ((t0.d) this.f390604r).add(c2Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getChildCount() == 0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean e() {
        b2 b2Var = (b2) this.f390597h.peekLast();
        if (b2Var == null) {
            setVisibility(8);
            return false;
        }
        if (b2Var.a() || !b2Var.f()) {
            return true;
        }
        b2Var.onCancel();
        c(b2Var);
        return true;
    }

    public void f() {
        ValueAnimator valueAnimator;
        u1 u1Var = this.f390596g;
        ValueAnimator valueAnimator2 = u1Var.f390759c;
        if ((valueAnimator2 != null && valueAnimator2.isRunning()) && (valueAnimator = u1Var.f390759c) != null) {
            valueAnimator.cancel();
        }
        LinkedList linkedList = this.f390597h;
        if (!linkedList.isEmpty()) {
            while (!linkedList.isEmpty()) {
                b2 b2Var = (b2) linkedList.pollFirst();
                if (b2Var != null && b2Var.getContentView() != null) {
                    View contentView = b2Var.getContentView();
                    contentView.animate().cancel();
                    contentView.clearAnimation();
                }
            }
        }
        this.f390600n = null;
        this.f390601o = null;
        this.f390606t = false;
        ((t0.d) this.f390604r).clear();
        ((t0.d) this.f390605s).clear();
        removeAllViewsInLayout();
        this.f390595f.removeCallbacksAndMessages(null);
        ((w) this.f390599m).run();
    }

    @Override // wd1.g2
    public b2 getCurrentDialog() {
        return (b2) this.f390597h.peekLast();
    }

    public d0 getShareContext() {
        return this.f390594e;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        int rotation;
        super.onConfigurationChanged(configuration);
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        if (windowManager == null || this.f390593d == (rotation = windowManager.getDefaultDisplay().getRotation())) {
            return;
        }
        this.f390593d = rotation;
        Iterator it = this.f390597h.iterator();
        while (it.hasNext()) {
            ((b2) it.next()).r(this.f390593d);
        }
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (this.f390597h.size() == 0) {
            this.f390600n = null;
            this.f390601o = null;
            this.f390596g.a(0, this.f390599m);
            return;
        }
        b2 b2Var = this.f390601o;
        if (b2Var != null && b2Var.getContentView() == view) {
            this.f390601o = null;
        }
        b2 b2Var2 = this.f390600n;
        if (b2Var2 == null || b2Var2.getContentView() != view) {
            return;
        }
        this.f390600n = null;
    }

    public void setListener(h2 h2Var) {
        this.f390608v = h2Var;
    }

    public void setShouldBringSelfToFrontWhenDialogShown(boolean z16) {
        this.f390607u = z16;
    }
}
