package androidx.appcompat.widget;

import android.view.ViewTreeObserver;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class p0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f5529d;

    public p0(r0 r0Var) {
        this.f5529d = r0Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        r0 r0Var = this.f5529d;
        AppCompatSpinner appCompatSpinner = r0Var.L;
        r0Var.getClass();
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if (!(g4.a1.b(appCompatSpinner) && appCompatSpinner.getGlobalVisibleRect(r0Var.K))) {
            r0Var.dismiss();
        } else {
            r0Var.g();
            super/*androidx.appcompat.widget.ListPopupWindow*/.show();
        }
    }
}
