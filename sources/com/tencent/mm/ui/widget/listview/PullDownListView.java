package com.tencent.mm.ui.widget.listview;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;
import com.tencent.mm.ui.kk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.listview.PullDownListView;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import n55.i;
import n55.j;
import n55.k;
import n55.l;
import n55.m;
import n55.n;
import r75.a0;

/* loaded from: classes9.dex */
public class PullDownListView extends ListView implements AdapterView.OnItemLongClickListener, AdapterView.OnItemClickListener, AdapterView.OnItemSelectedListener, a0 {

    /* renamed from: r1, reason: collision with root package name */
    public static final /* synthetic */ int f198738r1 = 0;
    public int A;
    public int B;
    public boolean C;
    public float D;
    public float E;
    public View F;
    public View G;
    public float H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f198739J;
    public boolean K;
    public boolean L;
    public boolean M;
    public float N;
    public int P;
    public int Q;
    public boolean R;
    public float S;
    public int T;
    public int U;
    public int V;
    public boolean W;

    /* renamed from: d, reason: collision with root package name */
    public m f198740d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f198741e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f198742f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f198743g;

    /* renamed from: h, reason: collision with root package name */
    public final float f198744h;

    /* renamed from: i, reason: collision with root package name */
    public final float f198745i;

    /* renamed from: l1, reason: collision with root package name */
    public AdapterView.OnItemClickListener f198746l1;

    /* renamed from: m, reason: collision with root package name */
    public int f198747m;

    /* renamed from: n, reason: collision with root package name */
    public int f198748n;

    /* renamed from: o, reason: collision with root package name */
    public int f198749o;

    /* renamed from: p, reason: collision with root package name */
    public float f198750p;

    /* renamed from: p0, reason: collision with root package name */
    public long f198751p0;

    /* renamed from: p1, reason: collision with root package name */
    public AdapterView.OnItemLongClickListener f198752p1;

    /* renamed from: q, reason: collision with root package name */
    public float f198753q;

    /* renamed from: q1, reason: collision with root package name */
    public AdapterView.OnItemSelectedListener f198754q1;

    /* renamed from: r, reason: collision with root package name */
    public Vibrator f198755r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f198756s;

    /* renamed from: t, reason: collision with root package name */
    public View f198757t;

    /* renamed from: u, reason: collision with root package name */
    public float f198758u;

    /* renamed from: v, reason: collision with root package name */
    public View f198759v;

    /* renamed from: w, reason: collision with root package name */
    public final Rect f198760w;

    /* renamed from: x, reason: collision with root package name */
    public int f198761x;

    /* renamed from: x0, reason: collision with root package name */
    public long f198762x0;

    /* renamed from: y, reason: collision with root package name */
    public int f198763y;

    /* renamed from: y0, reason: collision with root package name */
    public n f198764y0;

    /* renamed from: z, reason: collision with root package name */
    public IPullDownCallback f198765z;

    public interface IPullDownCallback {
        void a(int i16);

        void c();

        void e(int i16);

        void g();

        void h(int i16);

        void onPostClose();

        void onPostOpen(boolean z16);

        void onPreClose();

        void onPreOpen();
    }

    public PullDownListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f198741e = false;
        this.f198742f = false;
        this.f198743g = true;
        this.f198744h = 0.05f;
        this.f198745i = 0.05f;
        this.f198747m = 0;
        this.f198748n = 0;
        this.f198749o = 0;
        this.f198750p = 0.0f;
        this.f198753q = 0.0f;
        this.f198756s = true;
        this.f198760w = new Rect();
        this.f198761x = 0;
        this.f198763y = 0;
        this.C = false;
        this.H = 0.0f;
        this.I = false;
        this.f198739J = true;
        this.K = false;
        this.L = false;
        this.M = false;
        this.N = 0.0f;
        this.P = 0;
        this.Q = 0;
        this.R = false;
        this.S = 0.0f;
        this.T = -1;
        this.U = 0;
        this.V = 0;
        this.W = false;
        this.f198751p0 = 0L;
        this.f198762x0 = 0L;
        this.f198764y0 = null;
        super.setOnItemClickListener(this);
        super.setOnItemLongClickListener(this);
        super.setOnItemSelectedListener(this);
        nk.b(context);
        this.f198749o = nk.b(context).y;
        this.f198755r = (Vibrator) getContext().getSystemService("vibrator");
        post(new j(this));
    }

    public final boolean b(MotionEvent motionEvent) {
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        if (this.f198759v == null) {
            return false;
        }
        if (motionEvent.getActionMasked() == 1 && this.f198762x0 < 200) {
            return false;
        }
        if (this.E < this.f198759v.getRight()) {
            if (rawX <= this.f198759v.getLeft() || rawX >= this.f198759v.getRight() || rawY <= this.f198759v.getTop() - (this.f198759v.getHeight() / 2) || rawY >= this.f198759v.getBottom() + this.f198763y) {
                return false;
            }
        } else if (rawX <= this.f198759v.getLeft() || rawX >= this.f198759v.getRight() || rawY <= this.f198759v.getTop() || rawY >= this.f198759v.getBottom() + this.f198763y) {
            return false;
        }
        return true;
    }

    public final int c() {
        if (this.f198748n == 0) {
            this.f198748n = (int) ((this.f198749o - this.Q) * (1.0f - this.f198745i));
        }
        return this.f198748n;
    }

    public final ValueAnimator d(int i16, int i17) {
        kk.a("MicroMsg.PullDownListView", "startStoryGalleryOpenAnim start:%s, end:%s", Integer.valueOf(i16), Integer.valueOf(i17));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i16, i17);
        valueAnimatorOfInt.addUpdateListener(new l(this));
        return valueAnimatorOfInt;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void f() {
        View view = this.f198759v;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/widget/listview/PullDownListView", "hideMuteViewVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/widget/listview/PullDownListView", "hideMuteViewVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final int g() {
        if (this.f198747m == 0) {
            this.f198747m = (int) (this.f198749o * this.f198744h);
        }
        return this.f198747m;
    }

    public void h() {
        this.f198761x = 0;
        kk.a("MicroMsg.PullDownListView", "startAnimation %s %s %s %s", Integer.valueOf(this.f198757t.getLeft()), Integer.valueOf(this.f198757t.getTop()), Integer.valueOf(this.f198757t.getRight()), Integer.valueOf(this.f198757t.getBottom()));
    }

    public final void i() {
        View view = this.f198759v;
        if (view != null) {
            view.setTranslationX(this.f198750p);
            this.f198759v.setTranslationY(this.f198753q);
            View view2 = this.f198759v;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/widget/listview/PullDownListView", "resetMuteView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/widget/listview/PullDownListView", "resetMuteView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final int j(int i16) {
        float f16 = i16;
        int iAbs = (int) Math.abs((f16 / this.f198749o) * this.P);
        kk.a("MicroMsg.PullDownListView", "offset:%s,  ((float) offset / screenHeight):%s,  Math.abs(mCoordinationAnimThreshold):%s,  result:%s", Integer.valueOf(i16), Float.valueOf(f16 / this.f198749o), Integer.valueOf(Math.abs(this.P)), Integer.valueOf(iAbs));
        return iAbs;
    }

    public final void k(int i16, int i17, boolean z16) {
        Rect rect = this.f198760w;
        kk.c("MicroMsg.PullDownListView", "story_cat animation: %s %s %s %s %s %s %s %s start:%s, end:%s, openLimitPx():%s, closeLimitPx():%s, isMute:%s", Integer.valueOf(rect.left), Integer.valueOf(rect.top), Integer.valueOf(rect.right), Integer.valueOf(rect.bottom), Integer.valueOf(getLeft()), Integer.valueOf(getTop()), Integer.valueOf(getRight()), Integer.valueOf(getBottom()), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(g()), Integer.valueOf(c()), Boolean.valueOf(z16));
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this, "translationY", i16, i17));
        if (this.F != null && i16 > g() && i16 < c()) {
            int height = this.F.getHeight();
            ObjectAnimator objectAnimatorOfFloat = i17 != 0 ? ObjectAnimator.ofFloat(this.F, "translationY", 0.0f, height) : ObjectAnimator.ofFloat(this.F, "translationY", height, 0.0f);
            objectAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: n55.h$$a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int i18 = PullDownListView.f198738r1;
                    PullDownListView pullDownListView = this.f309057d;
                    pullDownListView.getClass();
                    float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    m mVar = pullDownListView.f198740d;
                    if (mVar != null) {
                        mVar.a(fFloatValue);
                    }
                }
            });
            arrayList.add(objectAnimatorOfFloat);
        }
        if (this.G != null) {
            if (i17 >= getBottom()) {
                arrayList.add(d(((ViewGroup.MarginLayoutParams) this.G.getLayoutParams()).topMargin, 0));
            } else {
                arrayList.add(d(((ViewGroup.MarginLayoutParams) this.G.getLayoutParams()).topMargin, this.P));
            }
        }
        animatorSet.addListener(new a(this, i16, i17, z16));
        animatorSet.playTogether(arrayList);
        animatorSet.setDuration(300L);
        animatorSet.start();
        h();
    }

    public final void l(int i16, int i17, boolean z16) {
        Rect rect = this.f198760w;
        kk.c("MicroMsg.PullDownListView", "story_cat startAnimationImmediately: %s %s %s %s %s %s %s %s start:%s, end:%s, openLimitPx():%s, closeLimitPx():%s, isMute:%s", Integer.valueOf(rect.left), Integer.valueOf(rect.top), Integer.valueOf(rect.right), Integer.valueOf(rect.bottom), Integer.valueOf(getLeft()), Integer.valueOf(getTop()), Integer.valueOf(getRight()), Integer.valueOf(getBottom()), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(g()), Integer.valueOf(c()), Boolean.valueOf(z16));
        float f16 = i17;
        setTranslationY(f16);
        if (this.F != null && i16 > g() && i16 < c()) {
            if (i17 != 0) {
                this.F.setTranslationY(f16);
            } else {
                this.F.setTranslationY(i17 - this.f198763y);
            }
        }
        kk.c("MicroMsg.PullDownListView", "onImmeStart start:%s, openLimitPx():%s, closeLimitPx():%s", Integer.valueOf(i16), Integer.valueOf(g()), Integer.valueOf(c()));
        this.K = true;
        if (i17 == 0) {
            this.f198739J = true;
        } else {
            this.f198739J = false;
        }
        if (this.f198765z != null && i16 > g() && i16 < c()) {
            if (this.f198739J) {
                this.f198765z.onPreClose();
            } else {
                this.f198765z.onPreOpen();
            }
        }
        kk.c("MicroMsg.PullDownListView", "onImmeEnd start:%s, openLimitPx():%s, closeLimitPx():%s", Integer.valueOf(i16), Integer.valueOf(g()), Integer.valueOf(c()));
        this.I = false;
        this.K = false;
        this.L = false;
        this.M = false;
        if (this.f198765z != null && i16 > g() && i16 < c()) {
            if (this.f198739J) {
                this.f198765z.onPostClose();
            } else {
                this.f198765z.onPostOpen(z16);
            }
        }
        h();
    }

    public final void m() {
        View view = this.f198759v;
        if (view != null) {
            float translationX = view.getTranslationX();
            float translationY = this.f198759v.getTranslationY();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f198759v, "translationX", translationX, this.f198750p);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f198759v, "translationY", translationY, this.f198753q);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.addListener(new k(this));
            animatorSet.start();
        }
    }

    public void n() {
        kk.c("MicroMsg.PullDownListView", "switchNormalStatus", new Object[0]);
        if (this.f198739J) {
            return;
        }
        if (this.f198742f) {
            k((int) (this.A * (1.0f - this.f198745i)), 0, false);
        } else {
            k(c() - 1, 0, false);
        }
    }

    public void o() {
        setSelectionFromTop(0, 0);
        kk.c("MicroMsg.PullDownListView", "switchPullDownStatus", new Object[0]);
        if (this.f198739J) {
            if (!this.f198742f) {
                k(g() + 1, this.f198757t.getBottom() + this.f198763y, false);
            } else {
                k(g() + 1, this.A, false);
            }
        }
    }

    @Override // android.widget.ListView, android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f198757t = this;
        getTranslationY();
        kk.a("MicroMsg.PullDownListView", "onFinishInflate %s %s %s %s", Integer.valueOf(this.f198757t.getLeft()), Integer.valueOf(this.f198757t.getTop()), Integer.valueOf(this.f198757t.getRight()), Integer.valueOf(this.f198757t.getBottom()));
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f198739J || !this.f198742f || motionEvent.getRawY() <= this.B) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        kk.c("MicroMsg.PullDownListView", "onItemClick isMove:%s isVisible:%s mIsNeedHover:%s position:%s mItemSelectedListener:%s", Boolean.valueOf(this.I), Boolean.valueOf(this.f198739J), Boolean.valueOf(this.f198742f), Integer.valueOf(i16), this.f198754q1);
        AdapterView.OnItemClickListener onItemClickListener = this.f198746l1;
        if (onItemClickListener == null || this.I || !this.f198739J || this.K) {
            return;
        }
        this.C = true;
        onItemClickListener.onItemClick(adapterView, view, i16, j16);
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        AdapterView.OnItemLongClickListener onItemLongClickListener = this.f198752p1;
        if (onItemLongClickListener == null) {
            return false;
        }
        if (!this.f198739J && !this.f198742f) {
            return false;
        }
        this.C = true;
        return onItemLongClickListener.onItemLongClick(adapterView, view, i16, j16);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/listview/PullDownListView", "android/widget/AdapterView$OnItemSelectedListener", "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        AdapterView.OnItemSelectedListener onItemSelectedListener = this.f198754q1;
        if (onItemSelectedListener != null && !this.I && this.f198739J && !this.K) {
            this.C = true;
            onItemSelectedListener.onItemSelected(adapterView, view, i16, j16);
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/listview/PullDownListView", "android/widget/AdapterView$OnItemSelectedListener", "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }

    @Override // android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView) {
        AdapterView.OnItemSelectedListener onItemSelectedListener = this.f198754q1;
        if (onItemSelectedListener != null) {
            onItemSelectedListener.onNothingSelected(adapterView);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x061c  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x062b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x062c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.widget.AbsListView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r21) {
        /*
            Method dump skipped, instructions count: 1660
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.listview.PullDownListView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setMuteView(View view) {
        if (view != null) {
            post(new i(this, view));
        } else {
            this.f198750p = 0.0f;
            this.f198753q = 0.0f;
        }
        this.f198759v = view;
    }

    public void setNavigationBarHeight(int i16) {
        kk.c("MicroMsg.PullDownListView", "setNavigationBarHeight=%s", Integer.valueOf(i16));
        this.f198763y = i16;
    }

    @Override // android.widget.AdapterView
    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.f198746l1 = onItemClickListener;
    }

    @Override // android.widget.AdapterView
    public void setOnItemLongClickListener(AdapterView.OnItemLongClickListener onItemLongClickListener) {
        this.f198752p1 = onItemLongClickListener;
    }

    @Override // android.widget.AdapterView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f198754q1 = onItemSelectedListener;
    }

    public void setOnTabViewTranslationListener(m mVar) {
        this.f198740d = mVar;
    }

    public void setSupportOverscroll(boolean z16) {
        this.f198741e = z16;
    }

    public void setTabView(View view) {
        this.F = view;
    }

    public void setTranslationListener(n nVar) {
        this.f198764y0 = nVar;
    }

    @Override // android.view.View
    public void setTranslationY(float f16) {
        super.setTranslationY(f16);
        n nVar = this.f198764y0;
        if (nVar != null) {
            nVar.a(f16);
        }
    }
}
