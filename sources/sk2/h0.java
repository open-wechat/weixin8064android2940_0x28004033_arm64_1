package sk2;

import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.r2;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.i6;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderInterceptHorizontalLinearLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.qg;
import dz0.a7;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import m00.k0;

/* loaded from: classes2.dex */
public final class h0 extends f0 {
    public final int A;
    public i6 B;
    public boolean C;
    public boolean D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.A = getActivity().getResources().getDimensionPixelSize(R.dimen.f36530db);
        this.D = true;
    }

    @Override // sk2.j
    public void B3(int i16, long j16, float f16) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        LinearInterpolator linearInterpolator;
        View view = this.f356979e;
        if (view != null && view.getVisibility() == 8) {
            return;
        }
        int i17 = -i16;
        if (this.C) {
            i17 += qg.a(getActivity()).f196355b;
            linearInterpolator = null;
        } else {
            linearInterpolator = new LinearInterpolator();
        }
        RecyclerView recyclerView = this.f356981g;
        if (recyclerView != null) {
            recyclerView.a1(0, i17, linearInterpolator);
        }
        View view2 = this.f356979e;
        if (view2 != null) {
            view2.removeCallbacks(this.f356965t);
        }
        View view3 = this.f356979e;
        if (view3 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/finder/share/FinderShareGuideBaseUIC", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/share/FinderShareGuideBaseUIC", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (this.D) {
            V3("setupCallbacks");
        } else {
            RecyclerView recyclerView2 = this.f356981g;
            if (recyclerView2 != null) {
                recyclerView2.postDelayed(new g0(this), 260L);
            }
        }
        this.f356969x = false;
    }

    @Override // sk2.j
    public int D3() {
        return 1;
    }

    @Override // sk2.f0, sk2.j
    public int E3() {
        return R.id.mcg;
    }

    @Override // sk2.f0, sk2.j
    public void G3(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.G3(recyclerView);
        View view = this.f356979e;
        if (view != null) {
            view.setPadding(0, 0, 0, this.A);
        }
        View view2 = this.f356979e;
        if (view2 != null) {
            view2.setBackgroundResource(R.drawable.d0u);
        }
        RecyclerView recyclerView2 = this.f356981g;
        r2 onFlingListener = recyclerView2 != null ? recyclerView2.getOnFlingListener() : null;
        this.B = onFlingListener instanceof i6 ? (i6) onFlingListener : null;
    }

    @Override // sk2.j
    public void L3(float f16, long j16) {
        if (!V3("destroyCallbacks")) {
            i6 i6Var = this.B;
            if (i6Var != null) {
                i6Var.b(null);
            }
            RecyclerView recyclerView = this.f356981g;
            if (recyclerView != null) {
                recyclerView.setOnFlingListener(null);
            }
            this.D = false;
        }
        RecyclerView recyclerView2 = this.f356981g;
        if (recyclerView2 != null) {
            recyclerView2.a1(0, R3(), new LinearInterpolator());
        }
    }

    @Override // sk2.f0, sk2.j
    public boolean M3() {
        return ((Number) ((o32.g) ((oh5.n) a20.f119122m3).getValue()).p()).intValue() != 1 && !((a7) ((k0) n0.c(k0.class))).f217060d && ((Number) ((o32.g) ((oh5.n) a20.D2).getValue()).p()).intValue() == 0 && ((Number) ((o32.g) ((oh5.n) a20.A2).getValue()).p()).intValue() == 1 && j42.e.a() && ((Boolean) a20.f118939a.p0().p()).booleanValue();
    }

    @Override // sk2.f0
    public boolean O3() {
        a20 a20Var = a20.f118939a;
        return ((Boolean) ((o32.g) ((oh5.n) a20.Xb).getValue()).p()).booleanValue();
    }

    @Override // sk2.f0
    public void Q3(MotionEvent event) {
        FinderInterceptHorizontalLinearLayout newSeekBarTouchArea;
        h3 h3VarO0;
        kotlin.jvm.internal.o.g(event, "event");
        View view = this.f356979e;
        if (view != null && view.getVisibility() == 0) {
            RecyclerView recyclerView = this.f356981g;
            View view2 = (recyclerView == null || (h3VarO0 = recyclerView.o0(0)) == null) ? null : h3VarO0.itemView;
            View viewFindViewById = view2 != null ? view2.findViewById(R.id.r8c) : null;
            FinderFullSeekBarLayout finderFullSeekBarLayout = view2 != null ? (FinderFullSeekBarLayout) view2.findViewById(R.id.ghd) : null;
            int actionMasked = event.getActionMasked();
            if (actionMasked == 0) {
                this.f356970y = event.getY();
                return;
            }
            if (actionMasked == 1) {
                float y16 = event.getY() - this.f356970y;
                if (y16 <= 0.0f || y16 <= this.f356971z) {
                    if (!(viewFindViewById != null && U3(viewFindViewById, event))) {
                        return;
                    }
                }
                P3();
                return;
            }
            if (actionMasked != 2) {
                if (actionMasked == 5 && event.getPointerCount() >= 2) {
                    P3();
                    return;
                }
                return;
            }
            if (viewFindViewById != null && U3(viewFindViewById, event)) {
                if ((finderFullSeekBarLayout == null || (newSeekBarTouchArea = finderFullSeekBarLayout.getNewSeekBarTouchArea()) == null || !newSeekBarTouchArea.isHorizontalEvent) ? false : true) {
                    P3();
                }
            }
        }
    }

    @Override // sk2.f0
    public void S3() {
        this.C = true;
        j.C3(this, R3(), 260L, 0.0f, 4, null);
    }

    public final boolean U3(View view, MotionEvent motionEvent) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        if (rawX < iArr[0] || rawX > r3 + view.getWidth()) {
            return false;
        }
        int i16 = iArr[1];
        return rawY >= ((float) i16) && rawY <= ((float) (i16 + view.getHeight()));
    }

    public final boolean V3(String str) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Class superclass;
        Class superclass2;
        Method declaredMethod;
        try {
            if (this.B != null && (superclass = i6.class.getSuperclass()) != null && (superclass2 = superclass.getSuperclass()) != null && (declaredMethod = superclass2.getDeclaredMethod(str, new Class[0])) != null) {
                declaredMethod.setAccessible(true);
                i6 i6Var = this.B;
                kotlin.jvm.internal.o.e(i6Var, "null cannot be cast to non-null type androidx.recyclerview.widget.SnapHelper");
                declaredMethod.invoke(i6Var, new Object[0]);
            }
            return true;
        } catch (Exception e16) {
            m2.j("FinderShareGuideScrollTipUIC", e16.getMessage(), null);
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.A = getActivity().getResources().getDimensionPixelSize(R.dimen.f36530db);
        this.D = true;
    }
}
