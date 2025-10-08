package ah0;

import android.view.View;

/* loaded from: classes6.dex */
public final class h implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f3266d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f3267e;

    public h(g gVar, View view) {
        this.f3266d = gVar;
        this.f3267e = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        this.f3266d.onLayoutChange(null, 0, 0, 0, 0, 0, 0, 0, 0);
        this.f3267e.removeOnLayoutChangeListener(this.f3266d);
    }
}
