package o91;

import android.view.View;
import android.widget.RelativeLayout;

/* loaded from: classes8.dex */
public final class c implements View.OnLayoutChangeListener {

    /* renamed from: d */
    public final /* synthetic */ i f317375d;

    public c(i iVar) {
        this.f317375d = iVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        kotlin.jvm.internal.o.g(view, "view");
        view.removeOnLayoutChangeListener(this);
        i iVar = this.f317375d;
        RelativeLayout relativeLayout = iVar.f317399y;
        if (relativeLayout != null) {
            relativeLayout.getViewTreeObserver().addOnPreDrawListener(new a(relativeLayout, iVar));
        } else {
            kotlin.jvm.internal.o.o("requestContainer");
            throw null;
        }
    }
}
