package k53;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b extends e {

    /* renamed from: c, reason: collision with root package name */
    public VelocityTracker f286337c;

    /* renamed from: d, reason: collision with root package name */
    public float f286338d;

    /* renamed from: e, reason: collision with root package name */
    public float f286339e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f286340f;

    public b() {
        super("drag");
    }

    @Override // k53.e
    public boolean b(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        ((ArrayList) this.f286350b).clear();
        if (this.f286337c == null) {
            this.f286337c = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.f286337c;
        if (velocityTracker == null) {
            return false;
        }
        velocityTracker.addMovement(event);
        velocityTracker.computeCurrentVelocity(1000);
        int xVelocity = (int) velocityTracker.getXVelocity();
        int yVelocity = (int) velocityTracker.getYVelocity();
        int action = event.getAction() & 255;
        if (action == 0) {
            this.f286338d = event.getRawX();
            this.f286339e = event.getRawY();
            c("drag raw down, downX:" + this.f286338d + " downY:" + this.f286339e);
        } else if (action == 1) {
            this.f286340f = false;
            a(new c(t.f286396v, 0.0f, 0.0f));
            VelocityTracker velocityTracker2 = this.f286337c;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
            }
            this.f286337c = null;
        } else if (action == 2) {
            float rawX = event.getRawX() - this.f286338d;
            float rawY = event.getRawY() - this.f286339e;
            c("drag exit check: tx:" + rawX + " ty:" + rawY + " velocityX:" + xVelocity + " velocityY:" + yVelocity);
            if (this.f286340f) {
                a(new c(t.f286395u, rawX, rawY));
                return true;
            }
            if (Math.abs(rawX) <= 250.0d && rawY > 10.0f && yVelocity > 100 && Math.abs(yVelocity) > Math.abs(xVelocity) && !this.f286340f) {
                this.f286338d = event.getRawX();
                this.f286339e = event.getRawY();
                float rawX2 = event.getRawX() - this.f286338d;
                float rawY2 = event.getRawY() - this.f286339e;
                c("drag raw prepare, downX:" + this.f286338d + " downY:" + this.f286339e);
                c("drag raw prepare: tx:" + rawX2 + " ty:" + rawY2 + " velocityX:" + xVelocity + " velocityY:" + yVelocity);
                this.f286340f = true;
                a(new c(t.f286394t, rawX2, rawY2));
                a(new c(t.f286395u, rawX2, rawY2));
                return true;
            }
        }
        return false;
    }

    @Override // k53.e
    public void e() {
        this.f286340f = false;
        this.f286337c = VelocityTracker.obtain();
    }
}
