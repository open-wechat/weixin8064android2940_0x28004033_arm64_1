package androidx.appcompat.app;

import android.content.Context;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.appcompat.widget.ContentFrameLayout;

/* loaded from: classes12.dex */
public class c0 extends ContentFrameLayout {

    /* renamed from: o */
    public final /* synthetic */ g0 f4935o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(g0 g0Var, Context context) {
        super(context, null);
        this.f4935o = g0Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.f4935o.m(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int x16 = (int) motionEvent.getX();
            int y16 = (int) motionEvent.getY();
            if (x16 < -5 || y16 < -5 || x16 > getWidth() + 5 || y16 > getHeight() + 5) {
                g0 g0Var = this.f4935o;
                g0Var.l(g0Var.q(0, true), true);
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i16) {
        setBackgroundDrawable(h0.a.a(getContext(), i16));
    }
}
