package m61;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import g4.a1;
import g4.o1;
import java.util.WeakHashMap;

/* loaded from: classes6.dex */
public class s implements View.OnAttachStateChangeListener, View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public TouchDelegate f302829d;

    /* renamed from: e, reason: collision with root package name */
    public final View f302830e;

    /* renamed from: f, reason: collision with root package name */
    public View f302831f;

    public s(w wVar, View view) {
        view.addOnAttachStateChangeListener(this);
        view.setOnTouchListener(new r(this, wVar));
        this.f302830e = view;
    }

    public final void a() {
        if (this.f302831f != null) {
            WeakHashMap weakHashMap = o1.f235921a;
            View view = this.f302830e;
            if (a1.b(view)) {
                Rect rect = new Rect(0, 0, this.f302831f.getWidth(), this.f302831f.getHeight());
                View view2 = this.f302831f;
                TouchDelegate touchDelegate = new TouchDelegate(rect, view);
                this.f302829d = touchDelegate;
                view2.setTouchDelegate(touchDelegate);
            }
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        a();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f302831f = (View) view.getParent();
        a();
        this.f302831f.addOnLayoutChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        View view2 = this.f302831f;
        if (view2 != null && view2.getTouchDelegate() == this.f302829d) {
            this.f302831f.setTouchDelegate(null);
        }
        View view3 = this.f302831f;
        if (view3 != null) {
            view3.removeOnLayoutChangeListener(this);
        }
    }
}
