package gb2;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import x52.nl;

/* loaded from: classes3.dex */
public final class a0 {

    /* renamed from: a */
    public SwipeBackLayout f237082a;

    /* renamed from: b */
    public ViewGroup f237083b;

    /* renamed from: c */
    public boolean f237084c;

    /* renamed from: d */
    public int f237085d = 10;

    /* renamed from: e */
    public float f237086e;

    /* renamed from: f */
    public float f237087f;

    /* renamed from: g */
    public boolean f237088g;

    /* renamed from: h */
    public boolean f237089h;

    /* renamed from: i */
    public boolean f237090i;

    public final boolean a(MotionEvent motionEvent) {
        ViewGroup viewGroup;
        if (!this.f237084c) {
            return false;
        }
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.f237088g = false;
            this.f237089h = false;
            this.f237090i = false;
            this.f237086e = motionEvent.getX();
            this.f237087f = motionEvent.getY();
        } else {
            boolean z16 = true;
            if (numValueOf != null && numValueOf.intValue() == 2) {
                float x16 = motionEvent.getX();
                float y16 = motionEvent.getY();
                float fAbs = Math.abs(x16 - this.f237086e);
                float fAbs2 = Math.abs(y16 - this.f237087f);
                if (fAbs > this.f237085d && fAbs > fAbs2) {
                    if (!this.f237089h) {
                        motionEvent.setAction(3);
                        this.f237088g = false;
                        ViewGroup viewGroup2 = this.f237083b;
                        if (viewGroup2 != null) {
                            viewGroup2.dispatchTouchEvent(motionEvent);
                        }
                        m2.j("SwipeToCloseProcessor", "dispatchTouchEvent cancelEvent to originView", null);
                        this.f237089h = true;
                    }
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    if (motionEventObtain != null) {
                        motionEventObtain.setLocation(motionEventObtain.getRawX(), motionEventObtain.getRawY());
                    }
                    if (!this.f237090i) {
                        motionEventObtain.setAction(0);
                        m2.j("SwipeToCloseProcessor", "dispatchTouchEvent downEvent to swipeView", null);
                        this.f237090i = true;
                    }
                    SwipeBackLayout swipeBackLayout = this.f237082a;
                    boolean zB = swipeBackLayout != null ? swipeBackLayout.b(motionEventObtain) : false;
                    this.f237088g = zB;
                    if (zB && (viewGroup = this.f237083b) != null) {
                        viewGroup.requestDisallowInterceptTouchEvent(true);
                    }
                    return true;
                }
            } else {
                if ((numValueOf == null || numValueOf.intValue() != 3) && (numValueOf == null || numValueOf.intValue() != 1)) {
                    z16 = false;
                }
                if (z16) {
                    if (this.f237088g) {
                        MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                        if (motionEventObtain2 != null) {
                            motionEventObtain2.setLocation(motionEventObtain2.getRawX(), motionEventObtain2.getRawY());
                        }
                        SwipeBackLayout swipeBackLayout2 = this.f237082a;
                        if (swipeBackLayout2 != null) {
                            swipeBackLayout2.b(motionEventObtain2);
                        }
                    }
                    this.f237088g = false;
                    this.f237089h = false;
                    this.f237090i = false;
                }
            }
        }
        return false;
    }

    public final void b(ViewGroup originalView) {
        Window window;
        View decorView;
        kotlin.jvm.internal.o.g(originalView, "originalView");
        Context context = originalView.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        this.f237082a = (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) ? null : (SwipeBackLayout) decorView.findViewById(R.id.nsv);
        this.f237083b = originalView;
        this.f237085d = ViewConfiguration.get(originalView.getContext()).getScaledTouchSlop();
        nl nlVar = nl.f420402a;
        this.f237084c = ((Number) ((o32.g) ((oh5.n) nl.f420561t6).getValue()).p()).intValue() == 1;
        StringBuilder sb6 = new StringBuilder("onCreate swipe=");
        SwipeBackLayout swipeBackLayout = this.f237082a;
        sb6.append(swipeBackLayout != null ? swipeBackLayout.hashCode() : 0);
        sb6.append(" swipeSlop=");
        sb6.append(this.f237085d);
        sb6.append(" swipeToCloseEnable=");
        sb6.append(this.f237084c);
        m2.j("SwipeToCloseProcessor", sb6.toString(), null);
    }
}
