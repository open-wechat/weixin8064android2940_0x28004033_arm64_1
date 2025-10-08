package androidx.recyclerview.widget;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class v0 implements s2 {

    /* renamed from: d */
    public final /* synthetic */ f1 f7936d;

    public v0(f1 f1Var) {
        this.f7936d = f1Var;
    }

    @Override // androidx.recyclerview.widget.s2
    public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        f1 f1Var = this.f7936d;
        f1Var.D.a(motionEvent);
        VelocityTracker velocityTracker = f1Var.f7736z;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        if (f1Var.f7728r == -1) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        int iFindPointerIndex = motionEvent.findPointerIndex(f1Var.f7728r);
        if (iFindPointerIndex >= 0) {
            f1Var.j(actionMasked, motionEvent, iFindPointerIndex);
        }
        h3 h3Var = f1Var.f7719f;
        if (h3Var == null) {
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (iFindPointerIndex >= 0) {
                    f1Var.t(motionEvent, f1Var.f7731u, iFindPointerIndex);
                    f1Var.p(h3Var);
                    RecyclerView recyclerView2 = f1Var.f7734x;
                    Runnable runnable = f1Var.f7735y;
                    recyclerView2.removeCallbacks(runnable);
                    ((u0) runnable).run();
                    f1Var.f7734x.invalidate();
                    return;
                }
                return;
            }
            if (actionMasked != 3) {
                if (actionMasked != 6) {
                    return;
                }
                int actionIndex = motionEvent.getActionIndex();
                if (motionEvent.getPointerId(actionIndex) == f1Var.f7728r) {
                    f1Var.f7728r = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                    f1Var.t(motionEvent, f1Var.f7731u, actionIndex);
                    return;
                }
                return;
            }
            VelocityTracker velocityTracker2 = f1Var.f7736z;
            if (velocityTracker2 != null) {
                velocityTracker2.clear();
            }
        }
        f1Var.r(null, 0);
        f1Var.f7728r = -1;
    }

    @Override // androidx.recyclerview.widget.s2
    public boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        int iFindPointerIndex;
        f1 f1Var = this.f7936d;
        f1Var.D.a(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        c1 c1Var = null;
        if (actionMasked == 0) {
            f1Var.f7728r = motionEvent.getPointerId(0);
            f1Var.f7720g = motionEvent.getX();
            f1Var.f7721h = motionEvent.getY();
            VelocityTracker velocityTracker = f1Var.f7736z;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            f1Var.f7736z = VelocityTracker.obtain();
            if (f1Var.f7719f == null) {
                ArrayList arrayList = (ArrayList) f1Var.f7732v;
                if (!arrayList.isEmpty()) {
                    View viewM = f1Var.m(motionEvent);
                    int size = arrayList.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        c1 c1Var2 = (c1) arrayList.get(size);
                        if (c1Var2.f7672h.itemView == viewM) {
                            c1Var = c1Var2;
                            break;
                        }
                        size--;
                    }
                }
                if (c1Var != null) {
                    f1Var.f7720g -= c1Var.f7676o;
                    f1Var.f7721h -= c1Var.f7677p;
                    h3 h3Var = c1Var.f7672h;
                    f1Var.l(h3Var, true);
                    if (((ArrayList) f1Var.f7717d).remove(h3Var.itemView)) {
                        f1Var.f7729s.a(f1Var.f7734x, h3Var);
                    }
                    f1Var.r(h3Var, c1Var.f7673i);
                    f1Var.t(motionEvent, f1Var.f7731u, 0);
                }
            }
        } else if (actionMasked == 3 || actionMasked == 1) {
            f1Var.f7728r = -1;
            f1Var.r(null, 0);
        } else {
            int i16 = f1Var.f7728r;
            if (i16 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i16)) >= 0) {
                f1Var.j(actionMasked, motionEvent, iFindPointerIndex);
            }
        }
        VelocityTracker velocityTracker2 = f1Var.f7736z;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return f1Var.f7719f != null;
    }

    @Override // androidx.recyclerview.widget.s2
    public void c(boolean z16) {
        if (z16) {
            this.f7936d.r(null, 0);
        }
    }
}
