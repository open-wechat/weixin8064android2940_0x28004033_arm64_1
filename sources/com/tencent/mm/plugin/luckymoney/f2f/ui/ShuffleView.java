package com.tencent.mm.plugin.luckymoney.f2f.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import je0.c;
import w13.e0;
import w13.f;
import w13.f0;
import w13.g0;
import w13.i0;
import w13.j0;
import w13.k0;
import w13.l0;
import w13.m0;
import w13.n0;
import w13.o0;
import w13.p0;
import w13.q0;
import w13.r0;
import w13.s0;
import w13.t0;
import w13.u0;
import w13.v0;

/* loaded from: classes13.dex */
public class ShuffleView extends FrameLayout {
    public static DisplayMetrics E;
    public boolean A;
    public final int B;
    public final int C;
    public final GestureDetector D;

    /* renamed from: d, reason: collision with root package name */
    public final List f136449d;

    /* renamed from: e, reason: collision with root package name */
    public v0 f136450e;

    /* renamed from: f, reason: collision with root package name */
    public ValueAnimator f136451f;

    /* renamed from: g, reason: collision with root package name */
    public ValueAnimator f136452g;

    /* renamed from: h, reason: collision with root package name */
    public ValueAnimator f136453h;

    /* renamed from: i, reason: collision with root package name */
    public ValueAnimator f136454i;

    /* renamed from: m, reason: collision with root package name */
    public t0 f136455m;

    /* renamed from: n, reason: collision with root package name */
    public t0 f136456n;

    /* renamed from: o, reason: collision with root package name */
    public u0 f136457o;

    /* renamed from: p, reason: collision with root package name */
    public View f136458p;

    /* renamed from: q, reason: collision with root package name */
    public View f136459q;

    /* renamed from: r, reason: collision with root package name */
    public View f136460r;

    /* renamed from: s, reason: collision with root package name */
    public int f136461s;

    /* renamed from: t, reason: collision with root package name */
    public View f136462t;

    /* renamed from: u, reason: collision with root package name */
    public int f136463u;

    /* renamed from: v, reason: collision with root package name */
    public int f136464v;

    /* renamed from: w, reason: collision with root package name */
    public float f136465w;

    /* renamed from: x, reason: collision with root package name */
    public float f136466x;

    /* renamed from: y, reason: collision with root package name */
    public final ArrayList f136467y;

    /* renamed from: z, reason: collision with root package name */
    public final ArrayList f136468z;

    public ShuffleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.C = 2500;
        this.D = new GestureDetector(new r0(this));
        this.f136450e = new v0();
        this.f136449d = new ArrayList();
        this.f136467y = new ArrayList();
        this.f136468z = new ArrayList();
        this.B = getResources().getDimensionPixelSize(R.dimen.a4o);
    }

    public static void a(ShuffleView shuffleView, int i16) {
        if (i16 < 0) {
            shuffleView.getClass();
            return;
        }
        if (i16 < shuffleView.f136464v) {
            m2.j("ShuffleView", "touch card " + i16, null);
            if (shuffleView.f136454i.isStarted()) {
                shuffleView.f136454i.cancel();
            }
            shuffleView.f136454i.removeAllUpdateListeners();
            shuffleView.f136454i.removeAllListeners();
            shuffleView.f136462t = (View) ((ArrayList) shuffleView.f136449d).get(i16);
            shuffleView.f136463u = i16;
            if (shuffleView.f136450e.f388395b == 4) {
                if (i16 > 0) {
                    shuffleView.f136454i.addUpdateListener(new p0(shuffleView, i16 - 1, (shuffleView.f136464v - 1) - i16));
                } else {
                    shuffleView.f136454i.addUpdateListener(new q0(shuffleView));
                }
                u0 u0Var = shuffleView.f136457o;
                if (u0Var != null) {
                    int i17 = shuffleView.f136463u;
                    int i18 = shuffleView.f136464v;
                    LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI = ((f) u0Var).f388353a;
                    if (i18 == 8) {
                        luckyMoneyF2FQRCodeUI.I.a("music" + (i17 + 1) + ".m4a");
                        int[] iArr = luckyMoneyF2FQRCodeUI.W;
                        iArr[4] = iArr[4] + 1;
                    } else {
                        luckyMoneyF2FQRCodeUI.I.a("touch_card.m4a");
                        int[] iArr2 = luckyMoneyF2FQRCodeUI.W;
                        iArr2[2] = iArr2[2] + 1;
                    }
                }
            }
            shuffleView.f136454i.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getSelectScaleTranslationX() {
        if (this.f136460r == null) {
            return 0.0f;
        }
        float width = (r0.getWidth() * 0.33f) - this.f136465w;
        int i16 = this.f136461s;
        int i17 = i16 - 1;
        int i18 = (this.f136464v - 1) - i16;
        int i19 = i17 > 0 ? 0 + i17 : 0;
        if (i18 > 0) {
            i19 += i18;
        }
        if (i19 > 0) {
            return (width * 2.0f) / i19;
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getTouchScaleTranslationX() {
        if (this.f136462t == null) {
            return 0.0f;
        }
        float width = (r0.getWidth() * 0.28f) - this.f136465w;
        int i16 = this.f136463u;
        int i17 = i16 - 1;
        int i18 = (this.f136464v - 1) - i16;
        int i19 = i17 > 0 ? 0 + i17 : 0;
        if (i18 > 0) {
            i19 += i18;
        }
        if (i19 > 0) {
            return (width * 2.0f) / i19;
        }
        return 0.0f;
    }

    public final void d() {
        if (this.f136460r != null) {
            m2.j("ShuffleView", "selectView != null, cancel select", null);
            if (this.f136454i.isStarted()) {
                this.f136454i.cancel();
            }
            this.f136454i.removeAllUpdateListeners();
            this.f136454i.removeAllListeners();
            if (this.f136450e.f388395b == 4 && this.f136461s >= 0) {
                this.f136454i.addUpdateListener(new l0(this));
            }
            this.f136460r = null;
            this.f136461s = 0;
            this.f136454i.start();
        }
    }

    public final void e() {
        if (this.f136462t != null) {
            m2.j("ShuffleView", "touchView != null,cancel touch", null);
            if (this.f136454i.isStarted()) {
                this.f136454i.cancel();
            }
            this.f136454i.removeAllUpdateListeners();
            this.f136454i.removeAllListeners();
            if (this.f136450e.f388395b == 4 && this.f136463u >= 0) {
                this.f136454i.addUpdateListener(new o0(this));
            }
            this.f136462t = null;
            this.f136463u = -1;
            this.f136454i.start();
        }
    }

    public final Rect f(int i16) {
        if (i16 < 0 || i16 >= this.f136464v) {
            return null;
        }
        List list = this.f136449d;
        View view = (View) ((ArrayList) list).get(i16);
        if (this.f136450e.f388395b != 4) {
            return null;
        }
        if (i16 == 0) {
            return new Rect(view.getLeft() + ((int) view.getTranslationX()), view.getTop() + ((int) view.getTranslationY()), view.getRight() + ((int) view.getTranslationX()), view.getBottom() + ((int) view.getTranslationY()));
        }
        View view2 = (View) ((ArrayList) list).get(i16 - 1);
        return new Rect(view2.getRight() + ((int) view2.getTranslationX()), view.getTop() + ((int) view.getTranslationY()), view.getRight() + ((int) view.getTranslationX()), view.getBottom() + ((int) view.getTranslationY()));
    }

    public float g(int i16) {
        int i17;
        v0 v0Var = this.f136450e;
        if (v0Var.f388394a != 2 || (i17 = this.f136464v) <= 0) {
            return 0.0f;
        }
        int i18 = v0Var.f388395b;
        if (i18 == 3) {
            float f16 = (i17 - 1) * 0.5f;
            float f17 = this.f136465w;
            return (f16 * f17) - (f17 * i16);
        }
        if (i18 != 4) {
            return 0.0f;
        }
        float f18 = this.f136465w;
        return (i16 * f18) - (((i17 - 1) * 0.5f) * f18);
    }

    public View getEnterView() {
        return this.f136459q;
    }

    public View getExitView() {
        return this.f136458p;
    }

    public float h(int i16) {
        v0 v0Var = this.f136450e;
        if (v0Var.f388394a != 1) {
            return 0.0f;
        }
        int i17 = v0Var.f388395b;
        if (i17 == 1) {
            float f16 = (this.f136464v - 1) * 0.5f;
            float f17 = this.f136466x;
            return (f16 * f17) - (f17 * i16);
        }
        if (i17 != 2) {
            return 0.0f;
        }
        float f18 = this.f136466x;
        return (i16 * f18) - (((this.f136464v - 1) * 0.5f) * f18);
    }

    public final void i(int i16) {
        this.f136453h.removeAllUpdateListeners();
        this.f136453h.removeAllListeners();
        List list = this.f136449d;
        int size = ((ArrayList) list).size();
        int i17 = this.f136464v;
        if (size < i17) {
            int i18 = i17 - 1;
            this.f136464v = i18;
            if (i18 == 1) {
                View viewFindViewById = ((View) ((ArrayList) list).get(0)).findViewById(R.id.j1z);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/f2f/ui/ShuffleView", "playShuffle", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                a.f(viewFindViewById, "com/tencent/mm/plugin/luckymoney/f2f/ui/ShuffleView", "playShuffle", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            l();
            this.f136453h.addUpdateListener(new s0(this));
            this.f136453h.addListener(new e0(this));
        } else {
            View view = (View) ((ArrayList) list).get(i17 - 1);
            this.f136459q = view;
            k(view, this.f136464v - 1);
            addView(this.f136459q, 0);
            if (this.f136452g != null) {
                int i19 = this.f136450e.f388396c;
                if (i19 == 1) {
                    this.f136459q.setTranslationY(-E.heightPixels);
                } else if (i19 == 2) {
                    this.f136459q.setTranslationY(E.heightPixels);
                } else if (i19 == 3) {
                    this.f136459q.setTranslationX(-E.widthPixels);
                } else if (i19 == 4) {
                    this.f136459q.setTranslationX(E.widthPixels);
                }
            }
            View view2 = this.f136459q;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/f2f/ui/ShuffleView", "playShuffle", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(view2, "com/tencent/mm/plugin/luckymoney/f2f/ui/ShuffleView", "playShuffle", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f136453h.addUpdateListener(new f0(this, i16));
            this.f136453h.addListener(new g0(this));
        }
        this.f136453h.start();
    }

    public final void j(int i16) {
        if (i16 < 0 || i16 >= this.f136464v) {
            return;
        }
        m2.j("ShuffleView", "select card " + i16, null);
        if (this.f136454i.isStarted()) {
            this.f136454i.cancel();
        }
        this.f136454i.removeAllUpdateListeners();
        this.f136454i.removeAllListeners();
        this.f136460r = (View) ((ArrayList) this.f136449d).get(i16);
        this.f136461s = i16;
        this.f136462t = null;
        this.f136463u = -1;
        if (this.f136450e.f388395b == 4) {
            if (i16 > 0) {
                this.f136454i.addUpdateListener(new m0(this, i16 - 1, (this.f136464v - 1) - i16));
            } else {
                this.f136454i.addUpdateListener(new n0(this));
            }
        }
        this.f136454i.start();
    }

    public final void k(View view, int i16) {
        v0 v0Var = this.f136450e;
        int i17 = v0Var.f388394a;
        if (i17 == 1) {
            v0Var.getClass();
            view.setScaleX(1.0f - (0.01f * i16));
            view.setTranslationY(h(i16));
        } else if (i17 == 2) {
            view.setScaleY(1.0f - (v0Var.f388397d * i16));
            view.setTranslationX(g(i16));
        }
    }

    public final void l() {
        if (this.f136464v <= 1) {
            this.f136465w = 0.0f;
            this.f136466x = 0.0f;
            return;
        }
        List list = this.f136449d;
        ((View) ((ArrayList) list).get(0)).getWidth();
        ((View) ((ArrayList) list).get(0)).getHeight();
        int i16 = this.f136450e.f388394a;
        if (i16 != 2) {
            if (i16 == 1) {
                this.f136466x = (((View) ((ArrayList) list).get(0)).getHeight() * 1.0f) / this.f136464v;
            }
        } else {
            float width = (((View) ((ArrayList) list).get(0)).getWidth() * 1.5f) / this.f136464v;
            this.f136465w = width;
            if (width > ((View) ((ArrayList) list).get(0)).getWidth() * 0.23f) {
                this.f136465w = ((View) ((ArrayList) list).get(0)).getWidth() * 0.23f;
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z16;
        if (this.A) {
            return true;
        }
        int x16 = (int) motionEvent.getX();
        int y16 = (int) motionEvent.getY();
        if (this.f136464v <= 0) {
            return false;
        }
        getHeight();
        List list = this.f136449d;
        ((View) ((ArrayList) list).get(0)).getHeight();
        int height = ((View) ((ArrayList) list).get(0)).getHeight() / 7;
        if (y16 < (getHeight() - ((View) ((ArrayList) list).get(0)).getHeight()) - (((View) ((ArrayList) list).get(0)).getHeight() / 7)) {
            if (this.f136460r == null || motionEvent.getActionMasked() != 0) {
                View view = this.f136462t;
                if (view != null && view.getTranslationY() == (-this.f136462t.getHeight()) / 7) {
                    u0 u0Var = this.f136457o;
                    if (u0Var != null) {
                        ((f) u0Var).b(this.f136463u, this.f136464v);
                    }
                    j(this.f136463u);
                } else if (this.f136462t != null) {
                    e();
                }
            } else {
                u0 u0Var2 = this.f136457o;
                if (u0Var2 != null) {
                    ((f) u0Var2).a(this.f136461s, this.f136464v);
                }
                d();
            }
            return false;
        }
        int i16 = 0;
        while (true) {
            if (i16 >= this.f136464v) {
                z16 = false;
                break;
            }
            Rect rectF = f(i16);
            if (rectF != null && rectF.contains(x16, y16)) {
                z16 = true;
                break;
            }
            i16++;
        }
        if (!z16) {
            motionEvent.getActionMasked();
            if (this.f136460r == null || motionEvent.getActionMasked() != 0) {
                View view2 = this.f136462t;
                if (view2 != null && view2.getTranslationY() == (-this.f136462t.getHeight()) / 7) {
                    u0 u0Var3 = this.f136457o;
                    if (u0Var3 != null) {
                        ((f) u0Var3).b(this.f136463u, this.f136464v);
                    }
                    j(this.f136463u);
                } else if (this.f136462t != null) {
                    e();
                }
            } else {
                u0 u0Var4 = this.f136457o;
                if (u0Var4 != null) {
                    ((f) u0Var4).a(this.f136461s, this.f136464v);
                }
                d();
            }
        }
        if (this.f136464v <= 1) {
            return false;
        }
        GestureDetector gestureDetector = this.D;
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Collections.reverse(arrayList);
        a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/f2f/ui/ShuffleView", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        boolean zOnTouchEvent = gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0));
        a.g(gestureDetector, zOnTouchEvent, "com/tencent/mm/plugin/luckymoney/f2f/ui/ShuffleView", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        m2.j("ShuffleView", "ret:%s,action:%s", Boolean.valueOf(zOnTouchEvent), Integer.valueOf(motionEvent.getActionMasked()));
        if (!zOnTouchEvent && motionEvent.getActionMasked() == 1) {
            View view3 = this.f136462t;
            if (view3 != null && view3.getTranslationY() == (-this.f136462t.getHeight()) / 7) {
                u0 u0Var5 = this.f136457o;
                if (u0Var5 != null) {
                    ((f) u0Var5).b(this.f136463u, this.f136464v);
                }
                j(this.f136463u);
            } else if (this.f136462t != null) {
                e();
            }
        }
        return true;
    }

    public void setAllShuffleCards(List<View> list) {
        List list2 = this.f136449d;
        ((ArrayList) list2).clear();
        ((ArrayList) list2).addAll(list);
        this.f136461s = 0;
        this.f136460r = null;
        this.f136463u = -1;
        this.f136462t = null;
        removeAllViews();
        ArrayList arrayList = (ArrayList) list2;
        if (arrayList.size() > 100) {
            this.f136464v = 100;
        } else {
            int size = arrayList.size();
            this.f136464v = size;
            if (size == 1) {
                View viewFindViewById = ((View) arrayList.get(0)).findViewById(R.id.j1z);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/f2f/ui/ShuffleView", "fitCards", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                a.f(viewFindViewById, "com/tencent/mm/plugin/luckymoney/f2f/ui/ShuffleView", "fitCards", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        for (int i16 = this.f136464v - 1; i16 >= 0; i16--) {
            addView((View) arrayList.get(i16));
        }
        addOnLayoutChangeListener(new k0(this));
    }

    public void setCardListener(u0 u0Var) {
        this.f136457o = u0Var;
    }

    public void setEnterAnimator(ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f136452g;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
            this.f136452g.cancel();
        }
        this.f136452g = valueAnimator;
        if (valueAnimator != null) {
            valueAnimator.addUpdateListener(new j0(this));
        }
    }

    public void setEnterAnimatorListener(t0 t0Var) {
        this.f136456n = t0Var;
    }

    public void setExitAnimator(ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f136451f;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
            this.f136451f.cancel();
        }
        this.f136451f = valueAnimator;
        if (valueAnimator != null) {
            valueAnimator.addUpdateListener(new i0(this));
        }
    }

    public void setExitAnimatorListener(t0 t0Var) {
        this.f136455m = t0Var;
    }

    public void setShuffleSetting(v0 v0Var) {
        this.f136450e = v0Var;
        this.f136453h = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(v0Var.f388398e);
        this.f136454i = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(80);
    }
}
