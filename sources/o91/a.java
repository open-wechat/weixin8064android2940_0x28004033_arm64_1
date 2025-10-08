package o91;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;

/* loaded from: classes8.dex */
public final class a implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ View f317370d;

    /* renamed from: e */
    public final /* synthetic */ i f317371e;

    public a(View view, i iVar) {
        this.f317370d = view;
        this.f317371e = iVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        this.f317370d.getViewTreeObserver().removeOnPreDrawListener(this);
        i iVar = this.f317371e;
        RelativeLayout relativeLayout = iVar.f317399y;
        if (relativeLayout == null) {
            kotlin.jvm.internal.o.o("requestContainer");
            throw null;
        }
        ViewParent parent = relativeLayout.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return true;
        }
        int measuredHeight = viewGroup.getMeasuredHeight();
        RelativeLayout relativeLayout2 = iVar.f317399y;
        if (relativeLayout2 == null) {
            kotlin.jvm.internal.o.o("requestContainer");
            throw null;
        }
        if (measuredHeight <= relativeLayout2.getMeasuredHeight()) {
            return true;
        }
        RelativeLayout relativeLayout3 = iVar.f317399y;
        if (relativeLayout3 == null) {
            kotlin.jvm.internal.o.o("requestContainer");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = relativeLayout3.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = viewGroup.getMeasuredHeight();
        }
        RelativeLayout relativeLayout4 = iVar.f317399y;
        if (relativeLayout4 != null) {
            relativeLayout4.requestLayout();
            return true;
        }
        kotlin.jvm.internal.o.o("requestContainer");
        throw null;
    }
}
