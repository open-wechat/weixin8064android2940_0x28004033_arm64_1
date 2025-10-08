package o9;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.i0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.mm.R;
import g4.o1;

/* loaded from: classes6.dex */
public class i extends i0 {

    /* renamed from: f */
    public BottomSheetBehavior f317359f;

    /* renamed from: g */
    public boolean f317360g;

    /* renamed from: h */
    public boolean f317361h;

    /* renamed from: i */
    public boolean f317362i;

    /* renamed from: m */
    public final c f317363m;

    public i(Context context, int i16) {
        if (i16 == 0) {
            TypedValue typedValue = new TypedValue();
            i16 = context.getTheme().resolveAttribute(R.attr.b5, typedValue, true) ? typedValue.resourceId : R.style.rf;
        }
        super(context, i16);
        this.f317360g = true;
        this.f317361h = true;
        this.f317363m = new h(this);
        v(1);
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        BottomSheetBehavior bottomSheetBehavior = this.f317359f;
        if (bottomSheetBehavior == null || bottomSheetBehavior.f26076r != 5) {
            return;
        }
        bottomSheetBehavior.B(4);
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z16) {
        super.setCancelable(z16);
        if (this.f317360g != z16) {
            this.f317360g = z16;
            BottomSheetBehavior bottomSheetBehavior = this.f317359f;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.f26074p = z16;
            }
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z16) {
        super.setCanceledOnTouchOutside(z16);
        if (z16 && !this.f317360g) {
            this.f317360g = true;
        }
        this.f317361h = z16;
        this.f317362i = true;
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void setContentView(int i16) {
        super.setContentView(w(i16, null, null));
    }

    public final View w(int i16, View view, ViewGroup.LayoutParams layoutParams) {
        FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), R.layout.a3s, null);
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) frameLayout.findViewById(R.id.cj4);
        if (i16 != 0 && view == null) {
            view = getLayoutInflater().inflate(i16, (ViewGroup) coordinatorLayout, false);
        }
        FrameLayout frameLayout2 = (FrameLayout) coordinatorLayout.findViewById(R.id.cv0);
        BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y(frameLayout2);
        this.f317359f = bottomSheetBehaviorY;
        bottomSheetBehaviorY.f26084z = this.f317363m;
        bottomSheetBehaviorY.f26074p = this.f317360g;
        if (layoutParams == null) {
            frameLayout2.addView(view);
        } else {
            frameLayout2.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(R.id.ohv).setOnClickListener(new e(this));
        o1.l(frameLayout2, new f(this));
        frameLayout2.setOnTouchListener(new g(this));
        return frameLayout;
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(w(0, view, null));
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(w(0, view, layoutParams));
    }
}
