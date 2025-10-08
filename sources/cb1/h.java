package cb1;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes8.dex */
public final class h extends s35.h {

    /* renamed from: w, reason: collision with root package name */
    public int f21548w;

    public h(Context context) {
        super(context);
        setClickable(false);
        this.f21548w = 0;
    }

    @Override // s35.h
    public void D() {
        super.D();
        super.setWillNotDraw(true);
    }

    @Override // s35.h, s35.k
    public void h6(int i16) {
        B(i16);
        this.f21548w = i16;
    }

    @Override // android.view.View
    public void onCancelPendingInputEvents() {
        super.onCancelPendingInputEvents();
        if (getChildCount() == 1) {
            getChildAt(0).cancelPendingInputEvents();
        }
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof q0) {
            return;
        }
        nh5.a.h("Cant add non CapsuleBar instance here !");
        throw null;
    }

    @Override // android.view.View
    public void setAlpha(float f16) {
        super.setAlpha(a4.a.a(f16, 0.0f, 1.0f));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2, 21);
    }
}
