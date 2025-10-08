package androidx.appcompat.widget;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;

/* loaded from: classes3.dex */
public class i2 extends TouchDelegate {

    /* renamed from: a, reason: collision with root package name */
    public final View f5466a;

    /* renamed from: b, reason: collision with root package name */
    public final Rect f5467b;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f5468c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f5469d;

    /* renamed from: e, reason: collision with root package name */
    public final int f5470e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f5471f;

    public i2(Rect rect, Rect rect2, View view) {
        super(rect, view);
        int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        this.f5470e = scaledTouchSlop;
        Rect rect3 = new Rect();
        this.f5467b = rect3;
        Rect rect4 = new Rect();
        this.f5469d = rect4;
        Rect rect5 = new Rect();
        this.f5468c = rect5;
        rect3.set(rect);
        rect4.set(rect);
        int i16 = -scaledTouchSlop;
        rect4.inset(i16, i16);
        rect5.set(rect2);
        this.f5466a = view;
    }

    @Override // android.view.TouchDelegate
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z16;
        boolean z17;
        int x16 = (int) motionEvent.getX();
        int y16 = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        boolean z18 = true;
        if (action != 0) {
            if (action == 1 || action == 2) {
                z17 = this.f5471f;
                if (z17 && !this.f5469d.contains(x16, y16)) {
                    z18 = z17;
                    z16 = false;
                }
            } else {
                if (action == 3) {
                    z17 = this.f5471f;
                    this.f5471f = false;
                }
                z16 = true;
                z18 = false;
            }
            z18 = z17;
            z16 = true;
        } else if (this.f5467b.contains(x16, y16)) {
            this.f5471f = true;
            z16 = true;
        } else {
            z16 = true;
            z18 = false;
        }
        if (!z18) {
            return false;
        }
        Rect rect = this.f5468c;
        View view = this.f5466a;
        if (!z16 || rect.contains(x16, y16)) {
            motionEvent.setLocation(x16 - rect.left, y16 - rect.top);
        } else {
            motionEvent.setLocation(view.getWidth() / 2, view.getHeight() / 2);
        }
        return view.dispatchTouchEvent(motionEvent);
    }
}
