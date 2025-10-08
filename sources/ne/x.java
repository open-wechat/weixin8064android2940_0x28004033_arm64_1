package ne;

import android.view.View;

/* loaded from: classes8.dex */
public class x implements View.OnAttachStateChangeListener {

    /* renamed from: d */
    public final /* synthetic */ View f310690d;

    public x(w wVar, View view) {
        this.f310690d = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        final View view2 = this.f310690d;
        view2.post(new Runnable() { // from class: ne.x$$a
            @Override // java.lang.Runnable
            public final void run() {
                view2.removeOnAttachStateChangeListener(this);
            }
        });
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
    }
}
