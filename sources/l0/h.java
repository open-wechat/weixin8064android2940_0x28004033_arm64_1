package l0;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes12.dex */
public class h implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f294882d;

    public h(l lVar) {
        this.f294882d = lVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        l lVar = this.f294882d;
        ViewTreeObserver viewTreeObserver = lVar.E;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                lVar.E = view.getViewTreeObserver();
            }
            lVar.E.removeGlobalOnLayoutListener(lVar.f294899p);
        }
        view.removeOnAttachStateChangeListener(this);
    }
}
