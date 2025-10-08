package uw0;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes4.dex */
public final class x implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f376401d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f376402e;

    public x(View view, di5.a aVar) {
        this.f376401d = view;
        this.f376402e = aVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        View view = this.f376401d;
        if (view.getViewTreeObserver().isAlive()) {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f376402e.invoke();
        return false;
    }
}
