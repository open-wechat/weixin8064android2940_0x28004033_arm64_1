package tc;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import g4.a1;
import g4.o1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public final class f extends FrameLayout {

    /* renamed from: d */
    public View f363414d;

    /* renamed from: e */
    public final View f363415e;

    /* renamed from: f */
    public int f363416f;

    /* renamed from: g */
    public boolean f363417g;

    /* renamed from: h */
    public final int[] f363418h;

    /* renamed from: i */
    public l f363419i;

    /* renamed from: m */
    public final WeakHashMap f363420m;

    /* renamed from: n */
    public final Runnable f363421n;

    /* renamed from: o */
    public final Runnable f363422o;

    /* renamed from: p */
    public final Set f363423p;

    public f(Context context, View view) {
        super(context);
        this.f363416f = -1;
        this.f363417g = false;
        this.f363418h = new int[2];
        this.f363420m = new WeakHashMap();
        this.f363421n = new b(this);
        this.f363422o = new c(this);
        this.f363423p = new HashSet();
        super.setId(R.id.cre);
        this.f363415e = view;
    }

    public static f b(View view) {
        return (f) view.getRootView().findViewById(R.id.cre);
    }

    public static h c(View view) {
        f fVarB = b(view);
        if (fVarB == null) {
            return null;
        }
        if (fVarB.getOnLayoutListener() == null || !(fVarB.getOnLayoutListener() instanceof h)) {
            fVarB.setOnLayoutListener(new h());
        }
        fVarB.getViewTreeObserver().addOnGlobalLayoutListener(new a(fVarB, new WeakReference(fVarB)));
        return (h) fVarB.getOnLayoutListener();
    }

    public void a(View view, boolean z16) {
        View view2 = this.f363414d;
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/liteapp/utils/AppBrandInputRootFrameLayout", "addBottomPanel", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/liteapp/utils/AppBrandInputRootFrameLayout", "addBottomPanel", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f363414d = null;
        }
        if (this != view.getParent()) {
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.f363414d = view;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            super.addView(view, layoutParams);
            e eVar = new e(null);
            eVar.f363412a = z16;
            this.f363420m.put(view, eVar);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (view == this.f363415e || view == this.f363414d) {
            super.addView(view);
        }
    }

    @Override // android.view.ViewGroup
    public boolean addViewInLayout(View view, int i16, ViewGroup.LayoutParams layoutParams) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View view;
        e eVar = (e) this.f363420m.get(this.f363414d);
        if (eVar != null && eVar.f363412a && (view = this.f363414d) != null && view.isShown() && motionEvent.getAction() == 0) {
            float rawY = motionEvent.getRawY();
            View view2 = this.f363414d;
            int[] iArr = this.f363418h;
            view2.getLocationOnScreen(iArr);
            float f16 = iArr[1];
            float height = this.f363414d.getHeight() + f16;
            if (rawY < f16 || rawY > height) {
                View view3 = this.f363414d;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view3, arrayList.toArray(), "com/tencent/liteapp/utils/AppBrandInputRootFrameLayout", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/liteapp/utils/AppBrandInputRootFrameLayout", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public View getCurrentBottomPanel() {
        return this.f363414d;
    }

    public l getOnLayoutListener() {
        return this.f363419i;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        this.f363417g = true;
        super.onLayout(z16, i16, i17, i18, i19);
        this.f363417g = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        int i18 = this.f363416f;
        if (i18 > 0) {
            i17 = View.MeasureSpec.makeMeasureSpec(i18, 1073741824);
        }
        super.onMeasure(i16, i17);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f363420m.remove(view);
    }

    public void setForceHeight(int i16) {
        boolean z16 = i16 != this.f363416f;
        this.f363416f = i16;
        if (z16) {
            WeakHashMap weakHashMap = o1.f235921a;
            if (a1.c(this) && !this.f363417g) {
                requestLayout();
            }
        }
    }

    @Override // android.view.View
    public void setId(int i16) {
    }

    public void setOnLayoutListener(l lVar) {
        this.f363419i = lVar;
    }

    @Override // android.view.ViewGroup
    public boolean addViewInLayout(View view, int i16, ViewGroup.LayoutParams layoutParams, boolean z16) {
        return false;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i16) {
        if (view == this.f363415e || view == this.f363414d) {
            super.addView(view, i16);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i16, int i17) {
        if (view == this.f363415e || view == this.f363414d) {
            super.addView(view, i16, i17);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (view == this.f363415e || view == this.f363414d) {
            super.addView(view, layoutParams);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i16, ViewGroup.LayoutParams layoutParams) {
        if (view == this.f363415e || view == this.f363414d) {
            super.addView(view, i16, layoutParams);
        }
    }
}
