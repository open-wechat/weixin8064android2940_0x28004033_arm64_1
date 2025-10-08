package androidx.fragment.app;

import android.view.View;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class b2 implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f6939d;

    public b2(d2 d2Var, View view) {
        this.f6939d = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        View view2 = this.f6939d;
        view2.removeOnAttachStateChangeListener(this);
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.b1.c(view2);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
    }
}
