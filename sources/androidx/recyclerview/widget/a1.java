package androidx.recyclerview.widget;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.WeakHashMap;

/* loaded from: classes14.dex */
public class a1 extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: d */
    public boolean f7638d = true;

    /* renamed from: e */
    public final /* synthetic */ f1 f7639e;

    public a1(f1 f1Var) {
        this.f7639e = f1Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        f1 f1Var;
        View viewM;
        h3 h3VarV0;
        int i16;
        if (!this.f7638d || (viewM = (f1Var = this.f7639e).m(motionEvent)) == null || (h3VarV0 = f1Var.f7734x.v0(viewM)) == null) {
            return;
        }
        RecyclerView recyclerView = f1Var.f7734x;
        z0 z0Var = f1Var.f7729s;
        int iC = z0Var.c(recyclerView, h3VarV0);
        WeakHashMap weakHashMap = g4.o1.f235921a;
        int iD = g4.y0.d(recyclerView);
        int i17 = iC & 3158064;
        if (i17 != 0) {
            int i18 = iC & (~i17);
            if (iD == 0) {
                i16 = i17 >> 2;
            } else {
                int i19 = i17 >> 1;
                i18 |= (-3158065) & i19;
                i16 = (i19 & 3158064) >> 2;
            }
            iC = i18 | i16;
        }
        if ((16711680 & iC) != 0) {
            int pointerId = motionEvent.getPointerId(0);
            int i26 = f1Var.f7728r;
            if (pointerId == i26) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i26);
                float x16 = motionEvent.getX(iFindPointerIndex);
                float y16 = motionEvent.getY(iFindPointerIndex);
                f1Var.f7720g = x16;
                f1Var.f7721h = y16;
                f1Var.f7725o = 0.0f;
                f1Var.f7724n = 0.0f;
                if (z0Var.f()) {
                    f1Var.r(h3VarV0, 2);
                }
            }
        }
    }
}
