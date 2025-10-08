package v55;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public final class f1 {

    /* renamed from: a */
    public final Activity f378921a;

    /* renamed from: b */
    public final ViewTreeObserver.OnGlobalLayoutListener f378922b;

    /* renamed from: c */
    public int f378923c;

    public f1(Activity activity, di5.l keyboardCallback) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(keyboardCallback, "keyboardCallback");
        this.f378921a = activity;
        View decorView = activity.getWindow().getDecorView();
        e1 e1Var = new e1(decorView, this, keyboardCallback);
        decorView.getViewTreeObserver().addOnGlobalLayoutListener(e1Var);
        this.f378922b = e1Var;
    }
}
