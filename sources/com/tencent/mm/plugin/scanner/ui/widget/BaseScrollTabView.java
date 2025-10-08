package com.tencent.mm.plugin.scanner.ui.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.os.Vibrator;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import di5.a;
import fo3.b2;
import fo3.c;
import fo3.c2;
import fo3.d;
import fo3.d2;
import fo3.e;
import fo3.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oa.b;
import oh5.l;
import ph5.c0;
import ph5.n0;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010!\u001a\u00020 \u0012\b\u0010#\u001a\u0004\u0018\u00010\"\u00a2\u0006\u0004\b$\u0010%B#\b\u0016\u0012\u0006\u0010!\u001a\u00020 \u0012\b\u0010#\u001a\u0004\u0018\u00010\"\u0012\u0006\u0010&\u001a\u00020\t\u00a2\u0006\u0004\b$\u0010'J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003H\u0016J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\tR\"\u0010\u001f\u001a\u00020\u00038\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e\u00a8\u0006("}, d2 = {"Lcom/tencent/mm/plugin/scanner/ui/widget/BaseScrollTabView;", "Landroid/widget/LinearLayout;", "", "", "enable", "Loh5/f0;", "setEnableSwitchTab", "enabled", "setEnabled", "", b.INDEX, "setSelectedTab", "Lfo3/d2;", "tabOnSelectedListener", "setOnTabChangedListener", "Lfo3/b2;", "tabOnClickListener", "setOnTabClickListener", "Lfo3/c2;", "tabOnScrollListener", "setOnTabScrollListener", "Lfo3/g;", "getSelectedTab", "importantForAccessibility", "setTabViewImportantForAccessibility", "F", "Z", "getCanVibrate", "()Z", "setCanVibrate", "(Z)V", "canVibrate", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-scan_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public class BaseScrollTabView extends LinearLayout {
    public static final /* synthetic */ int H = 0;
    public float A;
    public int B;
    public boolean C;
    public boolean D;
    public Vibrator E;

    /* renamed from: F, reason: from kotlin metadata */
    public boolean canVibrate;
    public final GestureDetector G;

    /* renamed from: d */
    public LinearLayout f150327d;

    /* renamed from: e */
    public View f150328e;

    /* renamed from: f */
    public boolean f150329f;

    /* renamed from: g */
    public final ArrayList f150330g;

    /* renamed from: h */
    public int f150331h;

    /* renamed from: i */
    public int f150332i;

    /* renamed from: m */
    public int f150333m;

    /* renamed from: n */
    public boolean f150334n;

    /* renamed from: o */
    public final LinearInterpolator f150335o;

    /* renamed from: p */
    public final ArrayList f150336p;

    /* renamed from: q */
    public boolean f150337q;

    /* renamed from: r */
    public d2 f150338r;

    /* renamed from: s */
    public c2 f150339s;

    /* renamed from: t */
    public int f150340t;

    /* renamed from: u */
    public float f150341u;

    /* renamed from: v */
    public float f150342v;

    /* renamed from: w */
    public float f150343w;

    /* renamed from: x */
    public float f150344x;

    /* renamed from: y */
    public VelocityTracker f150345y;

    /* renamed from: z */
    public float f150346z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseScrollTabView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public static void a(BaseScrollTabView baseScrollTabView, int i16, float f16, float f17, long j16, a aVar, int i17, Object obj) {
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator viewPropertyAnimatorTranslationX;
        ViewPropertyAnimator updateListener;
        ViewPropertyAnimator listener;
        ViewPropertyAnimator duration;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateScrollX");
        }
        if ((i17 & 8) != 0) {
            j16 = 150;
        }
        if ((i17 & 16) != 0) {
            aVar = fo3.a.f232353d;
        }
        if (baseScrollTabView.f150334n) {
            return;
        }
        m2.j("MicroMsg.BaseScrollTabView", "animateScrollX targetIndex: %d, fromTransX: %f, toTransX: %f", Integer.valueOf(i16), Float.valueOf(f16), Float.valueOf(f17));
        baseScrollTabView.f150334n = true;
        LinearLayout linearLayout = baseScrollTabView.f150327d;
        if (linearLayout == null) {
            o.o("container");
            throw null;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = linearLayout.animate();
        if (viewPropertyAnimatorAnimate == null || (interpolator = viewPropertyAnimatorAnimate.setInterpolator(baseScrollTabView.f150335o)) == null || (viewPropertyAnimatorTranslationX = interpolator.translationX(f17)) == null || (updateListener = viewPropertyAnimatorTranslationX.setUpdateListener(new fo3.b(f16, f17, baseScrollTabView))) == null || (listener = updateListener.setListener(new c(aVar, baseScrollTabView))) == null || (duration = listener.setDuration(j16)) == null) {
            return;
        }
        duration.start();
    }

    public final void b(int i16, int i17, boolean z16, int i18) {
        if (i16 == i17) {
            return;
        }
        g(i16);
        LinearLayout linearLayout = this.f150327d;
        if (linearLayout == null) {
            o.o("container");
            throw null;
        }
        float translationX = linearLayout.getTranslationX();
        float fC = c(i17);
        LinearLayout linearLayout2 = this.f150327d;
        if (linearLayout2 == null) {
            o.o("container");
            throw null;
        }
        linearLayout2.getTranslationX();
        this.f150332i = i17;
        if (z16) {
            a(this, i17, translationX, fC, 0L, new d(this, i17, i18), 8, null);
            return;
        }
        LinearLayout linearLayout3 = this.f150327d;
        if (linearLayout3 == null) {
            o.o("container");
            throw null;
        }
        linearLayout3.setTranslationX(fC);
        e(i17, i18);
    }

    public final float c(int i16) {
        l lVar = (l) n0.Y(this.f150336p, i16);
        if (lVar != null) {
            return (((Number) lVar.f319907d).floatValue() + ((Number) lVar.f319908e).floatValue()) / 2;
        }
        return 0.0f;
    }

    public final void d(float f16, boolean z16) {
        this.canVibrate = true;
        float fC = c(this.f150332i);
        c2 c2Var = this.f150339s;
        if (c2Var != null) {
            c2Var.b(this.f150332i, f16 - fC, 0.0f);
        }
        if (z16) {
            if (this.f150340t != 2) {
                this.f150340t = 2;
                c2 c2Var2 = this.f150339s;
                if (c2Var2 != null) {
                    c2Var2.a(2);
                    return;
                }
                return;
            }
            return;
        }
        if (z16 || this.f150340t == 3) {
            return;
        }
        this.f150340t = 3;
        c2 c2Var3 = this.f150339s;
        if (c2Var3 != null) {
            c2Var3.a(3);
        }
    }

    public final void e(int i16, int i17) {
        Vibrator vibrator;
        g gVar = (g) n0.Y(this.f150330g, i16);
        if (gVar != null) {
            f(gVar, i16);
            ScrollTab scrollTab = (ScrollTab) gVar;
            StringBuilder sb6 = new StringBuilder();
            TextView textView = scrollTab.f150435d;
            if (textView == null) {
                o.o("tabTitle");
                throw null;
            }
            sb6.append((Object) textView.getText());
            sb6.append(scrollTab.getContext().getString(R.string.iaq));
            String string = sb6.toString();
            TextView textView2 = scrollTab.f150435d;
            if (textView2 == null) {
                o.o("tabTitle");
                throw null;
            }
            Objects.toString(textView2.getText());
            TextView textView3 = scrollTab.f150435d;
            if (textView3 == null) {
                o.o("tabTitle");
                throw null;
            }
            textView3.setTextColor(scrollTab.getResources().getColor(R.color.a3o));
            TextView textView4 = scrollTab.f150435d;
            if (textView4 == null) {
                o.o("tabTitle");
                throw null;
            }
            textView4.setContentDescription(string);
            TextView textView5 = scrollTab.f150435d;
            if (textView5 == null) {
                o.o("tabTitle");
                throw null;
            }
            textView5.setAlpha(1.0f);
            TextView textView6 = scrollTab.f150435d;
            if (textView6 == null) {
                o.o("tabTitle");
                throw null;
            }
            TextPaint paint = textView6.getPaint();
            if (paint != null) {
                paint.setStyle(Paint.Style.FILL_AND_STROKE);
            }
            TextView textView7 = scrollTab.f150435d;
            if (textView7 == null) {
                o.o("tabTitle");
                throw null;
            }
            TextPaint paint2 = textView7.getPaint();
            if (paint2 != null) {
                paint2.setStrokeWidth(0.8f);
            }
            d2 d2Var = this.f150338r;
            if (d2Var != null) {
                d2Var.a(gVar.getF150436e(), i17);
            }
            if (!this.canVibrate || (vibrator = this.E) == null) {
                return;
            }
            vibrator.vibrate(10L);
        }
    }

    public void f(g tab, int i16) {
        o.g(tab, "tab");
    }

    public final void g(int i16) {
        g gVar = (g) n0.Y(this.f150330g, i16);
        if (gVar != null) {
            h(gVar, i16);
            ScrollTab scrollTab = (ScrollTab) gVar;
            TextView textView = scrollTab.f150435d;
            if (textView == null) {
                o.o("tabTitle");
                throw null;
            }
            Objects.toString(textView.getText());
            TextView textView2 = scrollTab.f150435d;
            if (textView2 == null) {
                o.o("tabTitle");
                throw null;
            }
            Objects.toString(textView2.getText());
            TextView textView3 = scrollTab.f150435d;
            if (textView3 == null) {
                o.o("tabTitle");
                throw null;
            }
            textView3.setTextColor(scrollTab.getResources().getColor(R.color.a3o));
            TextView textView4 = scrollTab.f150435d;
            if (textView4 == null) {
                o.o("tabTitle");
                throw null;
            }
            textView4.setContentDescription(textView4.getText());
            TextView textView5 = scrollTab.f150435d;
            if (textView5 == null) {
                o.o("tabTitle");
                throw null;
            }
            textView5.setAlpha(0.5f);
            TextView textView6 = scrollTab.f150435d;
            if (textView6 == null) {
                o.o("tabTitle");
                throw null;
            }
            TextPaint paint = textView6.getPaint();
            if (paint != null) {
                paint.setStyle(Paint.Style.FILL);
            }
            d2 d2Var = this.f150338r;
            if (d2Var != null) {
                d2Var.b(gVar.getF150436e());
            }
        }
    }

    public final boolean getCanVibrate() {
        return this.canVibrate;
    }

    public g getSelectedTab() {
        int i16 = this.f150332i;
        if (i16 < 0) {
            return null;
        }
        ArrayList arrayList = this.f150330g;
        if (i16 < arrayList.size()) {
            return (g) arrayList.get(this.f150332i);
        }
        return null;
    }

    public void h(g tab, int i16) {
        o.g(tab, "tab");
    }

    public void i() {
        m2.j("MicroMsg.BaseScrollTabView", "removeAllTabs", null);
        ArrayList<Object> arrayList = this.f150330g;
        for (Object obj : arrayList) {
            o.e(obj, "null cannot be cast to non-null type android.view.View");
            View view = (View) obj;
            LinearLayout linearLayout = this.f150327d;
            if (linearLayout == null) {
                o.o("container");
                throw null;
            }
            linearLayout.removeView(view);
        }
        arrayList.clear();
    }

    public void j(int i16, int i17) {
        m2.j("MicroMsg.BaseScrollTabView", "setSelectedTab last: %d, selected: %d, isScrollingX: %b, tabTranslationInited: %b, tabSelectedAction: %d", Integer.valueOf(this.f150332i), Integer.valueOf(i16), Boolean.valueOf(this.f150334n), Boolean.valueOf(this.f150337q), Integer.valueOf(i17));
        int i18 = this.f150332i;
        if (i18 == i16 || this.f150334n) {
            return;
        }
        if (i18 == -1) {
            i18 = 0;
        }
        if (this.f150337q) {
            b(i18, i16, true, i17);
        } else {
            this.f150333m = i16;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null) {
            motionEvent.getAction();
        }
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (zOnInterceptTouchEvent) {
            return zOnInterceptTouchEvent;
        }
        if (!this.f150329f) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        boolean z16 = false;
        if (motionEvent == null) {
            return false;
        }
        if (this.f150345y == null) {
            this.f150345y = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.f150345y;
        o.d(velocityTracker);
        velocityTracker.addMovement(motionEvent);
        VelocityTracker velocityTracker2 = this.f150345y;
        o.d(velocityTracker2);
        velocityTracker2.computeCurrentVelocity(1000);
        VelocityTracker velocityTracker3 = this.f150345y;
        o.d(velocityTracker3);
        int xVelocity = (int) velocityTracker3.getXVelocity();
        VelocityTracker velocityTracker4 = this.f150345y;
        o.d(velocityTracker4);
        int yVelocity = (int) velocityTracker4.getYVelocity();
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            motionEvent.getRawX();
            motionEvent.getRawY();
            LinearLayout linearLayout = this.f150327d;
            if (linearLayout == null) {
                o.o("container");
                throw null;
            }
            linearLayout.getTranslationX();
            this.f150343w = motionEvent.getRawX();
            this.f150344x = motionEvent.getRawY();
            LinearLayout linearLayout2 = this.f150327d;
            if (linearLayout2 == null) {
                o.o("container");
                throw null;
            }
            this.f150346z = linearLayout2.getTranslationX();
        } else if (action != 1 && action == 2) {
            float rawX = motionEvent.getRawX() - this.f150343w;
            float rawY = motionEvent.getRawY() - this.f150344x;
            if (Math.abs(xVelocity) > Math.abs(yVelocity) && Math.abs(rawX) > Math.abs(rawY) && Math.abs(rawX) >= 5.0f) {
                z16 = true;
            }
        }
        motionEvent.getAction();
        return z16;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        this.f150331h = oj.h(getContext()).x;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE), i17);
        if (getMeasuredWidth() != 0) {
            int measuredWidth = getMeasuredWidth();
            int i18 = this.f150331h;
            if (measuredWidth < i18) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(i18, 1073741824), i17);
            }
        }
        if (getMeasuredWidth() != 0) {
            View view = this.f150328e;
            if (view == null) {
                o.o("dotView");
                throw null;
            }
            view.getMeasuredWidth();
            View view2 = this.f150328e;
            if (view2 == null) {
                o.o("dotView");
                throw null;
            }
            view2.setTranslationX((this.f150331h / 2.0f) - view2.getMeasuredWidth());
            ArrayList arrayList = this.f150336p;
            arrayList.clear();
            float f16 = this.f150331h / 2.0f;
            ArrayList arrayList2 = this.f150330g;
            Iterator it = arrayList2.iterator();
            int i19 = 0;
            int measuredWidth2 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i26 = i19 + 1;
                if (i19 < 0) {
                    c0.p();
                    throw null;
                }
                Object obj = (g) next;
                o.e(obj, "null cannot be cast to non-null type android.view.View");
                View view3 = (View) obj;
                float f17 = f16 - measuredWidth2;
                measuredWidth2 += view3.getMeasuredWidth();
                arrayList.add(new l(Float.valueOf(f17 - view3.getMeasuredWidth()), Float.valueOf(f17)));
                view3.getMeasuredWidth();
                i19 = i26;
            }
            this.f150337q = true;
            Object obj2 = (g) n0.X(arrayList2);
            if (obj2 == null || ((View) obj2).getMeasuredWidth() == 0) {
                return;
            }
            int i27 = this.f150333m;
            if (i27 != -1) {
                b(this.f150332i, i27, false, 0);
                this.f150333m = -1;
                return;
            }
            int i28 = this.f150332i;
            if (i28 == -1 || i28 == 0) {
                float fC = c(0);
                LinearLayout linearLayout = this.f150327d;
                if (linearLayout == null) {
                    o.o("container");
                    throw null;
                }
                linearLayout.setTranslationX(fC);
                b(this.f150332i, 0, false, 0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0227  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r19) {
        /*
            Method dump skipped, instructions count: 688
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.widget.BaseScrollTabView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setCanVibrate(boolean z16) {
        this.canVibrate = z16;
    }

    public void setEnableSwitchTab(boolean z16) {
        this.f150329f = z16;
    }

    @Override // android.view.View
    public void setEnabled(boolean z16) {
        super.setEnabled(z16);
        Iterator it = this.f150330g.iterator();
        while (it.hasNext()) {
            ((g) it.next()).setTabEnabled(z16);
        }
        View view = this.f150328e;
        if (view != null) {
            view.setEnabled(z16);
        } else {
            o.o("dotView");
            throw null;
        }
    }

    public void setOnTabChangedListener(d2 tabOnSelectedListener) {
        o.g(tabOnSelectedListener, "tabOnSelectedListener");
        this.f150338r = tabOnSelectedListener;
    }

    public void setOnTabClickListener(b2 tabOnClickListener) {
        o.g(tabOnClickListener, "tabOnClickListener");
    }

    public void setOnTabScrollListener(c2 tabOnScrollListener) {
        o.g(tabOnScrollListener, "tabOnScrollListener");
        this.f150339s = tabOnScrollListener;
    }

    public void setSelectedTab(int i16) {
        j(i16, 0);
    }

    public final void setTabViewImportantForAccessibility(int i16) {
        ArrayList<Object> arrayList = this.f150330g;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        for (Object obj : arrayList) {
            if (obj instanceof View) {
                StringBuilder sb6 = new StringBuilder("setTabViewImportantForAccessibility :");
                View view = (View) obj;
                sb6.append(view.getImportantForAccessibility());
                sb6.append("  ");
                sb6.append(i16);
                m2.j("MicroMsg.BaseScrollTabView", sb6.toString(), null);
                view.setImportantForAccessibility(i16);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseScrollTabView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        Object systemService;
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f150329f = true;
        this.f150330g = new ArrayList();
        this.f150332i = -1;
        this.f150333m = -1;
        this.f150335o = new LinearInterpolator();
        this.f150336p = new ArrayList();
        this.f150340t = 1;
        this.B = -1;
        this.G = new GestureDetector(getContext(), new e(this));
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bp2, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.mci);
        o.f(viewFindViewById, "findViewById(...)");
        this.f150327d = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.mcj);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f150328e = viewFindViewById2;
        getResources().getDimensionPixelSize(R.dimen.f);
        if (this.E != null || (systemService = getContext().getSystemService("vibrator")) == null) {
            return;
        }
        this.E = (Vibrator) systemService;
    }
}
